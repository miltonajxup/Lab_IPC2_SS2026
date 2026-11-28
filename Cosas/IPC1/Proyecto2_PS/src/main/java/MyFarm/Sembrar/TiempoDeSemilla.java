
package MyFarm.Sembrar;

import MyFarm.MyFarm;
import MyFarm.Sembrar.Tiempo.Tiempo;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class TiempoDeSemilla extends Tiempo {

    public TiempoDeSemilla(MyFarm myFarm, JLabel imagenDeLaPlanta) {
        super(myFarm, imagenDeLaPlanta);
    }
    
    @Override
    public void run(){
        crecimientoPlanta();
    }
    
    @Override
    public void crecimientoPlanta(){
        setIdentificador(new ImageIcon(getClass().getResource("/imagenes/granja/plantas/semillaSinCrecer.jpg")));
        getImagenDeLaPlanta().setIcon(new ImageIcon(getIdentificador().getImage().getScaledInstance(getImagenDeLaPlanta().getWidth(), getImagenDeLaPlanta().getHeight(), Image.SCALE_SMOOTH)));
        dormir(5);
        setIdentificador(new ImageIcon(getClass().getResource("/imagenes/granja/plantas/maizCrecido.jpg")));
        getImagenDeLaPlanta().setIcon(new ImageIcon(getIdentificador().getImage().getScaledInstance(getImagenDeLaPlanta().getWidth(), getImagenDeLaPlanta().getHeight(), Image.SCALE_SMOOTH)));
        myFarm.getListaDePlantas().agregarAlFinal(getPosicionFila(), getPosicionColumna());
        Recolectar recolectar = new Recolectar(myFarm, myFarm.getListaDePlantas(), getHiloAInterruptir());
        recolectar.setColumna(getPosicionColumna());
        recolectar.setFila(getPosicionFila());
        recolectar.recolectarPrimeraParcelaEnCola(getPosicionFila(), getPosicionColumna());
        setIdentificador(new ImageIcon(getClass().getResource("/imagenes/granja/plantas/maizPodrido.jpg")));
        tiempoDeVida(3, myFarm.getListaDePlantas());
    }
    
}

