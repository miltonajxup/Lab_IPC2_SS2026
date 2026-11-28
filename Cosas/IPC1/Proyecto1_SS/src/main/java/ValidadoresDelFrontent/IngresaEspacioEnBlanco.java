
package ValidadoresDelFrontent;

import Exceptions.CreacionDelUsuarioException;

public class IngresaEspacioEnBlanco {
    
    public void revisarEspacioEnBlanco (String textoTextField) throws CreacionDelUsuarioException {
        if (textoTextField.isBlank()) {
            throw new CreacionDelUsuarioException("No puedes dejar un espacio en blanco");
        }
    }
    
}
