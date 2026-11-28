
package Buscaminas.Imagenes;

import javax.swing.ImageIcon;

public class ImagenEnBoton {
    
    protected ImageIcon identificador;
    
    public ImagenEnBoton(){
        identificador = new ImageIcon(getClass().getResource("/imagenes/casillaEnBlanco.jpg"));
    }
    
    public ImageIcon getImagen(){
        return identificador;
    }
    
}
