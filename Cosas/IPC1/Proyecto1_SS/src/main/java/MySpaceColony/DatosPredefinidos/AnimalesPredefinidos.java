/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MySpaceColony.DatosPredefinidos;

import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Productos.ProductosDisponibles;
import CreacionesDelJugador.Vaca.AnimalVaca;

/**
 *
 * @author millin-115
 */
public class AnimalesPredefinidos {
    
    private AnimalGallina[] gallinas;
    private AnimalVaca[] vacas;
    private ProductosDisponibles productosDisponibles;
    private int tamaño;
    
    public AnimalesPredefinidos(AnimalGallina[] gallinas, AnimalVaca[] vacas, int tamaño) {
        this.gallinas = gallinas;
        this.vacas = vacas;
        this.tamaño = tamaño;
    }
    
    public void setProductosDisponibles(ProductosDisponibles productosDisponibles) {
        this.productosDisponibles = productosDisponibles;
    }
    
    public void inicializarAnimalesPredefinidos() {
        //Gallina predefinida
        String nombreG0 = "Gallina";
        int precioCriaG0 = 15;
        int tiempoMaximoSinComerG0 = 30;
        int tiempoMaximoDeVidaG0 = 60;
        int produccionInicialSinDestazarG0 = 5;
        int aumentoSinDestazarG0 = 5;
        int valorRecuperacionVida1G0 = 5;
        int produccionInicialDestazadoG0 = 10;
        int aumentoDestazadoG0 = 10;
        int valorRecuperacionVida2G0 = 10;
        gallinas[0] = new AnimalGallina(tamaño, nombreG0, precioCriaG0, tiempoMaximoSinComerG0, tiempoMaximoDeVidaG0,
                produccionInicialSinDestazarG0, aumentoSinDestazarG0, valorRecuperacionVida1G0,
                produccionInicialDestazadoG0, aumentoDestazadoG0, valorRecuperacionVida2G0);
        
        
        
        //Vaca predefinida
        String nombreV0 = "Vaca";
        int precioCriaV0 = 25;
        int tiempoMaximoSinComerV0 = 30;
        int tiempoMaximoDeVidaV0 = 90;
        int produccionInicialSinDestazarV0 = 12;
        int aumentoSinDestazarV0 = 6;
        int valorRecuperacionVida1V0 = 7;
        int produccionInicialDestazadoV0 = 100;
        int aumentoDestazadoV0 = 100;
        int valorRecuperacionVida2V0 = 15;
        vacas[0] = new AnimalVaca(tamaño, nombreV0, precioCriaV0, tiempoMaximoSinComerV0, tiempoMaximoDeVidaV0,
                produccionInicialSinDestazarV0, aumentoSinDestazarV0, valorRecuperacionVida1V0, 
                produccionInicialDestazadoV0, aumentoDestazadoV0, valorRecuperacionVida2V0);
        
    }
    
    public void iniciarProductosGallina(ProductosDisponibles productosDisponibles) {
        gallinas[0].setProductosSinDestazar(productosDisponibles.getSinDestazarGallina());
        gallinas[0].setProductosDestazados(productosDisponibles.getDestazadoGallina());
    }
    
    public void iniciarProductosVacas(ProductosDisponibles productosDisponibles) {
        vacas[0].setProductosSinDestazar(productosDisponibles.getSinDestazarVaca());
        vacas[0].setProductosDestazados(productosDisponibles.getDestazadoVaca());
    }
    
}
