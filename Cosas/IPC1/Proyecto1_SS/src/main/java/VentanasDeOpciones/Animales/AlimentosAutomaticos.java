
package VentanasDeOpciones.Animales;

import ArreglosExtrasDeOpciones.ArticuloDeTienda;
import ArreglosExtrasDeOpciones.ComidaParaPollo;
import ArreglosExtrasDeOpciones.ComidaParaVaca;
import CreacionesDelJugador.Gallina.AnimalGallina;
import GeneracionDeColonia.Celda;
import HilosDeFertil.HiloAlimentar;
import CreacionesDelJugador.Planta;
import Exceptions.AlimentoException;
import Exceptions.ElementoDuplicadoException;
import MySpaceColony.VentanaMyColony;

public class AlimentosAutomaticos {
    
    private VentanaMyColony ventana;
    private VentanaComidasAutomaticas ventanaComidasAutomaticas;
    private Planta[] alimentosAutomaticos;
    private PlantillaDeOpcionesAutomaticas[] plantillas;
    private ArticuloDeTienda[] comidasTienda;
    private int espacioLibre;
    private int consumoAutomatico;
    
    public AlimentosAutomaticos(VentanaMyColony ventana) {
        this.ventana = ventana;
        ventanaComidasAutomaticas = new VentanaComidasAutomaticas();
        alimentosAutomaticos = new Planta[5];
        plantillas = new PlantillaDeOpcionesAutomaticas[5];
        comidasTienda = new ArticuloDeTienda[5];
        espacioLibre = 0;
        consumoAutomatico = -1;
    }
    
    public VentanaComidasAutomaticas getVentanaComidasAutomaticas() {
        return ventanaComidasAutomaticas;
    }
    
    public void agregarAlimento(Planta planta, PlantillaDeOpcionesAutomaticas plantilla) throws ElementoDuplicadoException {
        if (espacioLibre == alimentosAutomaticos.length) {
            throw new ElementoDuplicadoException("Solo puedes incluir 5 alimentos para suministrarlos de forma automatica");
        }
        buscarRepetido(planta);
        alimentosAutomaticos[espacioLibre] = planta;
        plantillas[espacioLibre] = plantilla;
        espacioLibre++;
        //imprimirNombres();
    }
    
    public void agregarAlimento(ArticuloDeTienda comidaTienda, PlantillaDeOpcionesAutomaticas plantilla) throws ElementoDuplicadoException {
        if (espacioLibre == comidasTienda.length) {
            throw new ElementoDuplicadoException("Solo puedes incluir 5 alimentos para suministrarlos de forma automatica");
        }
        buscarRepetido(comidaTienda);
        comidasTienda[espacioLibre] = comidaTienda; 
        plantillas[espacioLibre] = plantilla;
        espacioLibre++;
        //imprimirNombres();
    }
    
    public void eliminarAlimento(Planta planta) {
        for (int i = 0; i < espacioLibre; i++) {
            if (alimentosAutomaticos[i] != null && alimentosAutomaticos[i].equals(planta)) {
                reordenarOpciones(i+1);
                //imprimirNombres();
                return;
            }
        }
    }
    
    public void eliminarAlimento(ArticuloDeTienda articulo) {
        for (int i = 0; i < espacioLibre; i++) {
            if (comidasTienda[i] != null && comidasTienda[i].equals(articulo)) {
                reordenarOpciones(i+1);
                //imprimirNombres();
                return;
            }
        }
    }
    
    private void reordenarOpciones(int inicio) {
        for (int i=inicio; i < espacioLibre; i++) {
            if (alimentosAutomaticos[i] == null && comidasTienda[i] != null) {
                alimentosAutomaticos[i-1] = null;
                comidasTienda[i-1] = comidasTienda[i];
            } else if (alimentosAutomaticos[i] != null && comidasTienda[i] == null) {
                alimentosAutomaticos[i-1] = alimentosAutomaticos[i];
                comidasTienda[i-1] = null;
            } else if (alimentosAutomaticos[i] != null) {
                alimentosAutomaticos[i-1] = alimentosAutomaticos[i];
            } else if (comidasTienda[i] != null) {
                comidasTienda[i-1] = comidasTienda[i];
            }
            plantillas[i-1] = plantillas[i];
        }
        alimentosAutomaticos[espacioLibre-1] = null;
        comidasTienda[espacioLibre-1] = null;
        plantillas[espacioLibre-1] = null;
        espacioLibre--;
    }
    
    private void buscarRepetido(Planta planta) throws ElementoDuplicadoException {
        for (int i = 0; i < espacioLibre; i++) {
            if (alimentosAutomaticos[i] != null && alimentosAutomaticos[i].equals(planta)) {
                throw new ElementoDuplicadoException("No puedes incluir dos veces el mismo alimento");
            }
        }
    }
    
    private void buscarRepetido(ArticuloDeTienda comidaTienda) throws ElementoDuplicadoException {
        for (int i = 0; i < comidasTienda.length; i++) {
            if (comidasTienda[i] != null && comidasTienda[i].equals(comidaTienda)) {
                throw new ElementoDuplicadoException("No puedes incluir dos veces el mismo alimento");
            }
        }
    }
    
    public void alimentarDeFormaAutomatica(Celda celda) {
        for (int i = 0; i < espacioLibre; i++) {
            if (comidasTienda[i] != null && comidasTienda[i].getUnidadesExistentes() > 0) {
                try {
                    revisionDeAlimento(celda, comidasTienda[i]);
                    comidasTienda[i].modificarUnidadesExistentes(consumoAutomatico);
                    completarProcesoDeAlimento(celda, plantillas[i], comidasTienda[i].getNombre(), comidasTienda[i].getUnidadesExistentes());
                    return;
                } catch (AlimentoException e) {
                }
            }
        }
        
        for (int i = 0; i < espacioLibre; i++) {
            Planta planta = alimentosAutomaticos[i];
            if (planta != null && planta.obtenerUnidadesParaConsumir(ventana.getNumeroPartidaActual()) > 0) {
                ventana.getGestorDeRecursos().actualizarValoresPlantaConsumo(consumoAutomatico, planta);
                completarProcesoDeAlimento(celda, plantillas[i], planta.getNombreDeLaPlanta(), planta.obtenerCantidadDeSemillas(ventana.getNumeroPartidaActual()));
                return;
            }
        }
    }
    
    private void revisionDeAlimento(Celda celda, ArticuloDeTienda articulo) throws AlimentoException {
        if ((celda.getAnimal() instanceof AnimalGallina) && (articulo instanceof ComidaParaVaca)) {
            throw new AlimentoException("No puedes darle de comer comida para vacas");
        }
        if (celda.tieneAnimal() && !(celda.getAnimal() instanceof AnimalGallina) && (articulo instanceof ComidaParaPollo)) {
            throw new AlimentoException("No puedes darle de comer comida para Gallina");
        }
    }
    
    private void completarProcesoDeAlimento(Celda celda, PlantillaDeOpcionesAutomaticas plantilla, String nombre, int cantidadActualizada) {
        plantilla.actualizarLabel(nombre, cantidadActualizada);
        celda.getHiloDelBoton().interrupt();
        ((HiloAlimentar)celda.getHiloDelBoton()).aumentarProduccion();
    }
    
    private void imprimirNombres() {
        for (int i = 0; i < alimentosAutomaticos.length; i++) {
            if (alimentosAutomaticos[i] != null) {
                System.out.println("Alimento "+alimentosAutomaticos[i].getNombreDeLaPlanta());
            } else if (comidasTienda[i] != null) {
                System.out.println("Alimento "+comidasTienda[i].getNombre());
            } else {
                System.out.println("Encontro un nulo");
            }
        }
        System.out.println("El espacio libre es "+espacioLibre);
        System.out.println("\n");
    }
    
}
