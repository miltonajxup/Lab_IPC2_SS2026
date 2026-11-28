
package Buscaminas.EfectoDeBotones;

import Buscaminas.MensajeAlFinalizar;
import Buscaminas.Buscaminas;
import java.awt.Color;
import javax.swing.JButton;

public class EfectoBomba extends EfectoDeBotones {

    @Override
    public void efectoDeCasilla(Buscaminas buscaminas, JButton[][] casillas, int i, int j) {
        
        if(!buscaminas.getRepEnviados()){
            buscaminas.getCronometro().setDetenerCronometro(2);
        }
        
        int[][] ubicacionesBomba = buscaminas.getValores().getBombas();
        int[][] tablero = buscaminas.getValores().getValoresTablero();
        
        //Muestra las casillas en donde se ubican las bombas
        for(int k=0; k<ubicacionesBomba.length; k++){
            for(int l=0; l<ubicacionesBomba[0].length; l+=2){
                int posiX = ubicacionesBomba[k][l];
                int posiY = ubicacionesBomba[k][l+1];
                if(casillas[posiY][posiX].getIcon() == null){
                    casillas[posiY][posiX].doClick();
                }
            }
        }
        
        //Bloquea las casillas al Perder
        for(int k=0; k<tablero.length; k++){
            for(int l=0; l<tablero[0].length; l++){
                casillas[k][l].setEnabled(false);
            }
        }
        
        MensajeAlFinalizar mensaje = new MensajeAlFinalizar();
        mensaje.mensajeFinPartida(buscaminas.getPanelBuscaminas(), "Perdiste", Color.RED);
        
    }
    
}
