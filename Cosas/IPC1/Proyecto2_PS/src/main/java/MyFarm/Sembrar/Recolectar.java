
package MyFarm.Sembrar;

import Granja.Parcelas;
import Listas.ListasGenericas;
import MyFarm.MyFarm;
import MyFarm.Sembrar.Tiempo.Tiempo;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;

public class Recolectar<T extends ListasGenericas> {
    
    private MyFarm myFarm;
    private Parcelas[][] parcelas;
    private T listaEfectos;
    private Tiempo tiempo;
    private int fila;
    private int columna;

    public Recolectar(MyFarm myFarm, T listaEfectos, Tiempo tiempo) {
        this.myFarm = myFarm;
        this.listaEfectos = listaEfectos;
        this.tiempo = tiempo;
        parcelas = myFarm.getClaseTamaño().getParcelas();
    }
    public void setFila(int fila) {
        this.fila = fila;
    }
    public void setColumna(int columna) {
        this.columna = columna;
    }
    
    public void recolectarPrimeraParcelaEnCola(int fila, int columna){
        ActionListener efecto = new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarBotones(fila, columna);
            }
        };
        parcelas[fila][columna].setEfectoParcela(efecto);
    }
    
    private void actualizarBotones(int fila, int columna){
        if (parcelas[fila][columna].getPrimeraEtapa() && !parcelas[fila][columna].getSegundaEtapa()){
            if(listaEfectos.getInicio() != null){
                if (Integer.parseInt(listaEfectos.getInicio().getElemento1().toString()) == fila && Integer.parseInt(listaEfectos.getInicio().getElemento2().toString()) == columna){
                    parcelas[fila][columna].removerActionListener();
                    parcelas[fila][columna].getImagenDelRecurso().setIcon(null);
                    myFarm.getComer().getComerMaiz().modificarManzanas(1);
                    parcelas[fila][columna].setPrimeraEtapa(false);
                    listaEfectos.eliminarNodo(buscarNodo());
                    tiempo.interrupt();
                }
            }
        } else if (!parcelas[fila][columna].getPrimeraEtapa() && parcelas[fila][columna].getSegundaEtapa()){
            if(listaEfectos.getInicio() != null){
                if (Integer.parseInt(listaEfectos.getInicio().getElemento1().toString()) == fila && Integer.parseInt(listaEfectos.getInicio().getElemento2().toString()) == columna){
                    parcelas[fila][columna].removerActionListener();
                    ImageIcon imagenPlanta = new ImageIcon(getClass().getResource("/imagenes/granja/plantas/arbol.jpg"));
                    parcelas[fila][columna].getImagenDelRecurso().setIcon(new ImageIcon(imagenPlanta.getImage().getScaledInstance(parcelas[0][0].getImagenDelRecurso().getWidth(), parcelas[0][0].getImagenDelRecurso().getHeight(), Image.SCALE_SMOOTH)));
                    myFarm.getComer().getComerManzana().modificarManzanas(1);
                    listaEfectos.eliminarNodo(buscarNodo());
                    Tiempo tiempoDeBrote = new TiempoDeBrote(myFarm, parcelas[fila][columna].getImagenDelRecurso());
                    tiempoDeBrote.setPosicionColumna(columna);
                    tiempoDeBrote.setPosicionFila(fila);
                    tiempoDeBrote.start();
                }
            }   
        }
        //} else if (listaEfectos == myFarm.getListaBrotes()){
    }
    
    private int buscarNodo(){
        for(int i=0; i<listaEfectos.getTamaño(); i++){
            if(Integer.parseInt(listaEfectos.obtenerNodo(i).getElemento1().toString()) == fila && Integer.parseInt(listaEfectos.obtenerNodo(i).getElemento2().toString()) == columna){
                System.out.println("se encontro el indice");
                return i;
            }
        }
        return 0;
    }
    
}
