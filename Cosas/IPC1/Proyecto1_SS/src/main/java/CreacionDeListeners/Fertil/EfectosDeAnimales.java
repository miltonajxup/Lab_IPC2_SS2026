
package CreacionDeListeners.Fertil;

import ArreglosExtrasDeOpciones.ArticuloDeTienda;
import ArreglosExtrasDeOpciones.ComidaParaPollo;
import ArreglosExtrasDeOpciones.ComidaParaVaca;
import CreacionesDelJugador.Animal;
import CreacionesDelJugador.Gallina.AnimalGallina;
import GeneracionDeColonia.Celda;
import HilosDeFertil.HiloAlimentar;
import HilosDeFertil.HiloAlimentarPollo;
import HilosDeFertil.HiloAlimentarVaca;
import HilosDeFertil.HiloImagenPollo;
import HilosDeFertil.HiloImagenVaca;
import CreacionesDelJugador.Planta;
import CreacionesDelJugador.Vaca.AnimalVaca;
import Exceptions.AlimentoException;
import Exceptions.ColoniaException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class EfectosDeAnimales {
    
    private ListenersDeFertil fertil;
    private Planta planta;
    private ArticuloDeTienda articulo;
    private final int consumoDeAlimento;
    
    public EfectosDeAnimales (ListenersDeFertil fertil) {
        this.fertil = fertil;
        consumoDeAlimento = -1;
    }
    
    public void setPlanta(Planta planta) {
        this.planta = planta;
    }
    
    public void setArticulo(ArticuloDeTienda articulo) {
        this.articulo = articulo;
    }
    
    public void efectoAnimal(Celda[][] colonia, Celda celda, Animal animal) {
        
        if (animal instanceof AnimalGallina) {
            if (!(celda.getAnimal() instanceof AnimalGallina)) {
                HiloImagenPollo hiloPollo = new HiloImagenPollo(celda, ((AnimalGallina)animal));
                hiloPollo.start();
                
                HiloAlimentar hiloAlimentar = new HiloAlimentarPollo(fertil, celda, animal, hiloPollo);
                celda.setHiloDelBoton(hiloAlimentar);
                celda.getHiloDelBoton().start();
                hiloPollo.setHiloAlimentar(((HiloAlimentarPollo)hiloAlimentar));
                
                alimentar(celda);
                celda.setAnimal(animal);
            } else {
                celda.setTieneAnimal(true);
                ((HiloAlimentar)celda.getHiloDelBoton()).getHiloImagen().interrupt();
            }
            fertil.getRecursos().modificacionDeValoreCrias(-1, animal);
            
        } else if (animal instanceof AnimalVaca) {
            try {
                AgregarCompañeroDeCelda compañero = new AgregarCompañeroDeCelda(colonia, celda);
                compañero.agregarCompañero();
                
                HiloImagenVaca hiloVaca = new HiloImagenVaca(celda, ((AnimalVaca)animal));
                hiloVaca.start();

                HiloAlimentar hiloAlimentar = new HiloAlimentarVaca(fertil, celda, animal, hiloVaca);
                celda.setHiloDelBoton(hiloAlimentar);
                celda.getCompañero().setHiloDelBoton(hiloAlimentar);
                celda.getHiloDelBoton().start();
                alimentar(celda);
                alimentar(celda.getCompañero());
                celda.setAnimal(animal);
                celda.getCompañero().setAnimal(animal);
                fertil.getRecursos().modificacionDeValoreCrias(-1, animal);
            } catch (ColoniaException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }
        
    }
    
    private void alimentar (Celda celda) {
        ActionListener alimentar = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if ((celda.tieneAnimal() || (celda.getAnimal() instanceof AnimalGallina)) && fertil.getHabilitarAlimentar()) {
                    try {
                        if (articulo != null) {
                            revisionDeAlimento(celda);
                            articulo.modificarUnidadesExistentes(consumoDeAlimento);
                        } else if (planta != null) {
                            fertil.getRecursos().actualizarValoresPlantaConsumo(consumoDeAlimento, planta);
                        } 
                        celda.getHiloDelBoton().interrupt();
                        ((HiloAlimentar)celda.getHiloDelBoton()).aumentarProduccion();
                        articulo = null;
                        planta = null;
                    } catch (AlimentoException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                        articulo = null;
                    }
                }
            }
        };
        celda.agregarListener(alimentar);
    }
    
    private void revisionDeAlimento(Celda celda) throws AlimentoException {
        if ((celda.getAnimal() instanceof AnimalGallina) && (articulo instanceof ComidaParaVaca)) {
            throw new AlimentoException("No puedes darle de comer comida para vacas");
        }
        if (celda.tieneAnimal() && !(celda.getAnimal() instanceof AnimalGallina) && (articulo instanceof ComidaParaPollo)) {
            throw new AlimentoException("No puedes darle de comer comida para Gallina");
        }
    }
    
    public void efectoDestasar(Celda celda) {
        ((HiloAlimentar)celda.getHiloDelBoton()).setDestazado(true);
        celda.getHiloDelBoton().interrupt();
        celda.getBoton().removeActionListener(celda.getListener());
        fertil.getRecursos().modificacionDeValoresDestazados(celda);
        actualizarReportes(celda.getAnimal());
        if ((celda.getAnimal() instanceof AnimalGallina)) {
            celda.setAnimal(null);
            celda.setTieneAnimal(false);
            celda.getImgDelBoton().setIcon(null);
        } else {
            eliminarEfectosCompañero(celda.getCompañero());
        }
    }
    
    private void actualizarReportes(Animal animal) {
        animal.actualizarUnidadesDestazadas();
        fertil.getVentana().getReportes().calcularUnidadesDestazadasTotales();
    }
    
    public void bloquearBotonCompañero(Celda celdaCompañero, ActionListener listener) {
        if (celdaCompañero != null) {
            fertil.eliminarConCoordenadasYAgregar(celdaCompañero);
            celdaCompañero.getBoton().removeActionListener(celdaCompañero.getListener());
            celdaCompañero.setTieneAnimal(false);
            celdaCompañero.setLimpiar(true);
            celdaCompañero.agregarListener(listener);
        }
    }
    
    public void eliminarEfectosCompañero(Celda celdaCompañero) {
        if (celdaCompañero != null) {
            celdaCompañero.setLimpiar(false);
            fertil.eliminarConCoordenadas(celdaCompañero);
            celdaCompañero.getBoton().removeActionListener(celdaCompañero.getListener());
            AgregarCompañeroDeCelda compañero = new AgregarCompañeroDeCelda(fertil.getVentana().getGenerarColonia().getColonia(), celdaCompañero);
            compañero.eliminarCompañero();
        }
    }
    
}
