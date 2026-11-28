
package HilosDeFertil;

import GeneracionDeColonia.Celda;
import CreacionDeListeners.CreacionDeListener;
import CreacionesDelJugador.Animal;

public class HiloAlimentarVaca extends HiloAlimentar {
    
    public HiloAlimentarVaca(CreacionDeListener listener, Celda celda, Animal animal, Thread hilo) {
        super(listener, celda, animal, hilo);
    }

    @Override
    protected void tiempoDeVida() {
        while(segundosVivo < getMaximoTiempoDeVida() && tiempoSinComer < getTiempoMaximoSinComer()&& !getDestazado()) {
            try {
                Thread.sleep(1000);
                segundosVivo++;
                tiempoSinComer++;
                verificacionActualizarImagen();
                contadorCalcularProduccion++;
                calcularProduccion();
                verificacionAlimentacionAutomatica();
            } catch (InterruptedException e) {
                if (!getPausar()) {
                    tiempoSinComer = 0;
                } else {
                    pausarHilo();
                }
            }
        }
    }

    @Override
    protected void verificacionActualizarImagen() {
        if (segundosVivo == getMaximoTiempoDeVida()/3) {
            getHiloImagen().interrupt();
        }
        if (segundosVivo == getMaximoTiempoDeVida()) {
            getHiloImagen().interrupt();
        }
    }
    
}
