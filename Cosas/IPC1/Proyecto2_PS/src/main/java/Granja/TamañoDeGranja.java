
package Granja;

import MyFarm.MyFarm;

public class TamañoDeGranja {
    
    private MyFarm myFarm;
    private Parcelas[][] parcelas;
    private int parcelasDeGranjaColum;
    private int parcelasDeGranjaFilas;
    private int parcelasCompradas;
    private int parcelasDesbloqueadas;
    
    public TamañoDeGranja(MyFarm myFarm) {
        this.myFarm = myFarm;
        parcelas = new Parcelas[15][15];
        parcelasDeGranjaColum = 5;
        parcelasDeGranjaFilas = 5;
        parcelasCompradas = 0;
    }
    public Parcelas[][] getParcelas(){
        return parcelas;
    }
    public int getLimite(){
        return 15*15 - parcelasCompradas-25;
    }
    
    public void aumentarParcelas(int cantidad){
        while(cantidad > 0){
            parcelasCompradas++;
            int totalParcelas = parcelasDeGranjaFilas * parcelasDeGranjaColum;

            if (parcelasCompradas+25 > totalParcelas) {
                if (parcelasDeGranjaFilas == parcelasDeGranjaColum) {
                    parcelasDeGranjaColum++;
                    parcelasDesbloqueadas = 0;
                } 
                else if (parcelasDeGranjaColum > parcelasDeGranjaFilas) {
                    parcelasDeGranjaFilas++;
                    parcelasDesbloqueadas = 0;
                }
            }
            tamaño();
            cantidad--;
        }
    }
    
    public void tamaño(){
        int tamañoParcela = 90;
        myFarm.getGranja().removeAll();
        myFarm.getGranja().setSize(parcelasDeGranjaColum*tamañoParcela, parcelasDeGranjaFilas*tamañoParcela);
        
        for(int i=0; i<parcelasDeGranjaFilas; i++){
            for(int j=0; j<parcelasDeGranjaColum; j++){
                if(parcelas[i][j] == null){
                    parcelas[i][j] = new Parcelas(myFarm);
                    parcelas[i][j].getParcela().setLayout(null);
                    parcelas[i][j].getParcela().setSize(tamañoParcela, tamañoParcela);
                    parcelas[i][j].getParcela().setBounds(j*tamañoParcela, i*tamañoParcela, tamañoParcela, tamañoParcela);
                    parcelas[i][j].getImagenDelRecurso().setBounds(10, 10, 70, 70);
                    parcelas[i][j].getParcela().add(parcelas[i][j].getImagenDelRecurso());
                    parcelas[i][j].capacidadParcela();
                }
                parcelas[i][j].getParcela().repaint();
                myFarm.getGranja().add(parcelas[i][j].getParcela());
                parcelas[i][j].getParcela().setEnabled(true);
            }
        }
        
        parcelasDesbloqueadas++;
        if(parcelasDeGranjaColum > 5 && parcelasDeGranjaColum > parcelasDeGranjaFilas){
            for(int i=parcelasDeGranjaFilas-1; i>parcelasDesbloqueadas-1; i--){
                parcelas[i][parcelasDeGranjaColum-1].getParcela().setEnabled(false);
            }
        } 
        else if (parcelasDeGranjaFilas > 5){
            for(int i=parcelasDesbloqueadas; i<parcelasDeGranjaColum; i++){
                parcelas[parcelasDeGranjaFilas-1][i].getParcela().setEnabled(false);
            }
        }
        myFarm.getGranja().revalidate();
        myFarm.getGranja().repaint();
        
    }
}
