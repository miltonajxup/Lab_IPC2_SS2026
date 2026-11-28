/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CreacionesDelJugador.Productos;

import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoDestazado;
import CreacionesDelJugador.Animal;
import Exceptions.CreacionDelUsuarioException;
import VentanasDeDatosPartida.MenuParaCrear;

/**
 *
 * @author millin-115
 */
public class VerificacionProductoDestazado extends VerificacionParaCrearProducto {
    
    private ProductoDestazado[][] productosDestazados;

    public VerificacionProductoDestazado(MenuParaCrear menuCrear, DiseñadorDeProducto diseñador) {
        super(menuCrear, diseñador);
    }

    @Override
    public void colocarProductosActuales(Animal animal) {
        getDiseñador().limpiarEspacioProductosActuales();
        productosDestazados = animal.getProductosDestazados();
        plantillas = new PlantillaProducto[productosDestazados.length+1];
        plantillas[0] = new PlantillaProducto();
        plantillas[0].escribirTitulo("Tu Producto");
        getDiseñador().getEspacioProductos().add(plantillas[0]);
        for (int i = 1; i < plantillas.length; i++) {
            plantillas[i] = new PlantillaProducto();
            plantillas[i].escribirTitulo(productosDestazados[i-1][0].getNombre());
            getDiseñador().getEspacioProductos().add(plantillas[i]);
        }
    }

    @Override
    protected void validarNombre() throws CreacionDelUsuarioException {
        String nombrePropuesto = getDiseñador().getEspacioNombre().getText().toLowerCase();
        getEspacioEnBlanco().revisarEspacioEnBlanco(nombrePropuesto);
        for (int i = 0; i < productosDestazados.length; i++) {
            if (nombrePropuesto.equals(productosDestazados[i][0].getNombre().toLowerCase())) {
                throw new CreacionDelUsuarioException("Este nombre ya esta en uso, cambialo");
            }
        }
        nombre = nombrePropuesto;
    }

    @Override
    protected void crearProducto() {
        int modifPorcentaje;
        for (int i = 0; i < productosDestazados.length; i++) {
            for (int j = 0; j < productosDestazados[0].length; j++) {
                modifPorcentaje = Integer.parseInt(plantillas[i+1].getEspacioPorcentaje().getText());
                productosDestazados[i][j].setPorcentajeDeProduccion(modifPorcentaje);
            }
        }
        
        int porcentajeDeProduccion = Integer.parseInt(plantillas[0].getEspacioPorcentaje().getText());
        
        ProductoDestazado[][] productosAuxiliares = new ProductoDestazado[productosDestazados.length+1][productosDestazados[0].length];
        for (int i = 0; i < productosDestazados.length; i++) {
            for (int j = 0; j < productosDestazados[0].length; j++) {
                productosAuxiliares[i][j] = productosDestazados[i][j];
            }
        }
        for (int i = 0; i < productosDestazados[0].length; i++) {
            productosAuxiliares[productosDestazados.length][i] = new ProductoDestazado(nombre, getIconoSeleccionado(), porcentajeDeProduccion);
        }
        
        getAnimal().setProductosDestazados(productosAuxiliares);
    }

}
