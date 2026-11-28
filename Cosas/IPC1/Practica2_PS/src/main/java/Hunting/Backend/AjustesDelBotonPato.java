
package Hunting.Backend;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class AjustesDelBotonPato {
    
    private JButton botonPato;
    private AjustesDePartida ajustes;
    private int puntuacion;
    
    public AjustesDelBotonPato(JButton botonPato, AjustesDePartida ajustes){
        this.botonPato = botonPato;
        this.ajustes = ajustes;
    }
    public int getPuntuacion(){
        return puntuacion;
    }
    
    //Genera una posicion aleatoria para el boton
    public void posicionarBotonPato(JLabel fondo){
        ImageIcon imagenPato = new ImageIcon(getClass().getResource("/imagenes/pato.jpg"));
        
        botonPato.setSize(240, 168);
        botonPato.setIcon(new ImageIcon(imagenPato.getImage().getScaledInstance(botonPato.getWidth(), botonPato.getHeight(), Image.SCALE_SMOOTH)));
        
        int rangoEnX = fondo.getWidth() - botonPato.getWidth();
        int rangoEnY = fondo.getHeight() - 180 - botonPato.getHeight();
        int auxiliarX = botonPato.getWidth()/2;
        int auxiliarY = botonPato.getHeight()/2;
        
        Random random = new Random();
        int posicionX = random.nextInt(rangoEnX)+auxiliarX;
        int posicionY = random.nextInt(rangoEnY)+auxiliarY;
        
        botonPato.setLocation(posicionX, posicionY);
        fondo.add(botonPato);
        
        fondo.revalidate();
        fondo.repaint();
        
    }
    
    //Listener del boton, borra el boton y suma a la puntacion
    public void efectoDelBoton(JLabel fondoHunting, JLabel marcador){
        botonPato.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fondoHunting.remove(botonPato);
                fondoHunting.revalidate();
                fondoHunting.repaint();
                puntuacion ++;
                String verPuntuacion = String.valueOf(puntuacion);
                marcador.setText(verPuntuacion);
                ajustes.setCasillaAcertada(true);
            }
        });
    }
    
}
