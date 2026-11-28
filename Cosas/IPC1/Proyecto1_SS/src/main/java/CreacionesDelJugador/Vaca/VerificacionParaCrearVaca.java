
package CreacionesDelJugador.Vaca;

import CreacionesDelJugador.DiseñadorDeAnimales;
import CreacionesDelJugador.Productos.ProductosDisponibles;
import CreacionesDelJugador.VerificacionParaCrearAnimales;
import Exceptions.CreacionDelUsuarioException;
import VentanasDeDatosPartida.MenuParaCrear;

/**
 *
 * @author millin-115
 */
public class VerificacionParaCrearVaca extends VerificacionParaCrearAnimales {

    public VerificacionParaCrearVaca(MenuParaCrear menuParaCrear, DiseñadorDeAnimales creador, AnimalVaca[] vacas) {
        super(menuParaCrear, creador, vacas);
    }

    @Override
    protected void crearAnimal(String nombre, int precio, int tiempoMaximoComer, int tiempoMaximoDeVida, int produccionInicialSinDestazar, int aumentoSinDestazar, int valorRecuperacionDeVidaSinDestazar, int produccionInicialDestazado, int aumentoDestazado, int valorRecuperacionDeVidaDestazado) {
        getVacas()[getIteradorLibre()] = new AnimalVaca(getVacas().length, nombre, precio, tiempoMaximoComer, tiempoMaximoDeVida, produccionInicialSinDestazar, 
                aumentoSinDestazar, valorRecuperacionDeVidaSinDestazar, produccionInicialDestazado, aumentoDestazado, valorRecuperacionDeVidaDestazado);
        ProductosDisponibles productosVaca = new ProductosDisponibles(getVacas(), getVacas().length);
        productosVaca.inicializarVacas();
        getVacas()[getIteradorLibre()].setProductosSinDestazar(productosVaca.getSinDestazarVaca());
        getVacas()[getIteradorLibre()].setProductosDestazados(productosVaca.getDestazadoVaca());
    }

    @Override
    protected void calcularUltimoIteradorAnimal() throws CreacionDelUsuarioException {
        for (int i = 0; i < getVacas().length; i++) {
            if (getVacas()[i] == null) {
                setIteradorLibre(i);
                return;
            }
        }
        throw new CreacionDelUsuarioException("Ya no existen mas espacios para la creacion de mas vacas");
    }
    
    
    @Override
    protected String revisarNombreDuplicado() throws CreacionDelUsuarioException {
        String nombrePropuesto = getCreador().getEspacioNombre().getText().toLowerCase(); 
        String nombrePlantaActual;
        for (int i = 0; i < getIteradorLibre(); i++) {
            nombrePlantaActual = getVacas()[i].getNombre().toLowerCase();
            if (nombrePropuesto.equals(nombrePlantaActual)) {
                throw new CreacionDelUsuarioException("El nombre de la Vaca ya esta en uso");
            }
        }
        return nombrePropuesto;
    }

    @Override
    public void arreglarVentana() {
        getCreador().getTextoTitulo().setText("Diseña tu propia Vaca Cosmica");
    }

}
