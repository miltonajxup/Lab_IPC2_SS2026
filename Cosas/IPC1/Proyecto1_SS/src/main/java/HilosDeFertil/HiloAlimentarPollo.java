
package HilosDeFertil;

import GeneracionDeColonia.Celda;
import CreacionDeListeners.CreacionDeListener;
import CreacionesDelJugador.Animal;

public class HiloAlimentarPollo extends HiloAlimentar {
    
    private boolean gallina1;
    private boolean gallinaMuerta1;
    private boolean polluelo2;
    private boolean gallina2;
    private boolean gallinaMuerta2;
    private int segundosVivoGallina2;
    private int tiempoSinComerGallina2;
    private int contadorCalcularProduccion2;
    
    private int produccionSinDestazarGallina2;
    private int produccionConDestazarGallina2;
    
    public HiloAlimentarPollo(CreacionDeListener listener, Celda celda, Animal animal, Thread hilo) {
        super(listener, celda, animal, hilo);
        produccionSinDestazarGallina2 = animal.getProduccionInicialSinDestazar();
        produccionConDestazarGallina2 = animal.getProduccionInicialDestazado();
    }

    public boolean isGallina1() {
        return gallina1;
    }

    public boolean isGallinaMuerta1() {
        return gallinaMuerta1;
    }

    public boolean isGallina2() {
        return gallina2;
    }

    public boolean isGallinaMuerta2() {
        return gallinaMuerta2;
    }
    
    @Override
    public void aumentarProduccion() {
        produccionSinDestazar += getAumentoSinDestazar();
        produccionConDestazar += getAumentoConDestazar();
        if (getCelda().tieneAnimal() && !gallinaMuerta1) {
            if (polluelo2) {
                produccionSinDestazar -= produccionSinDestazarGallina2;
                produccionConDestazar -= produccionConDestazarGallina2;
            }
            produccionSinDestazarGallina2 += getAumentoSinDestazar();
            produccionConDestazarGallina2 += getAumentoConDestazar();
            
            produccionSinDestazar += produccionSinDestazarGallina2;
            produccionConDestazar += produccionConDestazarGallina2;
        }
    }
    
    @Override
    protected void tiempoDeVida() {
        while((gallinaUno() || gallinaDos()) && !getDestazado()) {
            try {
                Thread.sleep(1000);
                segundosVivo++;
                tiempoSinComer++;
                contadorCalcularProduccion++;
                calcularProduccion();
                verificacionAlimentacionAutomatica();
                procesosDeGallinaDos();
                verificacionActualizarImagen();
            } catch (InterruptedException e) {
                if (!getPausar()) {
                    tiempoSinComer = 0;
                    tiempoSinComerGallina2 = 0;
                } else {
                    pausarHilo();
                }
            }
        }
    }
    
    private boolean gallinaUno() {
        return  segundosVivo < getMaximoTiempoDeVida() && tiempoSinComer < getTiempoMaximoSinComer();
    }
    
    private boolean gallinaDos() {
        if (!getCelda().tieneAnimal()) {
            return false;
        } else {
            return segundosVivoGallina2 < getMaximoTiempoDeVida() && tiempoSinComerGallina2 < getTiempoMaximoSinComer();
        }
    }
    
    private void procesosDeGallinaDos() {
        if (!polluelo2 && getCelda().tieneAnimal()) {
            produccionSinDestazar += produccionSinDestazarGallina2;
            produccionConDestazar += produccionConDestazarGallina2;
        }
        if (getCelda().tieneAnimal()) {
            polluelo2 = true;
            segundosVivoGallina2++;
            tiempoSinComerGallina2++;
            contadorCalcularProduccion2++;
        }
    }
    
    @Override
    protected void verificacionActualizarImagen() {
        if ((segundosVivo == getMaximoTiempoDeVida() / 3)) {
            gallina1 = true;
            getHiloImagen().interrupt();
        }
        if (segundosVivo == getMaximoTiempoDeVida()) {
            gallinaMuerta1 = true;
            getHiloImagen().interrupt();
            produccionSinDestazar = produccionSinDestazarGallina2;
            produccionConDestazar = produccionConDestazarGallina2;
        }
        if (segundosVivoGallina2 == getMaximoTiempoDeVida() / 3) {
            gallina2 = true;
            getHiloImagen().interrupt();
        }
        if (segundosVivoGallina2 == getMaximoTiempoDeVida()) {
            gallinaMuerta2 = true;
            getHiloImagen().interrupt();
        }
    }
    
}
