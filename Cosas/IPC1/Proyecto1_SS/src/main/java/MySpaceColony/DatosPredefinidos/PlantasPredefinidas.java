/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MySpaceColony.DatosPredefinidos;

import CreacionesDelJugador.Arbol.PlantaArbol;
import CreacionesDelJugador.Semillas.PlantaDeGrano;

/**
 *
 * @author millin-115
 */
public class PlantasPredefinidas {
    
    private PlantaDeGrano[] plantasDeGranos;
    private PlantaArbol[] plantasArbol;
    private int tamaño;
    
    public PlantasPredefinidas(PlantaDeGrano[] plantasDeGranos, PlantaArbol[] plantasArbol, int tamaño) {
        this.plantasDeGranos = plantasDeGranos;
        this.plantasArbol = plantasArbol;
        this.tamaño = tamaño;
    }
    
    public void inicializarPlantasIniciales() {
        String nombre1 = "Maiz";
        int costoPorSemilla = 5;
        int cantidadNecesariaParaSembrar = 2;
        int tiempoMaximoParaCrecer = 20;
        int tiempoMaximoParaDegradarse = 40;
        int valorRecuperacionVida = 20;
        String raizImagen = "/imagenes/granja/plantas/";
        String direccionImagenInicial = raizImagen+"semillaSinCrecer.png";
        String direccionImagenRecolectar = raizImagen+"maizCrecido1.png";
        String direccionImagenPodrida = raizImagen+"maizPodrido1.png";
        String direccionImagenIcono = raizImagen+"maiz1.png";
        plantasDeGranos[0] = new PlantaDeGrano(nombre1, direccionImagenInicial, direccionImagenRecolectar, direccionImagenPodrida, 
                direccionImagenIcono, costoPorSemilla, cantidadNecesariaParaSembrar, tiempoMaximoParaCrecer, tiempoMaximoParaDegradarse,
                valorRecuperacionVida, tamaño);
        
        //plantasDeGranos[0].actualizarUnidadesSemilla(0, 14);
        
//        String nombre2 = "piña";
//        int costoPorSemilla2 = 8;
//        int cantidadNecesariaParaSembrar2 = 2;
//        int tiempoMaximoParaCrecer2 = 11;
//        int tiempoMaximoParaDegradarse2 = 12;
//        int valorRecuperacionVida2 = 2;
//        String direccionImagenInicial2 = raizImagen+"semillaSinCrecer.png";
//        String direccionImagenRecolectar2 = raizImagen+"maizCrecido2.png";
//        String direccionImagenPodrida2 = raizImagen+"maizPodrido2.png";
//        String direccionImagenIcono2 = raizImagen+"maiz2.png";
//        
//        plantasDeGranos[1] = new PlantaDeGrano(nombre2, direccionImagenInicial2, direccionImagenRecolectar2, direccionImagenPodrida2,
//                direccionImagenIcono2, costoPorSemilla2, cantidadNecesariaParaSembrar2, tiempoMaximoParaCrecer2, tiempoMaximoParaDegradarse2,
//                valorRecuperacionVida2, plantasDeGranos.length);
        
        
        String nombre3 = "Manzana";
        int costoPorSemilla3 = 7;
        int cantidadNecesariaParaSembrar3 = 3;
        int tiempoMaximoParaCrecer3 = 15;
        int tiempoMaximoParaDegradarse3 = 20;
        int valorRecuperacionVida3 = 10;
        String direccionImagenInicial3 = raizImagen+"brote1.png";
        String direccionImagenRecolectar3 = raizImagen+"arbolConFruto1.png";
        String direccionImagenPodrida3 = raizImagen+"manzanaPodrida1.png";
        String direccionImagenIcono3 = raizImagen+"manzana1.png";
        
        plantasArbol[0] = new PlantaArbol(nombre3, direccionImagenInicial3, direccionImagenRecolectar3, direccionImagenPodrida3,
                direccionImagenIcono3, costoPorSemilla3, cantidadNecesariaParaSembrar3, tiempoMaximoParaCrecer3, tiempoMaximoParaDegradarse3,
                valorRecuperacionVida3, tamaño);
        
        plantasArbol[0].setDireccionImagenArbol(raizImagen+"arbol1.png");
        plantasArbol[0].setDireccionImagenArbolPodrido(raizImagen+"arbolPodrido1.png");
        
        //plantasArbol[0].actualizarUnidadesSemilla(0, 16);
        
    }
    
}
