
package CreacionDeListeners.Acuifero;

import GeneracionDeColonia.Celda;
import RecursosDelFrontent.ColocarImagenEnBoton;
import java.util.Random;

public class HiloDeAcuifero extends Thread {
    
    private Celda celda;
    private HiloDeEspera hiloEspera;
    private boolean seguirRecolectando;
    private int maximoTiempoDeVida;
    private int tiempoDeVida;
    private int recursosRecolectados;
    
    public HiloDeAcuifero(Celda celda) {
        this.celda = celda;
        hiloEspera = new HiloDeEspera(celda);
        seguirRecolectando = true;
        tiempoDeVida = 0;
        recursosRecolectados = 0;
    } 
    
    public HiloDeEspera getHiloEspera() {
        return hiloEspera;
    }
    
    public int getRecursosRecolectados() {
        return recursosRecolectados;
    }
    
    public void resetearRecursos() {
        recursosRecolectados = 0;
    }
    
    @Override
    public void run() {
        maximoTiempoDeVida = tiempoAleatorio();
        colocarExtractor();
        recolectar();
        cambiarImagen();
    }
    
    private void colocarExtractor() {
        String imagenBote = "/imagenes/granja/extractor.png";
        celda.agregarImagen(imagenBote);
    }
    
    private void recolectar() {
        while(seguirRecolectando) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                seguirRecolectando = false;
            }
            sumarRecursos();
        }
    }
    
    private void sumarRecursos() {
        tiempoDeVida++;
        if (tiempoDeVida < maximoTiempoDeVida && seguirRecolectando) {
            recursosRecolectados++;
        } else {
            celda.setLimpiar(true);
            seguirRecolectando = false;
        }
    }
    
    private void cambiarImagen() {
        String imagenCeldaBloqueada = "/imagenes/granja/celdaAguaBloqueado.png";
        ColocarImagenEnBoton imagenBoton = new ColocarImagenEnBoton();
        imagenBoton.colocarImagenEnBoton(celda.getBoton(), imagenCeldaBloqueada);
        int tiempoDeEspera = tiempoDeVida/4;
        hiloEspera.setTiempoDeEspera(tiempoDeEspera);
        hiloEspera.start();
        
        if(celda.tieneExtractor()) {
            String barco = "/imagenes/granja/extractorDesabilitado.png";
            celda.agregarImagen(barco);
        }
    }
    
    private int tiempoAleatorio() {
        Random random = new Random();
        int tiempo = random.nextInt(60, 90);
        return tiempo;
    }
    
}
