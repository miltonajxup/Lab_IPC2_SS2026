
package RecursosDelFrontent;

import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;

public class ColocarImagenEnBoton {
    
    public void colocarImagenEnBoton(JButton boton, String direccion) {
        ImageIcon imageIcon1 = new ImageIcon(getClass().getResource(direccion));
        Image imgSemilla = imageIcon1.getImage().getScaledInstance(boton.getWidth(), boton.getHeight(), Image.SCALE_SMOOTH);
        boton.setIcon(new ImageIcon(imgSemilla));
    }
    
    public void colocarImagenEnBoton(JButton boton, String direccion, int width, int height) {
        ImageIcon imageIcon1 = new ImageIcon(getClass().getResource(direccion));
        Image imgSemilla = imageIcon1.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        boton.setIcon(new ImageIcon(imgSemilla));
    }
    
}
