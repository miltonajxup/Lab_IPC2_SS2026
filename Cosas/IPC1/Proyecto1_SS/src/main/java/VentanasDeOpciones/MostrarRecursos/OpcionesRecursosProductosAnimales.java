
package VentanasDeOpciones.MostrarRecursos;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoDestazado;
import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoSinDestazar;
import CreacionesDelJugador.Animal;
import MySpaceColony.VentanaMyColony;
import VentanasDeOpciones.OpcionesDeAnimales;
import VentanasDeOpciones.PlantillaOpcion;
import VentanasDeOpciones.VentanaDeOpciones;

public class OpcionesRecursosProductosAnimales extends OpcionesDeAnimales {

    public OpcionesRecursosProductosAnimales(VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones) {
        super(ventana, arreglos, ventanaOpciones);
    }

    @Override
    protected void botonesAnimales() {
        for (int i = 0; i < getGallinas().length; i++) {
            if (getGallinas()[i] == null) {
                break;
            }
            opcionesDeTodosLosProductos(getGallinas()[i]);
        }
        
        for(int i = 0; i < getVacas().length; i++) {
            if (getVacas()[i] == null) {
                break;
            }
            opcionesDeTodosLosProductos(getVacas()[i]);
        }
        
    }
    
    private void opcionesDeTodosLosProductos(Animal animal) {
        for (int j = 0; j < animal.getProductosSinDestazar().length; j++) {
            ProductoSinDestazar productoSinDestazar = animal.getProductosSinDestazar()[j][getNumPartidaActual()];

            PlantillaOpcion plantilla = crearPlantilla(animal.getNombre(), productoSinDestazar.getImagenIcono());
            plantilla.modificarCantidad(productoSinDestazar.getCantidadDisponible());
            efectoBoton(plantilla, plantilla.getBoton(), animal, productoSinDestazar);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla);
            actualizarColumna();
        }

        for (int j = 0; j < animal.getProductosDestazados().length; j++) {
            ProductoDestazado productoDestazado = animal.getProductosDestazados()[j][getNumPartidaActual()];

            PlantillaOpcion plantilla2 = crearPlantilla(animal.getNombre(), productoDestazado.getImagenIcono());
            plantilla2.modificarCantidad(productoDestazado.getCantidadDisponible());
            efectoBoton(plantilla2, plantilla2.getBoton(), animal, productoDestazado);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla2);
            actualizarColumna();
        }
    }
    
}
