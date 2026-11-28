
package HilosDeFertil;

import CreacionesDelJugador.Vaca.AnimalVaca;
import GeneracionDeColonia.Celda;

public class HiloImagenVaca extends Thread {
    
    private Celda celda;
    private Celda celdaCabeza;
    private Celda celdaTrasera;
    private String imagenInicialCabeza;
    private String imagenInicialTrasera;
    private String imagenCrecidoCabeza;
    private String imagenCrecidoTrasera;
    private String imagenMuertoCabeza;
    private String imagenMuertoTrasera;
    private boolean mantener;

    public HiloImagenVaca(Celda celda, AnimalVaca vaca) {
        this.celda = celda;
        this.imagenInicialCabeza = vaca.getImagenInicialCabeza();
        this.imagenInicialTrasera = vaca.getImagenInicialTrasero();
        this.imagenCrecidoCabeza = vaca.getImagenCrecidoCabeza();
        this.imagenCrecidoTrasera = vaca.getImagenCrecidoTrasero();
        this.imagenMuertoCabeza = vaca.getImagenMuertoCabeza();
        this.imagenMuertoTrasera = vaca.getImagenMuertoTrasero();
    }
    
    @Override
    public void run() {
        colocarImagenInicial();
        
        animalCrece();
        
        animalMuere();
    }
    
    private void colocarImagenInicial() {
        int posicionX = celda.getImgDelBoton().getX();
        if (posicionX == 20) {
            celdaCabeza = celda;
            celdaTrasera = celda.getCompañero();
        } else {
            celdaCabeza = celda.getCompañero();
            celdaTrasera = celda;
        }
        celdaCabeza.agregarImagen(imagenInicialCabeza);
        celdaTrasera.agregarImagen(imagenInicialTrasera);
    }
    
    private void animalCrece () {
        mantenerHilo();
        celdaCabeza.agregarImagen(imagenCrecidoCabeza);
        celdaTrasera.agregarImagen(imagenCrecidoTrasera);
    }
    
    private void animalMuere() {
        mantenerHilo();
        celdaCabeza.agregarImagen(imagenMuertoCabeza);
        celdaTrasera.agregarImagen(imagenMuertoTrasera);
    }
    
    private void mantenerHilo() {
        mantener = true;
        while (mantener) {
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                mantener = false;
            }
        }
    }
    
}
