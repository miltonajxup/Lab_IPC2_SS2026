
package Hunting;

import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class MarcadorDePuntos {
    
    //Muestra la puntuacion
    public void mostrarPuntuacion(Hunting hunting){
        Font font = new Font("Arial", Font.PLAIN, 200);
        JLabel puntuacion = hunting.getPuntuacion();
        puntuacion.setFont(font);
        puntuacion.setHorizontalAlignment(SwingConstants.CENTER);
        int auxiliar = hunting.getFondoHunting().getHeight()/4;
        puntuacion.setBounds(0, auxiliar, hunting.getFondoHunting().getWidth(), auxiliar);
        
        hunting.getMarcador().setFont(font);
        hunting.getMarcador().setBounds(0, auxiliar*2, hunting.getFondoHunting().getWidth(), auxiliar);
        hunting.getMarcador().setHorizontalAlignment(SwingConstants.CENTER);
    }
    
}
