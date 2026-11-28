
package CreacionesDelJugador.Gallina;

import CreacionesDelJugador.Animal;

public class AnimalGallina extends Animal {
    
    private String polluelo;
    private String gallina;
    private String gallinaMuerta;
    private String dosPolluelos;
    private String gallinaMasPolluelo;
    private String gallinaMuertaMasPolluelo;
    private String dosGallinas;
    private String gallinaMuertaMasGallina;
    private String gallinasMuertas;

    public AnimalGallina(int tamaño, String nombre, int precioCria, int tiempoMaximoComer, int tiempoMaximoDeVida, int produccionInicialSinDestazar, 
            int aumentoSinDestasar, int valorRecuperacionSinDestazar, int produccionInicialDestazado, int aumentoDestazado, int valorRecuperacionDestazado) {
        super(tamaño, nombre, precioCria, tiempoMaximoComer, tiempoMaximoDeVida, produccionInicialSinDestazar, 
                aumentoSinDestasar, valorRecuperacionSinDestazar, produccionInicialDestazado, aumentoDestazado, valorRecuperacionDestazado);
        inicializarImagenes();
    }

    public String getPolluelo() {
        return polluelo;
    }

    public String getGallina() {
        return gallina;
    }

    public String getGallinaMuerta() {
        return gallinaMuerta;
    }

    public String getDosPolluelos() {
        return dosPolluelos;
    }

    public String getGallinaMasPolluelo() {
        return gallinaMasPolluelo;
    }

    public String getGallinaMuertaMasPolluelo() {
        return gallinaMuertaMasPolluelo;
    }

    public String getDosGallinas() {
        return dosGallinas;
    }

    public String getGallinaMuertaMasGallina() {
        return gallinaMuertaMasGallina;
    }

    public String getGallinasMuertas() {
        return gallinasMuertas;
    }
    
    private void inicializarImagenes() {
        String raizImagen = "/imagenes/granja/animales/";
        polluelo = raizImagen+"polluelo.png";
        gallina = raizImagen+"gallina.png";
        gallinaMuerta = raizImagen+"gallinaMuerta.png";
        dosPolluelos = raizImagen+"dosPolluelos.png";
        gallinaMasPolluelo = raizImagen+"gallinaMasPolluelo.png";
        gallinaMuertaMasPolluelo = raizImagen+"gallinaMuertaMasPolluelo.png";
        dosGallinas = raizImagen+"dosGallinas.png";
        gallinaMuertaMasGallina = raizImagen+"gallinaMuertaMasGallina.png";
        gallinasMuertas = raizImagen+"gallinasMuertas.png";
    }

}
