
package Buscaminas.EfectoDeBotones;

import Buscaminas.Buscaminas;
import javax.swing.JButton;

public class EfectoCasillaEnBlanco extends EfectoDeBotones {

    @Override
    public void efectoDeCasilla(Buscaminas buscaminas, JButton[][] casillas, int i, int j) {
        //Crea una reaccion en cadena de las casillas al rededor de la casilla 0
        for(int k=-1; k<2; k++){
            for(int l=-1; l<2; l++){
                try {
                    if(casillas[i+k][j+l].getIcon() == null){
                        casillas[i+k][j+l].doClick();
                    }
                } catch (ArrayIndexOutOfBoundsException ea) {
                }
            }
        }
    }
    
}
