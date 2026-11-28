
package Granja.EfectosParcelas;

import MyFarm.MyFarm;
import MyFarm.Sembrar.Tiempo.Tiempo;
import MyFarm.Sembrar.TiempoDeBrote;
import javax.swing.JButton;

public class Brotes extends EfectosParcelas {

    public Brotes(MyFarm myFarm, JButton boton) {
        super(myFarm, boton);
    }
    
    @Override
    public void efectoDeParcela(int posicionY, int posicionX){
        removerEfectoTemporal();
        if(myFarm.getBrotesDeManDisp() > 0 && getParcelas()[posicionY][posicionX].getImagenDelRecurso().getIcon() == null){
            myFarm.setBrotesManzano(-1);
            getParcelas()[posicionY][posicionX].setPrimeraEtapa(true);
            Tiempo tiempoDeBrote = new TiempoDeBrote(myFarm, getParcelas()[posicionY][posicionX].getImagenDelRecurso());
            tiempoDeBrote.setPosicionColumna(posicionX);
            tiempoDeBrote.setPosicionFila(posicionY);
            tiempoDeBrote.start();
        }
    }
    
}
