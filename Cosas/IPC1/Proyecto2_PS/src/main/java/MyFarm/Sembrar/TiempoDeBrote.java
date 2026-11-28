
package MyFarm.Sembrar;

import MyFarm.MyFarm;
import MyFarm.Sembrar.Tiempo.Tiempo;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class TiempoDeBrote extends Tiempo {
    
    public TiempoDeBrote(MyFarm myFarm, JLabel imagenDeLaPlanta) {
        super(myFarm, imagenDeLaPlanta);
    }
    @Override
    public void run(){
        if(!getParcelas()[getPosicionFila()][getPosicionColumna()].getSegundaEtapa()){
            crecimientoPlanta();
        } else {
            crecimientoSegundaEtapa();
        }
    }
    @Override
    public void crecimientoPlanta(){
        setIdentificador(new ImageIcon(getClass().getResource("/imagenes/granja/plantas/brote.jpg")));
        getImagenDeLaPlanta().setIcon(new ImageIcon(getIdentificador().getImage().getScaledInstance(getImagenDeLaPlanta().getWidth(), getImagenDeLaPlanta().getHeight(), Image.SCALE_SMOOTH)));
        dormir(2);
        getParcelas()[getPosicionFila()][getPosicionColumna()].setPrimeraEtapa(false);
        getParcelas()[getPosicionFila()][getPosicionColumna()].setSegundaEtapa(true);
        setIdentificador(new ImageIcon(getClass().getResource("/imagenes/granja/plantas/arbol.jpg")));
        getImagenDeLaPlanta().setIcon(new ImageIcon(getIdentificador().getImage().getScaledInstance(getImagenDeLaPlanta().getWidth(), getImagenDeLaPlanta().getHeight(), Image.SCALE_SMOOTH)));
        crecimientoSegundaEtapa();
    }
    @Override
    public void crecimientoSegundaEtapa(){
        dormir(3);
        setIdentificador(new ImageIcon(getClass().getResource("/imagenes/granja/plantas/arbolConFruto.jpg")));
        getImagenDeLaPlanta().setIcon(new ImageIcon(getIdentificador().getImage().getScaledInstance(getImagenDeLaPlanta().getWidth(), getImagenDeLaPlanta().getHeight(), Image.SCALE_SMOOTH)));
        myFarm.getListaDePlantas().agregarAlFinal(getPosicionFila(), getPosicionColumna());
        Recolectar recolectar = new Recolectar(myFarm, myFarm.getListaDePlantas(), getHiloAInterruptir());
        recolectar.setFila(getPosicionFila());
        recolectar.setColumna(getPosicionColumna());
        recolectar.recolectarPrimeraParcelaEnCola(getPosicionFila(), getPosicionColumna());
        setIdentificador(new ImageIcon(getClass().getResource("/imagenes/granja/plantas/manzanaPodrida.jpg")));
        tiempoDeVida(3, myFarm.getListaDePlantas());
    }
    
    
}
