
package ArreglosExtrasDeOpciones.ProductosAnimal;

public class ProductoDestazado extends ProductoDeAnimal {

    public ProductoDestazado(String nombre, String imagen, int porcentajeDeProduccion, int valorRecuperacionVida) {
        super(nombre, imagen, porcentajeDeProduccion, valorRecuperacionVida);
    }
    
    public ProductoDestazado(String nombre, String imagen, int porcentajeDeProduccion) {
        super(nombre, imagen, porcentajeDeProduccion);
    }
    
}
