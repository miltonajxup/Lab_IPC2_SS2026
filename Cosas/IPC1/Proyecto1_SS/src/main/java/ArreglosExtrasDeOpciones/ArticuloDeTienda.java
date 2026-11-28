
package ArreglosExtrasDeOpciones;

public class ArticuloDeTienda {
    
    private String nombre;
    private String direccionImagen;
    private int costo;
    private int unidadesExistentes;
    
    public ArticuloDeTienda (String nombre, String direccionImagen, int costo) {
        this.nombre = nombre;
        this.direccionImagen = direccionImagen;
        this.costo = costo;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getDireccionImagen() {
        return direccionImagen;
    }
    
    public int getCosto() {
        return costo;
    }
    
    public int getUnidadesExistentes() {
        return unidadesExistentes;
    }
    
    public void modificarUnidadesExistentes(int modificacion) {
        unidadesExistentes += modificacion;
    }
    
}
