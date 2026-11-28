
package Hunting.Backend;

import Hunting.Hunting;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class VerificacionDisparoFallado {
    
    private Hunting hunting;
    private MouseListener disparo;
    private boolean disparoFallado;
    
    public VerificacionDisparoFallado(Hunting hunting){
        this.hunting = hunting;
    }
    
    public void setFallo(){
        disparoFallado = false;
    }
    
    public void verificarDisparo(AjustesDePartida ajustes){
        disparo = new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if(disparoFallado == false){
                    disparoFallado = true;
                    hunting.getFondoHunting().remove(hunting.getBotonPato());
                    hunting.getFondoHunting().revalidate();
                    hunting.getFondoHunting().repaint();
                    ajustes.setContadorDeErrotes();
                    ajustes.setContadorDeErrotesTotales();
                    hunting.getFondoHunting().removeMouseListener(disparo);
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                //No se usa
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                //No se usa
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                //No se usa
            }
            @Override
            public void mouseExited(MouseEvent e) {
                //No se usa
            }
        };
        
        hunting.getFondoHunting().addMouseListener(disparo);
    }
    
}
