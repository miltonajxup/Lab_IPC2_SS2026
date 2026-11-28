/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CreacionesDelJugador.Productos;

import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoDestazado;
import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoSinDestazar;
import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Vaca.AnimalVaca;

/**
 *
 * @author millin-115
 */
public class ProductosDisponibles {
    
    private AnimalGallina[] gallinas;
    private AnimalVaca[] vacas;
    private ProductoSinDestazar[][] sinDestazarGallina;
    private ProductoDestazado[][] destazadoGallina;
    private ProductoSinDestazar[][] sinDestazarVaca;
    private ProductoDestazado[][] destazadoVaca;
    
    public ProductosDisponibles(AnimalGallina[] gallinas, AnimalVaca[] vacas, int tamañoJugadores) {
        this.gallinas = gallinas;
        this.vacas = vacas;
        sinDestazarGallina = new ProductoSinDestazar[1][tamañoJugadores];
        destazadoGallina = new ProductoDestazado[1][tamañoJugadores];
        sinDestazarVaca = new ProductoSinDestazar[1][tamañoJugadores];
        destazadoVaca = new ProductoDestazado[2][tamañoJugadores];
    }
    
    public ProductosDisponibles(AnimalGallina[] gallinas, int tamañoJugadores) {
        this.gallinas = gallinas;
        sinDestazarGallina = new ProductoSinDestazar[1][tamañoJugadores];
        destazadoGallina = new ProductoDestazado[1][tamañoJugadores];
    }
    
    public ProductosDisponibles(AnimalVaca[] vacas, int tamañoJugadores) {
        this.vacas = vacas;
        sinDestazarVaca = new ProductoSinDestazar[1][tamañoJugadores];
        destazadoVaca = new ProductoDestazado[2][tamañoJugadores];
    }

    public ProductoSinDestazar[][] getSinDestazarGallina() {
        return sinDestazarGallina;
    }

    public ProductoDestazado[][] getDestazadoGallina() {
        return destazadoGallina;
    }

    public ProductoSinDestazar[][] getSinDestazarVaca() {
        return sinDestazarVaca;
    }

    public ProductoDestazado[][] getDestazadoVaca() {
        return destazadoVaca;
    }
    
    public void inicializarGallinas() {
        String imagenHuevo = "/imagenes/productos/huevo.png";
        String imagenCarnePollo = "/imagenes/productos/carnePollo.png";
        for (int i = 0; i < sinDestazarGallina.length; i++) {
            for (int j = 0; j < sinDestazarGallina[0].length; j++) {
                sinDestazarGallina[i][j] = new ProductoSinDestazar("Huevo", imagenHuevo, 100, gallinas[i].getValorRecuperacionSinDestazar());
            }
        }
        for (int i = 0; i < destazadoGallina.length; i++) {
            for (int j = 0; j < destazadoGallina[0].length; j++) {
                destazadoGallina[i][j] = new ProductoDestazado("Carne", imagenCarnePollo, 100, gallinas[i].getValorRecuperacionDestazado());
            }
        }
    }
    
    public void inicializarVacas() {
        String imagenLeche = "/imagenes/productos/leche.png";
        String imagenCarneVaca = "/imagenes/productos/carneVaca.png";
        String imagenCuero = "/imagenes/productos/cuero.png";
        for (int i = 0; i < sinDestazarVaca.length; i++) {
            for (int j = 0; j < sinDestazarVaca[0].length; j++) {
                sinDestazarVaca[i][j] = new ProductoSinDestazar("Leche", imagenLeche, 100, vacas[i].getValorRecuperacionSinDestazar());
            }
        }
        for (int i = 0; i < destazadoVaca.length; i+=2) {
            for (int j = 0; j < destazadoVaca[0].length; j++) {
                destazadoVaca[i][j] = new ProductoDestazado("Carne", imagenCarneVaca, 75, vacas[i].getValorRecuperacionDestazado());
                destazadoVaca[i+1][j] = new ProductoDestazado("Cuero", imagenCuero, 25);
            }
        }
    }

}
