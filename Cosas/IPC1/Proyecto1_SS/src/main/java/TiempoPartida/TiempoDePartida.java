
package TiempoPartida;

import MySpaceColony.VentanaMyColony;

public class TiempoDePartida extends Thread {
    
    private VentanaMyColony ventana;
    private boolean contarTiempo;
    private boolean esperar;
    private int segundos;
    private int minutos;
    private int horas;
    
    public TiempoDePartida(VentanaMyColony ventana) {
        this.ventana = ventana;
        contarTiempo = true;
        segundos = 0;
        minutos = 0;
        horas = 0;
    }
    
    public void setContarTiempo(boolean contarTiempo) {
        this.contarTiempo = contarTiempo;
    }
    
    @Override
    public void run() {
        encenderCronometro();
    }
    
    private void encenderCronometro() {
        while (contarTiempo) {
            try {
                Thread.sleep(1000);
                actualizarCronometro();
            } catch (InterruptedException e) {
                esperar = true;
                pausarCronometro();
            }
        }
    }
    
    private void actualizarCronometro() {
        segundos++;
        if (segundos == 60) {
            segundos = 0;
            minutos++;
        } 
        if (minutos == 60) {
            minutos = 0;
            horas++;
        }
        ventana.actualizarCronometro(horas, minutos, segundos);
        ventana.getPanelReportes().escribirDuracionPartida(horas, minutos, segundos);
    }
    
    private void pausarCronometro() {
        while (esperar) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                esperar = false;
            }
        }
    }
    
}
