
package CreacionDeListeners.Acuifero;

import GeneracionDeColonia.Celda;
import CreacionDeListeners.CreacionDeListener;
import MySpaceColony.VentanaMyColony;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ListenerAcuifero extends CreacionDeListener {
    
    private boolean guardarExtractor;
    
    public ListenerAcuifero(VentanaMyColony ventana) {
        super(ventana);
    }
    
    public void setGuardarExtractor(boolean guardarExtractor) {
        this.guardarExtractor = guardarExtractor;
    }
    
    @Override
    public void crearListenerPrincipal(Celda celda) {
        ActionListener listenerExtractor = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!celda.tieneExtractor() && !celda.limpiar() && getHabilitarCelda()) {
                    crearHiloRecolector(celda);
                } else if (celda.tieneExtractor() && !celda.limpiar() && !guardarExtractor) {
                    getRecursos().actualizarRecursosSubmarinos(celda);
                } else if (celda.tieneExtractor() && guardarExtractor) {
                    guardarExtractor(celda);
                }
                setHabilitarCelda(false);
                guardarExtractor = false;
                ventana.getGenerarColonia().desactivarLimpieza();
            }
        };
        celda.getBoton().addActionListener(listenerExtractor);
    }
    
    private void crearHiloRecolector(Celda celda) {
        getRecursos().modificarExtractores(-1);
        celda.setTieneExtractor(true);
        HiloDeAcuifero hiloAcuifero = new HiloDeAcuifero(celda);
        celda.setHiloDelBoton(hiloAcuifero);
        celda.getHiloDelBoton().start();
    }
    
    private void guardarExtractor(Celda celda) {
        getRecursos().modificarExtractores(1);
        celda.setTieneExtractor(false);
        celda.getImgDelBoton().setIcon(null);
        celda.getHiloDelBoton().interrupt();
        getRecursos().actualizarRecursosSubmarinos(celda);
        if (celda.limpiar()) {
            ((HiloDeAcuifero)celda.getHiloDelBoton()).getHiloEspera().interrupt();
        }
    }

}
