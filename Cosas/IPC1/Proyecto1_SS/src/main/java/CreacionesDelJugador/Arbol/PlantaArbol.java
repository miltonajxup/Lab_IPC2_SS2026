
package CreacionesDelJugador.Arbol;

import CreacionesDelJugador.Planta;

public class PlantaArbol extends Planta {
    
    private String direccionImagenArbol;
    private String direccionImagenArbolPodrido;
    
    public PlantaArbol(String nombreDeLaPlanta, String direccionImagenInicial, String direccionImagenCrecida, String direccionImagenPodrida,
            String direccionIconoDeAlimento, int costoPorSemilla, int cantidadNecesariaParaSembrar, int tiempoMaximoParaCrecer, int tiempoMaximoParaDegradarse,
            int valorRecuperacionVida, int tamaño) {
        super(nombreDeLaPlanta, direccionImagenInicial, direccionImagenCrecida, direccionImagenPodrida,
                direccionIconoDeAlimento, costoPorSemilla, cantidadNecesariaParaSembrar, tiempoMaximoParaCrecer, tiempoMaximoParaDegradarse,
                valorRecuperacionVida, tamaño);
    }

    public String getDireccionImagenArbol() {
        return direccionImagenArbol;
    }

    public void setDireccionImagenArbol(String direccionImagenArbol) {
        this.direccionImagenArbol = direccionImagenArbol;
    }

    public String getDireccionImagenArbolPodrido() {
        return direccionImagenArbolPodrido;
    }

    public void setDireccionImagenArbolPodrido(String direccionImagenArbolPodrido) {
        this.direccionImagenArbolPodrido = direccionImagenArbolPodrido;
    }

    
}
