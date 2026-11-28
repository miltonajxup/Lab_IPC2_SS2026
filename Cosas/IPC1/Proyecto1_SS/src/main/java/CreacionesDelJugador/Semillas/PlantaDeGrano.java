
package CreacionesDelJugador.Semillas;

import CreacionesDelJugador.Planta;

public class PlantaDeGrano extends Planta {

    public PlantaDeGrano(String nombreDeLaPlanta, String direccionImagenInicial, String direccionImagenCrecida, String direccionImagenPodrida,
            String direccionIconoDeAlimento, int costoPorSemilla, int cantidadNecesariaParaSembrar, int tiempoMaximoParaCrecer, int tiempoMaximoParaDegradarse,
            int valorRecuperacionVida, int tamaño) {
        super(nombreDeLaPlanta, direccionImagenInicial, direccionImagenCrecida, direccionImagenPodrida,
                direccionIconoDeAlimento, costoPorSemilla, cantidadNecesariaParaSembrar, tiempoMaximoParaCrecer, tiempoMaximoParaDegradarse,
                valorRecuperacionVida, tamaño);
    }
    
}
