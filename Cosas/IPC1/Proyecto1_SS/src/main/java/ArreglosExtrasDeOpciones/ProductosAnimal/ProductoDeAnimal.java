
package ArreglosExtrasDeOpciones.ProductosAnimal;

/**
 *
 * @author millin-115
 */
public class ProductoDeAnimal {
    
    private String nombre;
    private String imagenIcono;
    private int porcentajeDeProduccion;
    private int valorRecuperacionVida;
    private int cantidad;
    
    public ProductoDeAnimal(String nombre, String imagenIcono, int porcentajeDeProduccion, int valorRecuperacionVida) {
        this.nombre = nombre;
        this.imagenIcono = imagenIcono;
        this.porcentajeDeProduccion = porcentajeDeProduccion;
        this.valorRecuperacionVida = valorRecuperacionVida;
    }
    
    public ProductoDeAnimal(String nombre, String imagenIcono, int porcentajeDeProduccion) {
        this.nombre = nombre;
        this.imagenIcono = imagenIcono;
        this.porcentajeDeProduccion = porcentajeDeProduccion;
    }
    
    public String getNombre() {
        return nombre;  
    }
    
    public String getImagenIcono() {
        return imagenIcono;
    }
    
    public int getPorcentajeDeProduccion() {
        return porcentajeDeProduccion;
    }
    
    public void setPorcentajeDeProduccion(int porcentajeDeProduccion) {
        this.porcentajeDeProduccion = porcentajeDeProduccion;
    }
    
    public int getValorRecuperacionVida() {
        return valorRecuperacionVida;
    }
    
    public int getCantidadDisponible() {
        return cantidad;
    }
    
    public void modificarCantidad(int modificacion) {
        cantidad += modificacion;
    }
    
}
