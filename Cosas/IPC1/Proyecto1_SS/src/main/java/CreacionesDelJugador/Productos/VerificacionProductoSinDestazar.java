/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CreacionesDelJugador.Productos;

import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoSinDestazar;
import CreacionesDelJugador.Animal;
import Exceptions.CreacionDelUsuarioException;
import VentanasDeDatosPartida.MenuParaCrear;

/**
 *
 * @author millin-115
 */
public class VerificacionProductoSinDestazar extends VerificacionParaCrearProducto {
    
    private ProductoSinDestazar[][] productosSinDestazar;

    public VerificacionProductoSinDestazar(MenuParaCrear menuCrear, DiseñadorDeProducto diseñador) {
        super(menuCrear, diseñador);
    }

    @Override
    public void colocarProductosActuales(Animal animal) {
        getDiseñador().limpiarEspacioProductosActuales();
        productosSinDestazar = animal.getProductosSinDestazar();
        plantillas = new PlantillaProducto[productosSinDestazar.length+1];
        plantillas[0] = new PlantillaProducto();
        plantillas[0].escribirTitulo("Tu Producto");
        getDiseñador().getEspacioProductos().add(plantillas[0]);
        for (int i = 1; i < plantillas.length; i++) {
            plantillas[i] = new PlantillaProducto();
            plantillas[i].escribirTitulo(productosSinDestazar[i-1][0].getNombre());
            getDiseñador().getEspacioProductos().add(plantillas[i]);
        }
    }

    @Override
    protected void validarNombre() throws CreacionDelUsuarioException {
        String nombrePropuesto = getDiseñador().getEspacioNombre().getText().toLowerCase();
        getEspacioEnBlanco().revisarEspacioEnBlanco(nombrePropuesto);
        for (int i = 0; i < productosSinDestazar.length; i++) {
            if (nombrePropuesto.equals(productosSinDestazar[i][0].getNombre().toLowerCase())) {
                throw new CreacionDelUsuarioException("Este nombre ya esta en uso, cambialo");
            }
        }
        nombre = nombrePropuesto;
    }

    @Override
    protected void crearProducto() {
        int modifPorcentaje;
        for (int i = 0; i < productosSinDestazar.length; i++) {
            for (int j = 0; j < productosSinDestazar[0].length; j++) {
                modifPorcentaje = Integer.parseInt(plantillas[i+1].getEspacioPorcentaje().getText());
                productosSinDestazar[i][j].setPorcentajeDeProduccion(modifPorcentaje);
            }
        }
        
        int porcentajeDeProduccion = Integer.parseInt(plantillas[0].getEspacioPorcentaje().getText());
        
        ProductoSinDestazar[][] productosAuxiliares = new ProductoSinDestazar[productosSinDestazar.length+1][productosSinDestazar[0].length];
        for (int i = 0; i < productosSinDestazar.length; i++) {
            for (int j = 0; j < productosSinDestazar[0].length; j++) {
                productosAuxiliares[i][j] = productosSinDestazar[i][j];
            }
        }
        for (int i = 0; i < productosSinDestazar[0].length; i++) {
            productosAuxiliares[productosSinDestazar.length][i] = new ProductoSinDestazar(nombre, getIconoSeleccionado(), porcentajeDeProduccion);
        }
        
        getAnimal().setProductosSinDestazar(productosAuxiliares);
    }

}
