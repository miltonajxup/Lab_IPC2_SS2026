
package Buscaminas.Backend;

import Buscaminas.Buscaminas;
import javax.swing.JButton;

public class VerificacionesDeMinas {
    
    private int minasTapadas;

    public VerificacionesDeMinas() {
        this.minasTapadas = 0;
    }
    
    public int getMinasTapadas(){
        return minasTapadas;
    }
    
    private void setSumarMarcadorMinas(Buscaminas buscaminas){
        minasTapadas++;
        buscaminas.getMarcadorMinas().setText(String.valueOf(minasTapadas));
    }
    
    private void setRestarMarcadorMinas(Buscaminas buscaminas){
        minasTapadas--;
        buscaminas.getMarcadorMinas().setText(String.valueOf(minasTapadas));
    }
    
    public void revisionYSumarORestarMinasTapadas(int eleccion, Buscaminas buscaminas, JButton[][] casillas, int i, int j){
        for(int k=0; k<buscaminas.getValores().getBombas().length; k++){
            for(int l=0; l<buscaminas.getValores().getBombas()[0].length; l+=2){
                if(buscaminas.getValores().getBombas()[k][l+1] == i && buscaminas.getValores().getBombas()[k][l] == j){
                    if(eleccion == 1){
                        setSumarMarcadorMinas(buscaminas);
                    }else{
                        setRestarMarcadorMinas(buscaminas);
                    }
                }
            }
        }
    }
    
    
}
