
package HilosDeFertil;

import GeneracionDeColonia.Celda;
import CreacionDeListeners.CreacionDeListener;
import CreacionesDelJugador.Planta;
import Exceptions.CreditosException;
import java.util.Random;

public class HiloDePlantas extends Thread {
    
    private final CreacionDeListener listeners;
    private final Celda celda;
    private final String imagenInicial;
    private final String imagenObjetoCrecido;
    private final String imagenDegradado;
    private final String imagenRecolectar;
    private final String imagenDesocuparCelda;
    private final int maximoTiempoParaCrecer;
    private final int maximoTiempoParaDegradarse;
    private final int vecesQueRecolecta;
    private final Planta planta;
    private boolean recolectado;
    private boolean esperar;
    private boolean pausa;
    private int contadorTiempoActual;
    
    public HiloDePlantas(CreacionDeListener listeners, Celda celda, int vecesQueRecolecta, Planta planta) {
        this.listeners = listeners;
        this.celda = celda;
        this.imagenInicial = planta.getDireccionImagenInicial();
        this.imagenObjetoCrecido = planta.getDireccionImagenArbol();
        this.imagenRecolectar = planta.getDireccionImagenRecolectar();
        this.imagenDegradado = planta.getDireccionImagenPodrida();
        this.imagenDesocuparCelda = planta.getDireccionImagenArbolPodrido();
        this.maximoTiempoParaCrecer = planta.getTiempoMaximoParaCrecer();
        this.maximoTiempoParaDegradarse = planta.getTiempoMaximoParaDegradarse();
        this.vecesQueRecolecta = vecesQueRecolecta;
        this.planta = planta;
    }
    
    public void setPausar (boolean pausar) {
        this.pausa = pausar;
    }
    
    @Override
    public void run() {
        celda.agregarImagen(imagenInicial);
        
        crecimiento();
        
        cicloDeRecoleccion();
        
        desocuparCelda();
        
    }
    
    private void crecimiento() {
        if (imagenObjetoCrecido != null) {
            int tiempo = tiempoDeHilo(maximoTiempoParaCrecer, true);
            tiempoDePlanta(tiempo);
            celda.agregarImagen(imagenObjetoCrecido);
        }
    }
    
    private void cicloDeRecoleccion() {
        for (int i = 0; i < vecesQueRecolecta; i++) {
            esperar = true;
            recolectado = false;
            int tiempo = tiempoDeHilo(maximoTiempoParaCrecer, true);
            tiempoDePlanta(tiempo);
            celda.agregarImagen(imagenRecolectar);
            listeners.recolectar(celda, planta);
            
            tiempo = tiempoDeHilo(maximoTiempoParaDegradarse, false);
            tiempoDePlanta(tiempo);
            if (recolectado) {
                continue;
            }
            
            celda.agregarImagen(imagenDegradado);
            try {
                listeners.bloquearBoton(celda);
            } catch (CreditosException e) {
            }
            
            while(esperar) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    esperar = false;
                }
            }
            
        }
    }
    
    private void tiempoDePlanta(int tiempo) {
        contadorTiempoActual = 0;
        while (contadorTiempoActual < tiempo) {
            try {
                Thread.sleep(1000);
                contadorTiempoActual++;
            } catch (InterruptedException e) {
                if (!pausa) {
                    recolectado = true;
                } else {
                    tiempoPausado();
                }
            }
        }
    }
    
    private void desocuparCelda() {
        if (imagenDesocuparCelda != null) {
            celda.agregarImagen(imagenDesocuparCelda);
            try {
                listeners.bloquearBoton(celda);
            } catch (CreditosException e) {
            }
        }
    }
    
    private int tiempoDeHilo(int rangoTiempo, boolean reduccion) {
        Random random = new Random();
        int tiempoFinal = random.nextInt(10, rangoTiempo+1);
        if (reduccion) {
            int reduccionPorAbono = (tiempoFinal*celda.getMejoraDeAbono())/100;
            tiempoFinal = tiempoFinal - reduccionPorAbono;
        }
        return tiempoFinal;
    }
    
    private void tiempoPausado() {
        while (pausa) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                pausa = false;
            }
        }
    }
}
