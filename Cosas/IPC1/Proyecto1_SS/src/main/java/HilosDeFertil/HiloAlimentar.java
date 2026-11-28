
package HilosDeFertil;

import GeneracionDeColonia.Celda;
import CreacionDeListeners.CreacionDeListener;
import CreacionesDelJugador.Animal;
import Exceptions.CreditosException;
import VentanasDeOpciones.Animales.AlimentosAutomaticos;

public class HiloAlimentar extends Thread {
    
    private final CreacionDeListener listener;
    private final Celda celda;
    private final Thread hiloImagen;
    private final AlimentosAutomaticos alimentosAutomaticos;
    private boolean destazado;
    private boolean pausar;
    
    protected int produccionSinDestazar;
    protected int produccionConDestazar;
    protected int contadorCalcularProduccion;
    private int aumentoSinDestazar;
    private int aumentoConDestazar;
    
    private final int tiempoMaximoDeVida;
    private final int tiempoMaximoSinComer;
    private final int segundosAntesAlimentacion;
    private final int momentoDeAumentoNatural;
    private int momentoDeVejez;
    protected int segundosVivo;
    protected int tiempoSinComer;
    
    public HiloAlimentar (CreacionDeListener listener, Celda celda, Animal animal, Thread hiloImagen) {
        this.listener = listener;
        this.celda = celda;
        this.hiloImagen = hiloImagen;
        alimentosAutomaticos = listener.getVentana().getAlimentosAutomaticos();
        destazado = false;
        produccionSinDestazar = animal.getProduccionInicialSinDestazar();
        produccionConDestazar = animal.getProduccionInicialDestazado();
        aumentoSinDestazar = animal.getAumentoSinDestasar();
        aumentoConDestazar = animal.getAumentoDestazado();
        tiempoMaximoDeVida = animal.getTiempoMaximoDeVida();
        tiempoMaximoSinComer = animal.getTiempoMaximoComer();
        segundosAntesAlimentacion = 2;
        momentoDeAumentoNatural = 7;
        segundosVivo = 0;
        tiempoSinComer = 0;
    }
    
    protected Celda getCelda() {
        return celda;
    }
    
    public Thread getHiloImagen() {
        return hiloImagen;
    }
    
    public int getProduccionSinDestazar() {
        return produccionSinDestazar;
    }
    
    public int getProduccionConDestasar() {
        return produccionConDestazar;
    }
    
    protected int getAumentoSinDestazar() {
        return aumentoSinDestazar;
    }
    
    protected int getAumentoConDestazar() {
        return aumentoConDestazar;
    }
    
    protected int getMaximoTiempoDeVida() {
        return tiempoMaximoDeVida;
    }
    
    protected int getTiempoMaximoSinComer() {
        return tiempoMaximoSinComer;
    }
    
    protected int getMomentoDeAumento() {
        return momentoDeAumentoNatural;
    }
    
    protected int getMomentoDeVejez() {
        return momentoDeVejez;
    }
    
    protected int getSegundosVivo() {
        return segundosVivo;
    }
    
    public boolean getDestazado() {
        return destazado;
    }
    
    public void setDestazado(boolean destazado) {
        this.destazado = destazado;
    }
    
    public boolean getPausar() {
        return pausar;
    }
    
    public void setPausar(boolean pausar) {
        this.pausar = pausar;
    }
    
    public void aumentarProduccion() {
        produccionSinDestazar += aumentoSinDestazar;
        produccionConDestazar += aumentoConDestazar;
    }
    
    protected void decrementoProduccion() {
        correccionDeDecremento();
        produccionSinDestazar -= (aumentoSinDestazar-1);
        produccionConDestazar -= (aumentoConDestazar-1);
    }
    
    @Override
    public void run() {
        calcularMomentoDeVejez();
        tiempoDeVida();
        activarMuerte();
    }
    
    private void calcularMomentoDeVejez() {
        momentoDeVejez = (tiempoMaximoDeVida/3)*2;
    }
    
    protected void tiempoDeVida() {
        
    }
    
    protected void calcularProduccion() {
        if (contadorCalcularProduccion == momentoDeAumentoNatural  && segundosVivo < momentoDeVejez) {
            aumentarProduccion();
            contadorCalcularProduccion = 0;
        } else if (contadorCalcularProduccion == momentoDeAumentoNatural && segundosVivo >= momentoDeVejez) {
            decrementoProduccion();
            contadorCalcularProduccion = 0;
        }
    }
    
    protected void verificacionAlimentacionAutomatica() {
        if (tiempoSinComer == (tiempoMaximoSinComer - segundosAntesAlimentacion)) {
            alimentosAutomaticos.alimentarDeFormaAutomatica(celda);
        }
    }
    
    private void activarMuerte() {
        if (!destazado) {
            while (hiloImagen.isAlive()) {
                hiloImagen.interrupt();
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                }
            }
            try {
                listener.bloquearBoton(celda);
            } catch (CreditosException e) {
            }
        }
        
    }
    
    protected void verificacionActualizarImagen() {
        //El animal decide como y cuando se actualiza
    }
    
    protected void correccionDeDecremento() {
        if (aumentoSinDestazar-1 <= 0) {
            aumentoSinDestazar = 1;
        }
        if (aumentoConDestazar-1 <= 0) {
            aumentoConDestazar = 1;
        }
    }
    
    protected void pausarHilo() {
        while (pausar) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                pausar = false;
            }
        }
    }
    
}
