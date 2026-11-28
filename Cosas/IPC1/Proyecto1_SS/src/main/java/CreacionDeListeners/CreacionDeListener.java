
package CreacionDeListeners;

import GeneracionDeColonia.Celda;
import CreacionesDelJugador.Planta;
import Exceptions.CreditosException;
import MySpaceColony.GestorDeRecursos;
import MySpaceColony.VentanaMyColony;

public class CreacionDeListener {
    
    protected VentanaMyColony ventana;
    private GestorDeRecursos recursos;
    private boolean habilitarCelda;
    private boolean limpiezaHabilitada;
    
    public CreacionDeListener (VentanaMyColony ventana) {
        this.ventana = ventana;
        recursos = ventana.getGestorDeRecursos();
    }
    
    public VentanaMyColony getVentana() {
        return ventana;
    }
    
    public GestorDeRecursos getRecursos(){
        return recursos;
    }
    
    public void setHabilitarCelda(boolean habilitarCelda) {
        this.habilitarCelda = habilitarCelda;
    }
    
    public boolean getHabilitarCelda() {
        return habilitarCelda;
    }
    
    public void setActivarLimpieza(boolean limpiezaHabilitada) {
        this.limpiezaHabilitada = limpiezaHabilitada;
    }
    
    public boolean limpiezaHabilitada() {
        return limpiezaHabilitada;
    }
    
    public void crearListenerPrincipal (Celda celda) {
        
    }
    
    public void recolectar (Celda celda, Planta planta) {
        
    }
    
    public void bloquearBoton (Celda celda) throws CreditosException {
        
    }
    
}
