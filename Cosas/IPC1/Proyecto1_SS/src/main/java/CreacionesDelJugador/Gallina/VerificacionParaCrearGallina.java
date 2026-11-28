
package CreacionesDelJugador.Gallina;

import CreacionesDelJugador.DiseñadorDeAnimales;
import CreacionesDelJugador.Productos.ProductosDisponibles;
import CreacionesDelJugador.VerificacionParaCrearAnimales;
import Exceptions.CreacionDelUsuarioException;
import VentanasDeDatosPartida.MenuParaCrear;

/**
 *
 * @author millin-115
 */
public class VerificacionParaCrearGallina extends VerificacionParaCrearAnimales {

    public VerificacionParaCrearGallina(MenuParaCrear menuParaCrear, DiseñadorDeAnimales creador, AnimalGallina[] gallinas) {
        super(menuParaCrear, creador, gallinas);
    }

    @Override
    protected void crearAnimal(String nombre, int precio, int tiempoMaximoComer, int tiempoMaximoDeVida, int produccionInicialSinDestazar, int aumentoSinDestazar, 
            int valorRecuperacionDeVidaSinDestazar, int produccionInicialDestazado, int aumentoDestazado, int valorRecuperacionDeVidaDestazado) {
        getGallinas()[getIteradorLibre()] = new AnimalGallina(getGallinas().length, nombre, precio, tiempoMaximoComer, tiempoMaximoDeVida, produccionInicialSinDestazar, 
                aumentoSinDestazar, valorRecuperacionDeVidaSinDestazar, produccionInicialDestazado, aumentoDestazado, valorRecuperacionDeVidaDestazado);
        ProductosDisponibles productosGallina = new ProductosDisponibles(getGallinas(), getGallinas().length);
        productosGallina.inicializarGallinas();
        getGallinas()[getIteradorLibre()].setProductosSinDestazar(productosGallina.getSinDestazarGallina());
        getGallinas()[getIteradorLibre()].setProductosDestazados(productosGallina.getDestazadoGallina());
    }

    @Override
    protected void calcularUltimoIteradorAnimal() throws CreacionDelUsuarioException {
        for (int i = 0; i < getGallinas().length; i++) {
            if (getGallinas()[i] == null) {
                setIteradorLibre(i);
                return;
            }
        }
        throw new CreacionDelUsuarioException("Ya no existen mas espacios para la creacion de mas gallinas");
    }
    
    @Override
    protected String revisarNombreDuplicado() throws CreacionDelUsuarioException {
        String nombrePropuesto = getCreador().getEspacioNombre().getText().toLowerCase(); 
        String nombrePlantaActual;
        for (int i = 0; i < getIteradorLibre(); i++) {
            nombrePlantaActual = getGallinas()[i].getNombre().toLowerCase();
            if (nombrePropuesto.equals(nombrePlantaActual)) {
                throw new CreacionDelUsuarioException("El nombre de la Gallina ya esta en uso");
            }
        }
        return nombrePropuesto;
    }

    @Override
    public void arreglarVentana() {
        getCreador().getTextoTitulo().setText("Diseña tu propia Gallina Galactica");
    }

}
