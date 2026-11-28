
package ArreglosExtrasDeOpciones.ProductosAnimal;

public class ProductoSinDestazar extends ProductoDeAnimal {

    public ProductoSinDestazar(String nombre, String imagen, int porcentajeDeProduccion, int valorRecuperacionVida) {
        super(nombre, imagen, porcentajeDeProduccion, valorRecuperacionVida);
    }
    
    public ProductoSinDestazar(String nombre, String imagen, int porcentajeDeProduccion) {
        super(nombre, imagen, porcentajeDeProduccion);
    }
    
}
