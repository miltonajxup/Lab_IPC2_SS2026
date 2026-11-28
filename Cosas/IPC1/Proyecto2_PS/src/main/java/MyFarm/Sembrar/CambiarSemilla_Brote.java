
package MyFarm.Sembrar;

import Granja.Parcelas;
import MyFarm.MyFarm;
import MyFarm.Sembrar.Tiempo.Tiempo;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CambiarSemilla_Brote {
    
    private MyFarm myFarm;
    private Parcelas[][] parcelas;
    private ActionListener[][] efectoTemporal;
    
    public CambiarSemilla_Brote(MyFarm myFarm){
        this.myFarm = myFarm;
        parcelas = myFarm.getClaseTamaño().getParcelas();
        efectoTemporal = new ActionListener[parcelas.length][parcelas[0].length];
    }
    public ActionListener[][] getCasillasEfecto(){
        return efectoTemporal;
    }
    private void removerEfectoTemporal(){
        for (int i = 0; i < parcelas.length; i++) {
            for(int j=0; j< parcelas[0].length; j++){
                if(parcelas[i][j] != null){
                    parcelas[i][j].getParcela().removeActionListener(efectoTemporal[i][j]);
                }
            }
        }
    }
    
    public void sembrarSemilla(){
        for(int i=0; i<parcelas.length; i++){
            for(int j=0; j<parcelas[0].length; j++){
                if(parcelas[i][j] != null && "cesped".equals(parcelas[i][j].getParcela().getName()) && !parcelas[i][j].getPrimeraEtapa() && !parcelas[i][j].getSegundaEtapa()){
                    final int posicionX = j;
                    final int posicionY = i;
                    ActionListener efectoParcela = new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            accionSembrarSemilla(posicionY, posicionX);
                        }
                    };
                    efectoTemporal[i][j] = efectoParcela;
                    parcelas[i][j].getParcela().addActionListener(efectoParcela);
                }
            }
        }
    }
    private void accionSembrarSemilla(int posicionY, int posicionX){
        removerEfectoTemporal();
        if(myFarm.getSemDisponibles() > 0 && parcelas[posicionY][posicionX].getImagenDelRecurso().getIcon() == null){
            myFarm.setSemillasMaiz(-1);
            parcelas[posicionY][posicionX].setPrimeraEtapa(true);
            Tiempo tiempoMaiz = new TiempoDeSemilla(myFarm, parcelas[posicionY][posicionX].getImagenDelRecurso());
            tiempoMaiz.setPosicionColumna(posicionX);
            tiempoMaiz.setPosicionFila(posicionY);
            tiempoMaiz.setHiloAInterruptir(tiempoMaiz);
            tiempoMaiz.start();
        }
    }
    
    public void sembrarManzano(){
        for(int i=0; i<parcelas.length; i++){
            for(int j=0; j<parcelas[0].length; j++){
                if(parcelas[i][j] != null && "cesped".equals(parcelas[i][j].getParcela().getName()) && !parcelas[i][j].getPrimeraEtapa() && !parcelas[i][j].getSegundaEtapa()){
                    final int posicionY = i;
                    final int posicionX = j;
                    ActionListener efectoParcela = new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            accionSembrarBrote(posicionY, posicionX);
                        }
                    };
                    efectoTemporal[i][j] = efectoParcela;
                    parcelas[i][j].getParcela().addActionListener(efectoParcela);
                }
            }
        }
    }
    private void accionSembrarBrote(int posicionY, int posicionX){
        removerEfectoTemporal();
        if(myFarm.getBrotesDeManDisp() > 0 && parcelas[posicionY][posicionX].getImagenDelRecurso().getIcon() == null){
            myFarm.setBrotesManzano(-1);
            parcelas[posicionY][posicionX].setPrimeraEtapa(true);
            Tiempo tiempoDeBrote = new TiempoDeBrote(myFarm, parcelas[posicionY][posicionX].getImagenDelRecurso());
            tiempoDeBrote.setPosicionColumna(posicionX);
            tiempoDeBrote.setPosicionFila(posicionY);
            tiempoDeBrote.start();
        }
    }
}
