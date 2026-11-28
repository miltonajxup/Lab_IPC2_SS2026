
package MySpaceColony;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import CreacionDeListeners.Acuifero.HiloDeAcuifero;
import CreacionesDelJugador.Animal;
import GeneracionDeColonia.Celda;
import HilosDeFertil.HiloAlimentar;
import CreacionesDelJugador.Arbol.PlantaArbol;
import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Planta;
import CreacionesDelJugador.Semillas.PlantaDeGrano;
import CreacionesDelJugador.Vaca.AnimalVaca;
import Exceptions.CreditosException;

/**
 *
 * @author millin-115
 */
public class GestorDeRecursos {
    
    private VentanaMyColony ventana;
    private int numeroPartidaActual;
    private PlantaDeGrano[] plantasDeGranos;
    private PlantaArbol[] plantasArbol;
    private AnimalGallina[] gallinas;
    private AnimalVaca[] vacas;
    private int extractoresDisponibles;
    private int puntosDeVida;
    private int creditosDisponibles;
    private int recursosSubmarinos;
    
    public GestorDeRecursos (VentanaMyColony ventana, ArreglosDeOpciones arreglos) {
        this.ventana = ventana;
        numeroPartidaActual = ventana.getNumeroPartidaActual();
        plantasDeGranos = arreglos.getPlantasDeGranos();
        plantasArbol = arreglos.getPlantasArbol();
        gallinas = arreglos.getGallinas();
        vacas = arreglos.getVacas();
        extractoresDisponibles = 0;
        puntosDeVida = 100;
        creditosDisponibles = 200;
        recursosSubmarinos = 0;
    }
    
    public int getCreditos() {
        return creditosDisponibles;
    }
    
    public void gastarCreditos(int costeCreditos) throws CreditosException {
        if (creditosDisponibles < costeCreditos) {
            throw new CreditosException ("No tienes suficientes Creditos");
        }
        creditosDisponibles -= costeCreditos;
    }
    
    public void aumentarCreditos(int aumentoDeCreditos) {
        creditosDisponibles += aumentoDeCreditos;
    }
    
    public void actualizarVida(int modificacion) {
        puntosDeVida += modificacion;
        if (puntosDeVida < 0) {
            puntosDeVida = 0;
        } else if (puntosDeVida > 100) {
            puntosDeVida = 100;
        }
    }
    
    public int getPuntosDeVida() {
        return puntosDeVida;
    }
    
    public void modificacionDeValoresSemilla(int cantidadExtra, Planta planta) {
        planta.actualizarUnidadesSemilla(numeroPartidaActual, cantidadExtra);
        if (plantasDeGranos[0].equals(planta)) {
            ventana.actualizarCantidadDeUnidades(planta.obtenerCantidadDeSemillas(numeroPartidaActual), ventana.getCantidadSemillasMaiz());
        }
        if (plantasArbol[0].equals(planta)) {
            ventana.actualizarCantidadDeUnidades(planta.obtenerCantidadDeSemillas(numeroPartidaActual), ventana.getCantidadBrotesManzano());
        }
    }
    
    public void actualizarValoresPlantaConsumo(int modificacion, Planta planta) {
        planta.agregarUnidadesParaConsumir(ventana.getNumeroPartidaActual(), modificacion);
        if (plantasDeGranos[0].equals(planta)) {
            ventana.actualizarCantidadDeUnidades(planta.obtenerUnidadesParaConsumir(ventana.getNumeroPartidaActual()), ventana.getCantidadMaiz2());
        }
        if (plantasArbol[0].equals(planta)) {
            ventana.actualizarCantidadDeUnidades(planta.obtenerUnidadesParaConsumir(ventana.getNumeroPartidaActual()), ventana.getCantidadManzana());
        }
    }
    
    public void modificacionDeValoreCrias(int modificacion, Animal animal) {
        animal.modificarCantidadCrias(numeroPartidaActual, modificacion);
        if (gallinas[0].equals(animal)) {
            ventana.actualizarCantidadDeUnidades(animal.obtenerCantidadCrias(numeroPartidaActual), ventana.getCantidadGallinas());
        }
        if (vacas[0].equals(animal)) {
            ventana.actualizarCantidadDeUnidades(animal.obtenerCantidadCrias(numeroPartidaActual), ventana.getCantidadVacas());
        }
    }
    
    public void modificacionDeValoresSinDestazar(Celda celda) {
        int aumento = ((HiloAlimentar)celda.getHiloDelBoton()).getProduccionSinDestazar();
        int modificacion = 0;
        String mensaje;
        Animal animal = celda.getAnimal();
        for (int i = 0; i < animal.getProductosSinDestazar().length; i++) {
            modificacion = (aumento*animal.getProductosSinDestazar()[i][numeroPartidaActual].getPorcentajeDeProduccion())/100;
            animal.getProductosSinDestazar()[i][numeroPartidaActual].modificarCantidad(modificacion);
            if (i == 0) {
                mensaje = animal.getProductosSinDestazar()[i][numeroPartidaActual].getNombre()+" de "+animal.getNombre();
                ventana.actualizarObtencionDeProductos1(modificacion, mensaje);
            }
            if (i == 1) {
                mensaje = animal.getProductosSinDestazar()[i][numeroPartidaActual].getNombre()+" de "+animal.getNombre();
                ventana.actualizarObtencionDeProductos2(modificacion, mensaje);
            }
            if (i== 2) {
                mensaje = animal.getProductosSinDestazar()[i][numeroPartidaActual].getNombre()+" de "+animal.getNombre();
                ventana.actualizarObtencionDeProductos3(modificacion, mensaje);
            }
        }
    }
    
    public void modificacionDeValoresDestazados(Celda celda) {
        int aumento = ((HiloAlimentar)celda.getHiloDelBoton()).getProduccionConDestasar();
        int modificacion = 0;
        String mensaje;
        Animal animal = celda.getAnimal();
        for (int i = 0; i < animal.getProductosDestazados().length; i++) {
            modificacion = (aumento*animal.getProductosDestazados()[i][numeroPartidaActual].getPorcentajeDeProduccion())/100;
            animal.getProductosDestazados()[i][numeroPartidaActual].modificarCantidad(modificacion);
            if (i == 0) {
                mensaje = animal.getProductosDestazados()[i][numeroPartidaActual].getNombre()+" de "+animal.getNombre();
                ventana.actualizarObtencionDeProductos1(modificacion, mensaje);
            }
            if (i == 1) {
                mensaje = animal.getProductosDestazados()[i][numeroPartidaActual].getNombre()+" de "+animal.getNombre();
                ventana.actualizarObtencionDeProductos2(modificacion, mensaje);
            }
            if (i == 2) {
                mensaje = animal.getProductosDestazados()[i][numeroPartidaActual].getNombre()+" de "+animal.getNombre();
                ventana.actualizarObtencionDeProductos3(modificacion, mensaje);
            }
        }
        
    }
    
    public int getExtractoresDisponibles() {
        return extractoresDisponibles;
    }
    
    public void modificarExtractores(int modificacion) {
        extractoresDisponibles += modificacion;
        ventana.actualizarCantidadDeUnidades(extractoresDisponibles, ventana.getCantidadExtractores());
    }
    
    public int getRecursosSubmarinos() {
        return recursosSubmarinos;
    }
    
    public void actualizarRecursosSubmarinos(int modificacion) {
        recursosSubmarinos += modificacion;
    }
    
    public void actualizarRecursosSubmarinos(Celda celda) {
        HiloDeAcuifero hilo = ((HiloDeAcuifero)celda.getHiloDelBoton());
        recursosSubmarinos += hilo.getRecursosRecolectados();
        ventana.actualizarObtencionDeProductos1(hilo.getRecursosRecolectados(), "Recursos Submarinos");
        ventana.actualizarObtencionDeProductos2(0, "");
        ventana.actualizarObtencionDeProductos3(0, "");
        ventana.getPanelRecursos().escribirCantidadResursosSub(recursosSubmarinos);
        hilo.resetearRecursos();
    }
}
