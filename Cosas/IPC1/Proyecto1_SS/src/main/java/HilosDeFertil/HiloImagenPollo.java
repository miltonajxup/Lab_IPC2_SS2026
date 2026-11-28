
package HilosDeFertil;

import CreacionesDelJugador.Gallina.AnimalGallina;
import GeneracionDeColonia.Celda;

public class HiloImagenPollo extends Thread {
    
    private Celda celda;
    private HiloAlimentarPollo hiloGallina;
    private String polluelo;
    private String gallina;
    private String gallinaMuerta;
    private String dosPolluelos;
    private String gallinaMasPolluelo;
    private String gallinaMuertaMasPolluelo;
    private String dosGallinas;
    private String gallinaMuertaMasGallina;
    private String gallinasMuertas;
    private boolean mantener;

    public HiloImagenPollo(Celda celda, AnimalGallina animalGallina) {
        this.celda = celda;
        polluelo = animalGallina.getPolluelo();
        gallina = animalGallina.getGallina();
        gallinaMuerta = animalGallina.getGallinaMuerta();
        dosPolluelos = animalGallina.getDosPolluelos();
        gallinaMasPolluelo = animalGallina.getGallinaMasPolluelo();
        gallinaMuertaMasPolluelo = animalGallina.getGallinaMuertaMasPolluelo();
        dosGallinas = animalGallina.getDosGallinas();
        gallinaMuertaMasGallina = animalGallina.getGallinaMuertaMasGallina();
        gallinasMuertas = animalGallina.getGallinasMuertas();
    }
    
    public void setHiloAlimentar(HiloAlimentarPollo hiloPollo) {
        this.hiloGallina = hiloPollo;
    }
    
    @Override
    public void run() {
        juegoDeImagenes();
    }
    
    private void juegoDeImagenes() {
        imagenPolluelo();
        imagenGallina();
        imagenGallinaMuerta();
        imagenDosPolluelos();
        imagenGallinaMasPolluelo();
        imagenGallinaMuertaMasPolluelo();
        imagenDosGallinas();
        imagenGallinaMuertaMasGallina();
        imagenGallinasMuertas();
    }
    
    private void imagenPolluelo() {
        celda.agregarImagen(polluelo);
        mantenerHilo();
    }
    
    private void imagenGallina() {
        if (!celda.tieneAnimal()) {
            celda.agregarImagen(gallina);
            mantenerHilo();
        }
    }
    
    private void imagenGallinaMuerta() {
        if (!celda.tieneAnimal()) {
            celda.agregarImagen(gallinaMuerta);
            mantenerHilo();
        }
    }
    
    private void imagenDosPolluelos() {
        if (celda.tieneAnimal() && !hiloGallina.isGallina1()) {
            celda.agregarImagen(dosPolluelos);
            mantenerHilo();
        }
    }
    
    private void imagenGallinaMasPolluelo() {
        if (celda.tieneAnimal() && !hiloGallina.isGallinaMuerta1()) {
            celda.agregarImagen(gallinaMasPolluelo);
            mantenerHilo();
        }
    }
    
    private void imagenGallinaMuertaMasPolluelo() {
        if (celda.tieneAnimal() && !hiloGallina.isGallina2() && hiloGallina.isGallinaMuerta1()) {
            celda.agregarImagen(gallinaMuertaMasPolluelo);
            mantenerHilo();
        }
    }
    
    private void imagenDosGallinas() {
        if (celda.tieneAnimal() && !hiloGallina.isGallinaMuerta1() && !hiloGallina.isGallinaMuerta2()) {
            celda.agregarImagen(dosGallinas);
            mantenerHilo();
        }
    }
    
    private void imagenGallinaMuertaMasGallina() {
        if (celda.tieneAnimal() && hiloGallina.isGallinaMuerta1() && !hiloGallina.isGallinaMuerta2()) {
            celda.agregarImagen(gallinaMuertaMasGallina);
            mantenerHilo();
        }
    }
    
    private void imagenGallinasMuertas() {
        if (celda.tieneAnimal() && hiloGallina.isGallinaMuerta1() && hiloGallina.isGallinaMuerta2()) {
            celda.agregarImagen(gallinasMuertas);
        }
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
