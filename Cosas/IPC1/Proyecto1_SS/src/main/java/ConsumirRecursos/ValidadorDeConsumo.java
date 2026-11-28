
package ConsumirRecursos;

import Exceptions.CantidadException;

public class ValidadorDeConsumo {
    
    public void puedeConsumirse(int unidadAConsumir) throws CantidadException {
        if (unidadAConsumir <= 0) {
            throw new CantidadException("No tienes unidades de este elemento");
        }
    }
    
    public void puedeConsumirse(int unidadAConsumir, int cantidadADescontar, String elemento) throws CantidadException {
        if (unidadAConsumir <= 0 || unidadAConsumir < cantidadADescontar) {
            throw new CantidadException("Necesitas "+cantidadADescontar+" de  "+elemento+" para realizar la accion");
        }
    }
    
    public int consumir(int cantidad, int cantidadADescontar) throws CantidadException {
        if (cantidad <= 0 || cantidad < cantidadADescontar) {
            throw new CantidadException("No tienes unidades suficientes");
        }
        return cantidad - cantidadADescontar;
    }
    
}
