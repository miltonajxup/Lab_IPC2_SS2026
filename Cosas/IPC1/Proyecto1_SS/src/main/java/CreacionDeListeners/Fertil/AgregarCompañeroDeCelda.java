
package CreacionDeListeners.Fertil;

import CreacionesDelJugador.Gallina.AnimalGallina;
import GeneracionDeColonia.Celda;
import Exceptions.ColoniaException;

public class AgregarCompañeroDeCelda {
    
    private Celda[][] colonia;
    private Celda celdaInicial;
    private int posicionCeldaX;
    private int posicionCeldaY;

    public AgregarCompañeroDeCelda(Celda[][] colonia, Celda celdaInicial) {
        this.colonia = colonia;
        this.celdaInicial = celdaInicial;
        posicionCeldaX = celdaInicial.getPosicionX();
        posicionCeldaY = celdaInicial.getPosicionY();
    }
    
    public void agregarCompañero() throws ColoniaException {
        revisionCeldaOcupada();
        Celda celdaCompañero = buscarCeldaDisponible();
        if (celdaCompañero == null) {
            throw new ColoniaException("No puedes colocar una Bestia Cosmica en este lugar");
        }
        celdaInicial.setTieneAnimal(true);
        celdaCompañero.setTieneAnimal(true);
        celdaCompañero.setCompañero(celdaInicial);
        celdaInicial.setCompañero(celdaCompañero);
        
    }
    
    private void revisionCeldaOcupada() throws ColoniaException {
        if (celdaInicial.getAnimal() instanceof AnimalGallina) {
            throw new ColoniaException("Esta celda ya esta ocupada");
        }
    } 
    
    private Celda buscarCeldaDisponible() {
        Celda celdaAuxiliar;
        try {
            celdaAuxiliar = colonia[posicionCeldaY][posicionCeldaX+1];
            if (celdaAuxiliar.tieneParcela() && !celdaAuxiliar.tieneAnimal() && !celdaAuxiliar.limpiar() && !(celdaAuxiliar.getAnimal() instanceof AnimalGallina)) {
                celdaInicial.getImgDelBoton().setLocation(20, 10);
                celdaAuxiliar.getImgDelBoton().setLocation(0, 10);
                return celdaAuxiliar;
            }
        } catch (IndexOutOfBoundsException e) {
        }
        try {
            celdaAuxiliar = colonia[posicionCeldaY][posicionCeldaX-1];
            if (celdaAuxiliar.tieneParcela() && !celdaAuxiliar.tieneAnimal() && !celdaAuxiliar.limpiar() && !(celdaAuxiliar.getAnimal() instanceof AnimalGallina)) {
                celdaAuxiliar.getImgDelBoton().setLocation(20, 10);
                celdaInicial.getImgDelBoton().setLocation(0, 10);
                return celdaAuxiliar;
            }
        } catch (IndexOutOfBoundsException e) {
        }
        return null;
    }
    
    public void eliminarCompañero() {
        celdaInicial.getImgDelBoton().setLocation(10, 10);
        celdaInicial.getCompañero().getImgDelBoton().setLocation(10, 10);
        
        celdaInicial.getCompañero().setCompañero(null);
        celdaInicial.getCompañero().setTieneAnimal(false);
        celdaInicial.getCompañero().getImgDelBoton().setIcon(null);
        
        celdaInicial.setCompañero(null);
        celdaInicial.setTieneAnimal(false);
        celdaInicial.getImgDelBoton().setIcon(null);
    }
    
}
