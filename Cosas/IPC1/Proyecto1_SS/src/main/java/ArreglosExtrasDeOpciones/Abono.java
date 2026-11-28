
package ArreglosExtrasDeOpciones;

public class Abono extends ArticuloDeTienda {
    
    private final int mejoraDeTierra;
    private final int unidadesPorCosecha;
    
    public Abono (String nombre, String direccionImagen, int costo, int mejoraDeTierra, int multiplicadorDeCosecha) {
        super(nombre, direccionImagen, costo);
        this.mejoraDeTierra = mejoraDeTierra;
        this.unidadesPorCosecha = multiplicadorDeCosecha;
    }
    
    public int getMejoraDeTierra() {
        return mejoraDeTierra;
    }
    
    public int getUnidadesPorCosecha() {
        return unidadesPorCosecha;
    }
    
}

