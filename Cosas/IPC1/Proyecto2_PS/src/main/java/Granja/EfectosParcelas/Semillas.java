
package Granja.EfectosParcelas;

import MyFarm.MyFarm;
import MyFarm.Sembrar.Tiempo.Tiempo;
import MyFarm.Sembrar.TiempoDeSemilla;
import javax.swing.JButton;

public class Semillas extends EfectosParcelas {

    public Semillas(MyFarm myFarm, JButton boton) {
        super(myFarm, boton);
    }
    
    @Override
    public void efectoDeParcela(int posicionY, int posicionX){
        removerEfectoTemporal();
        if(myFarm.getSemDisponibles() > 0 && getParcelas()[posicionY][posicionX].getImagenDelRecurso().getIcon() == null){
            myFarm.setSemillasMaiz(-1);
            getParcelas()[posicionY][posicionX].setPrimeraEtapa(true);
            Tiempo tiempoMaiz = new TiempoDeSemilla(myFarm, getParcelas()[posicionY][posicionX].getImagenDelRecurso());
            tiempoMaiz.setPosicionColumna(posicionX);
            tiempoMaiz.setPosicionFila(posicionY);
            tiempoMaiz.setHiloAInterruptir(tiempoMaiz);
            tiempoMaiz.start();
        }
    }
    
}
