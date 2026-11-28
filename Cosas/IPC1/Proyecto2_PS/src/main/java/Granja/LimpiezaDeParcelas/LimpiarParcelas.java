
package Granja.LimpiezaDeParcelas;

import Excepciones.ExcepcionCompra;
import Granja.Parcelas;
import MyFarm.MyFarm;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class LimpiarParcelas {
    
    private MyFarm myFarm;
    private Parcelas[][] parcelas;
    private ActionListener[][] efectosTemporales;

    public LimpiarParcelas(MyFarm myFarm) {
        this.myFarm = myFarm;
        parcelas = myFarm.getClaseTamaño().getParcelas();
        efectosTemporales = new ActionListener[parcelas.length][parcelas[0].length];
    }
    
    private boolean needesClean(){
        for(int i=0; i<parcelas.length; i++){
            for(int j=0; j<parcelas[0].length; j++){
                if(parcelas[i][j] != null && parcelas[i][j].getNeedClean()){
                    return true;
                }
            }
        }
        return false;
    }
    private void removerEfectosTemporales(){
        for(int i=0; i<efectosTemporales.length; i++){
            for(int j=0; j<efectosTemporales[0].length; j++){
                if(efectosTemporales[i][j] != null){
                    parcelas[i][j].getParcela().removeActionListener(efectosTemporales[i][j]);
                }
            }
        }
    }
    
    public void limpiar(){
        if(needesClean()){
            for(int i=0; i<parcelas.length; i++){
                for(int j=0; j<parcelas[0].length; j++){
                    if(parcelas[i][j] != null && parcelas[i][j].getNeedClean()){
                        final int fila = i;
                        final int columna = j;
                        ActionListener limpiar = new ActionListener(){
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                removerEfectosTemporales();
                                efectoLimpiar(fila, columna);
                            }
                        };
                        efectosTemporales[i][j] = limpiar;
                        parcelas[i][j].getParcela().addActionListener(limpiar);
                    }
                }
            }
        }
        else{
            JOptionPane.showMessageDialog(null, "No tienes parcelas para limpiar");
        }
    }
    private void efectoLimpiar(int i, int j){
        int costo = 0;
        boolean ocurrioExcepcion = false;
        if (parcelas[i][j].getPrimeraEtapa() && !parcelas[i][j].getSegundaEtapa()) {
            costo = 15;
        } else if (!parcelas[i][j].getPrimeraEtapa() && parcelas[i][j].getSegundaEtapa()){
            costo = 5;
        }
        int nuevoOro = myFarm.getOroDisponible() - costo;
        if(nuevoOro < 0){
            try {
                throw new ExcepcionCompra("No puedes comprar porque no tienes oro");
            } catch (ExcepcionCompra ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
                ocurrioExcepcion = true;
            }
        }
        if(!ocurrioExcepcion){
            myFarm.modificarOro(nuevoOro);
            parcelas[i][j].getImagenDelRecurso().setIcon(null);
            parcelas[i][j].setNeedClean(false);
            parcelas[i][j].setPrimeraEtapa(false);
        }
    }
    
    
    
}
