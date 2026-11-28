
package CreacionDeListeners.Acuifero;

import GeneracionDeColonia.Celda;
import RecursosDelFrontent.ColocarImagenEnBoton;

public class HiloDeEspera extends Thread {
    
    private Celda celda;
    private int tiempoDeEspera;
    private boolean mantenerEspera;
    
    public HiloDeEspera(Celda celda) {
        this.celda = celda;
        mantenerEspera = true;
    }
    
    public void setTiempoDeEspera(int tiempoDeEspera) {
        this.tiempoDeEspera = tiempoDeEspera;
    }
    
    @Override
    public void run() {
        mantenerEspera();
        esperar();
        cambiarImagen();
    }
    
    private void mantenerEspera() {
        while(mantenerEspera && celda.tieneExtractor()) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                mantenerEspera = false;
            }
        }
    }
    
    private void esperar() {
        try {
            Thread.sleep(tiempoDeEspera*1000);
        } catch (InterruptedException e) {
        }
        celda.setLimpiar(false);
    }
    
    private void cambiarImagen() {
        String imagenAcuifero = "/imagenes/granja/agua.png";
        ColocarImagenEnBoton imagenBoton = new ColocarImagenEnBoton();
        imagenBoton.colocarImagenEnBoton(celda.getBoton(), imagenAcuifero);
    }
    
}
