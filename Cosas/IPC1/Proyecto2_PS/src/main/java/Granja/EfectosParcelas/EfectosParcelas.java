
package Granja.EfectosParcelas;

import Granja.Parcelas;
import MyFarm.MyFarm;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

public class EfectosParcelas {
    
    protected MyFarm myFarm;
    private Parcelas[][] parcelas;
    private ActionListener[][] efectoTemporal;
    private JButton boton;
    
    public EfectosParcelas(MyFarm myFarm, JButton boton){
        this.myFarm = myFarm;
        parcelas = myFarm.getClaseTamaño().getParcelas();
        this.boton = boton;
        efectoTemporal = new ActionListener[parcelas.length][parcelas[0].length];
    }
    public Parcelas[][] getParcelas(){
        return parcelas;
    }
    public ActionListener[][] getCasillasEfecto(){
        return efectoTemporal;
    }
    public void removerEfectoTemporal(){
        for (int i = 0; i < parcelas.length; i++) {
            for(int j=0; j< parcelas[0].length; j++){
                if(parcelas[i][j] != null){
                    parcelas[i][j].getParcela().removeActionListener(efectoTemporal[i][j]);
                }
            }
        }
    }
    public void usarParcela(){
        for(int i=0; i<parcelas.length; i++){
            for(int j=0; j<parcelas[0].length; j++){
                if(parcelas[i][j] != null && "cesped".equals(parcelas[i][j].getParcela().getName()) && !parcelas[i][j].getPrimeraEtapa() && !parcelas[i][j].getSegundaEtapa()){
                    final int posicionX = j;
                    final int posicionY = i;
                    ActionListener efectoParcela = new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            efectoDeParcela(posicionY, posicionX);
                            boton.setEnabled(true);
                        }
                    };
                    efectoTemporal[i][j] = efectoParcela;
                    parcelas[i][j].getParcela().addActionListener(efectoParcela);
                }
            }
        }
    }
    public void efectoDeParcela(int i, int j){
        
    }
    
}
