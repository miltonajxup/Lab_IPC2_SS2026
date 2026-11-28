
package TiempoPartida;

import MySpaceColony.GestorDeRecursos;
import MySpaceColony.VentanaMyColony;

public class TiempoDeVida extends Thread {
    
    private VentanaMyColony ventana;
    private TiempoDePartida tiempoDePartida;
    private GestorDeRecursos recursos;
    private boolean vivo;
    private boolean esperar;
    private int segundosPorPuntoDeVida;
    
    public TiempoDeVida (VentanaMyColony ventana, TiempoDePartida tiempoDePartida) {
        this.ventana = ventana;
        this.tiempoDePartida = tiempoDePartida; 
       recursos = ventana.getGestorDeRecursos();
        vivo = true;
        segundosPorPuntoDeVida = 4;
    }
    
    @Override
    public void run() {
        tiempoDeVida();
        bloquearElementosDeVentana();
    }
    
    private void tiempoDeVida() {
        while (vivo) {
            try {
                Thread.sleep(segundosPorPuntoDeVida*1000);
                recursos.actualizarVida(-1);
                ventana.actualizarVida();
                if (recursos.getPuntosDeVida() <= 0) {
                    vivo = false;
                    detenerCronometro();
                }
            } catch (InterruptedException e) {
                esperar = true;
                pausarVida();
            }
        }
    }
    
    private void pausarVida() {
        while (esperar) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                esperar = false;
            }
        }
    }
    
    private void detenerCronometro() {
        tiempoDePartida.setContarTiempo(false);
        tiempoDePartida.interrupt();
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
        }
        tiempoDePartida.interrupt();
    }
    
    private void bloquearElementosDeVentana() {
        ventana.getPanelTienda().bloquearBotones(false);
        ventana.bloquearBotones(false);
    }
    
}
