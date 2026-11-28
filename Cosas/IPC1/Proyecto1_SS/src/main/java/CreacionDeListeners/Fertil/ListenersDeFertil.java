
package CreacionDeListeners.Fertil;

import ArreglosExtrasDeOpciones.Abono;
import ArreglosExtrasDeOpciones.ArticuloDeTienda;
import GeneracionDeColonia.Celda;
import CreacionDeListeners.CreacionDeListener;
import CreacionesDelJugador.Animal;
import CreacionesDelJugador.Arbol.PlantaArbol;
import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Planta;
import Exceptions.ColaException;
import Exceptions.CreditosException;
import GeneracionDeColonia.ColaDeCoordenadas;
import MySpaceColony.VentanaMyColony;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class ListenersDeFertil extends CreacionDeListener {
    
    private ColaDeCoordenadas colaCoordenadasSiembra;
    private ColaDeCoordenadas colaCoordenadasLimpieza;
    private EfectoDePlantas efectoPlanta;
    private EfectosDeAnimales efectoAnimal;
    private Planta planta;
    private Abono abono;
    private Animal animal;
    private boolean habilitarParcela;
    private boolean habilitarAbono;
    private boolean habilitarAlimentar;
    private boolean habilitarDestasar;
    
    public ListenersDeFertil(VentanaMyColony ventana) {
        super(ventana);
        efectoPlanta = new EfectoDePlantas(this);
        efectoAnimal = new EfectosDeAnimales(this);
    }
    
    public void setColaCoordenadasSiembra(ColaDeCoordenadas colaCoordenadasSiembra) {
        this.colaCoordenadasSiembra = colaCoordenadasSiembra;
    }
    
    public void setColaCoordenadasLimpieza(ColaDeCoordenadas colaCoordenadasLimpieza) {
        this.colaCoordenadasLimpieza = colaCoordenadasLimpieza;
    }
    
    public EfectosDeAnimales getEfectoAnimal() {
        return efectoAnimal;
    }

    public void setPlanta(Planta planta) {
        this.planta = planta;
    }
    
    public void setAbono(Abono abono) {
        this.abono = abono;
    }
    
    public void setAnimal(Animal animal) {
        this.animal = animal;
    }
    
    public void setHabilitarParcela (boolean habilitarParcela) {
        this.habilitarParcela = habilitarParcela;
    }
    
    public void setHabilitarAbono(boolean habilitarAbono) {
        this.habilitarAbono = habilitarAbono;
    }
    
    public boolean getHabilitarAlimentar() {
        return habilitarAlimentar;
    }
    
    public void activarAlimentar(boolean habilitarAlimentar, Planta planta) {
        this.habilitarAlimentar = habilitarAlimentar;
        efectoAnimal.setPlanta(planta);
    }
    
    public void activarAlimentar(boolean habilitarAlimentar, ArticuloDeTienda articulo) {
        this.habilitarAlimentar = habilitarAlimentar;
        efectoAnimal.setArticulo(articulo);
    }
    
    public void setHabilitarDestasar(boolean habilitarDestasar) {
        this.habilitarDestasar = habilitarDestasar;
    }
    
    @Override
    public void crearListenerPrincipal (Celda celda) {
        ActionListener listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!celda.tienePlanta() && !celda.limpiar() && !celda.tieneParcela() && getHabilitarCelda() && !habilitarParcela) {
                    if (planta != null) {
                        efectoPlanta.efectoPlanta(celda, planta);
                    }
                } else if (!celda.tienePlanta() && !celda.tieneAnimal() && habilitarAbono && habilitarParcela) {
                    efectoPlanta.reduccionTiempoPorAbono(celda, abono);
                } else if (!celda.tienePlanta() && !celda.tieneAnimal() && !tieneGallina(celda) && !celda.limpiar() && habilitarParcela) {
                    try {
                        activarDesactivarParcela(celda);
                    } catch (CreditosException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                } else if (celda.tieneParcela() && !celda.tieneAnimal() && !celda.limpiar() && getHabilitarCelda()) {
                    efectoAnimal.efectoAnimal(ventana.getGenerarColonia().getColonia(), celda, animal);
                } else if ((celda.tieneAnimal() || tieneGallina(celda)) && habilitarDestasar) {
                    efectoAnimal.efectoDestasar(celda);
                } else if ((celda.tieneAnimal() || tieneGallina(celda)) && !habilitarAlimentar) {
                    getRecursos().modificacionDeValoresSinDestazar(celda);
                }
                setHabilitarCelda(false);
                planta = null;
                abono = null;
                animal = null;
                habilitarParcela = false;
                habilitarAbono = false;
                habilitarAlimentar = false;
                habilitarDestasar = false;
                ventana.getGenerarColonia().desactivarLimpieza();
            }
        };
        celda.getBoton().addActionListener(listener);
    }
    
    private boolean tieneGallina(Celda celda) {
        return celda.getAnimal() instanceof AnimalGallina;
    }
    
    private void activarDesactivarParcela(Celda celda) throws CreditosException {
        String nuevaImagen;
        ImageIcon original;
        if (!celda.tieneParcela()) {
            celda.setActivarParcela(true);
            nuevaImagen = "/imagenes/granja/corralCesped2.png";
        } else {
            getRecursos().gastarCreditos(15);
            getVentana().actualizarCreditos(getRecursos().getCreditos());
            celda.setActivarParcela(false);
            nuevaImagen = "/imagenes/granja/cesped.png";
        }
        original = new ImageIcon(getClass().getResource(nuevaImagen));
        Image image = original.getImage().getScaledInstance(celda.getBoton().getWidth(), celda.getBoton().getHeight(), Image.SCALE_SMOOTH);
        ImageIcon redimensionado = new ImageIcon(image);
        celda.getBoton().setIcon(redimensionado);
    }
    
    @Override
    public void recolectar (Celda celda, Planta planta) {
        celda.setTienePlanta(true);
        agregarALaCola(celda);
        ActionListener recolectar = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int coordX = colaCoordenadasSiembra.getCoordenadas()[0];
                int coordY = colaCoordenadasSiembra.getCoordenadas()[1];
                if (celda.getPosicionX() == coordX && celda.getPosicionY() == coordY) {
                    eliminarDeLaCola();
                    getRecursos().actualizarValoresPlantaConsumo(celda.getUnidadesPorCosecha(), planta);
                    celda.getHiloDelBoton().interrupt();
                    verificacionDevolverImagen(celda);
                    celda.getBoton().removeActionListener(celda.getListener());
                    ventana.getReportes().actualizarAlimentosGenerados(celda.getUnidadesPorCosecha());
                }
            }
        };
        celda.agregarListener(recolectar);
    }
    
    @Override
    public void bloquearBoton (Celda celda) {
        eliminarConCoordenadasYAgregar(celda);
        celda.getBoton().removeActionListener(celda.getListener());
        celda.setTienePlanta(false);
        celda.setAnimal(null);
        celda.setTieneAnimal(false);
        celda.setLimpiar(true);
        ActionListener activarLimpieza = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!celda.tienePlanta() && !celda.tieneAnimal() && celda.limpiar() && limpiezaHabilitada()) {
                    efectoDeLimpieza(celda);
                }
            }
        };
        celda.agregarListener(activarLimpieza);
        efectoAnimal.bloquearBotonCompañero(celda.getCompañero(), activarLimpieza);
    }
    
    public void efectoDeLimpieza (Celda celda) {
        try {
            if (celda.getCompañero() == null) {
                getRecursos().gastarCreditos(15);
            } else {
                getRecursos().gastarCreditos(30);
            }
            if (celda.getCompañero() != null || (celda.getAnimal() instanceof AnimalGallina)) {
                efectoAnimal.eliminarEfectosCompañero(celda.getCompañero());
            } else {
                celda.getHiloDelBoton().interrupt();
                if (celda.getHiloDelBoton().isAlive()) {
                    verificacionDevolverImagen(celda);
                } else {
                    celda.getImgDelBoton().setIcon(null);
                }
            }
            celda.setLimpiar(false);
            eliminarConCoordenadas(celda);
            celda.getBoton().removeActionListener(celda.getListener());
            ventana.actualizarCreditos(getRecursos().getCreditos());
        } catch (CreditosException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }
    
    private void verificacionDevolverImagen(Celda celda) {
        if (celda.getPlanta() instanceof PlantaArbol) {
            celda.agregarImagen(((PlantaArbol) celda.getPlanta()).getDireccionImagenArbol());
        } else {
            celda.getImgDelBoton().setIcon(null);
            celda.setTienePlanta(false);
        }
        
    }
    
    private void agregarALaCola(Celda celda) {
        if (celda.tienePlanta()) {
                try {
                colaCoordenadasSiembra.agregarCoordenadas(celda.getPosicionX(), celda.getPosicionY());
            } catch (ColaException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        } 
    }
    
    private void eliminarDeLaCola() {
        try {
            colaCoordenadasSiembra.sacarElemento(0);
        } catch (ColaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void eliminarConCoordenadasYAgregar(Celda celda) {
        try {
            colaCoordenadasSiembra.eliminarConCoordenadas(celda.getPosicionX(), celda.getPosicionY());
        } catch (ColaException e) {
        }
        try {
            colaCoordenadasLimpieza.agregarCoordenadas(celda.getPosicionX(), celda.getPosicionY());
        } catch (ColaException e) {
        }
    }
    
    public void eliminarConCoordenadas(Celda celda) {
        try {
            colaCoordenadasLimpieza.eliminarConCoordenadas(celda.getPosicionX(), celda.getPosicionY());
        } catch (ColaException e) {
        }
    }
    
}
