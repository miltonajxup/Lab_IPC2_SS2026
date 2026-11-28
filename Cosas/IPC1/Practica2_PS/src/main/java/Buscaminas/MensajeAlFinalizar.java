
package Buscaminas;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JPanel;

public class MensajeAlFinalizar {
    
    public void mensajeFinPartida(JPanel panelDelJuego, String mensaje, Color color){
        JButton mensajeVictoria = new JButton(mensaje);
        int widht = panelDelJuego.getWidth() - panelDelJuego.getWidth()/7;
        mensajeVictoria.setSize(widht, panelDelJuego.getHeight()/6);
        mensajeVictoria.setFont(new Font("Arial", Font.PLAIN, 150));
        mensajeVictoria.setBackground(color);
        int x = panelDelJuego.getWidth()/2 - mensajeVictoria.getWidth()/2;
        int y = panelDelJuego.getHeight()/2 - mensajeVictoria.getHeight()/2;
        mensajeVictoria.setLocation(x,y);
        panelDelJuego.add(mensajeVictoria);
        panelDelJuego.revalidate();
        panelDelJuego.repaint();
    }
}
