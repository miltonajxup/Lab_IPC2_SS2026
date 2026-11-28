
package CreacionesDelJugador.Vaca;

import CreacionesDelJugador.Animal;

/**
 *
 * @author millin-115
 */
public class AnimalVaca extends Animal {
    
    private String imagenVacaIcono;
    private String imagenInicialCabeza;
    private String imagenInicialTrasero;
    private String imagenCrecidoCabeza;
    private String imagenCrecidoTrasero;
    private String imagenMuertoCabeza;
    private String imagenMuertoTrasero;
    
    public AnimalVaca(int tamaño, String nombre, int precioCria, int tiempoMaximoComer, int tiempoMaximoDeVida, int produccionInicialSinDestazar, 
            int aumentoSinDestasar, int valorRecuperacionSinDestazar, int produccionInicialDestazado, int aumentoDestazado, int valorRecuperacionDestazado) {
        super(tamaño, nombre, precioCria, tiempoMaximoComer, tiempoMaximoDeVida, produccionInicialSinDestazar, 
                aumentoSinDestasar, valorRecuperacionSinDestazar, produccionInicialDestazado, aumentoDestazado, valorRecuperacionDestazado);
        inicializarImagenes();
    }
    
    public String getVacaIcono() {
        return imagenVacaIcono;
    }

    public String getImagenInicialCabeza() {
        return imagenInicialCabeza;
    }

    public String getImagenInicialTrasero() {
        return imagenInicialTrasero;
    }

    public String getImagenCrecidoCabeza() {
        return imagenCrecidoCabeza;
    }

    public String getImagenCrecidoTrasero() {
        return imagenCrecidoTrasero;
    }

    public String getImagenMuertoCabeza() {
        return imagenMuertoCabeza;
    }

    public String getImagenMuertoTrasero() {
        return imagenMuertoTrasero;
    }

    private void inicializarImagenes() {
        String raizImagen = "/imagenes/granja/animales/";
        imagenVacaIcono = raizImagen+"vacaIcono.png";
        imagenInicialCabeza = raizImagen+"vacaCriaCabeza.png";
        imagenInicialTrasero = raizImagen+"vacaCriaTrasero.png";
        imagenCrecidoCabeza = raizImagen+"vacaCrecidaCabeza.png";
        imagenCrecidoTrasero = raizImagen+"vacaCrecidaTrasero.png";
        imagenMuertoCabeza = raizImagen+"vacaMuertaCabeza.png";
        imagenMuertoTrasero = raizImagen+"vacaMuertaTrasero.png";
    }
    
}
