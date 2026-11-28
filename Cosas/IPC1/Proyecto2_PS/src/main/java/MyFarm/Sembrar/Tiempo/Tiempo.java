
package MyFarm.Sembrar.Tiempo;

import Granja.Parcelas;
import Listas.ListasGenericas;
import MyFarm.MyFarm;
import java.awt.Image;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class Tiempo extends Thread {
    
    protected MyFarm myFarm;
    private JLabel imagenDeLaPlanta;
    private ImageIcon identificador;
    private Parcelas[][] parcelas;
    private Tiempo hiloAInterruptir;
    private int posicionFila;
    private int posicionColumna;
    
    public Tiempo (MyFarm myFarm, JLabel imagenDeLaPlanta){
        this.myFarm = myFarm;
        this.imagenDeLaPlanta = imagenDeLaPlanta;
        parcelas = myFarm.getClaseTamaño().getParcelas();
    }
    public JLabel getImagenDeLaPlanta() {
        return imagenDeLaPlanta;
    }
    public void setImagenDeLaPlanta(JLabel imagenDeLaPlanta) {
        this.imagenDeLaPlanta = imagenDeLaPlanta;
    }
    public ImageIcon getIdentificador() {
        return identificador;
    }
    public void setIdentificador(ImageIcon identificador) {
        this.identificador = identificador;
    }
    public Parcelas[][] getParcelas() {
        return parcelas;
    }
    public void setParcelas(Parcelas[][] parcelas) {
        this.parcelas = parcelas;
    }
    public Tiempo getHiloAInterruptir() {
        return hiloAInterruptir;
    }
    public void setHiloAInterruptir(Tiempo hiloAInterruptir) {
        this.hiloAInterruptir = hiloAInterruptir;
    }
    public int getPosicionFila() {
        return posicionFila;
    }
    public void setPosicionFila(int posicionFila) {
        this.posicionFila = posicionFila;
    }
    public int getPosicionColumna() {
        return posicionColumna;
    }
    public void setPosicionColumna(int posicionColumna) {
        this.posicionColumna = posicionColumna;
    }
    
    public void crecimientoPlanta(){
        
    }
    public void crecimientoSegundaEtapa(){
        
    }
    
    public void tiempoDeVida(int dormirSegundos, ListasGenericas<Integer> listaDeEfectos){
        dormir(dormirSegundos);
        if(parcelas[posicionFila][posicionColumna].getPrimeraEtapa()){
            imagenDeLaPlanta.setIcon(new ImageIcon(identificador.getImage().getScaledInstance(imagenDeLaPlanta.getWidth(), imagenDeLaPlanta.getHeight(), Image.SCALE_SMOOTH)));
        } else if (parcelas[posicionFila][posicionColumna].getSegundaEtapa()){
            imagenDeLaPlanta.setIcon(new ImageIcon(identificador.getImage().getScaledInstance(imagenDeLaPlanta.getWidth(), imagenDeLaPlanta.getHeight(), Image.SCALE_SMOOTH)));
        }
        parcelas[posicionFila][posicionColumna].removerActionListener();
        listaDeEfectos.eliminarNodo(buscarNodo());
        parcelas[posicionFila][posicionColumna].setNeedClean(true);
    }
    public int tiempoAleatorio(int limInferior, int limSuperior){
        Random random = new Random();
        return random.nextInt(limInferior, limSuperior);
    }
    public void dormir(int dormirSegundos){
        try {
            Thread.sleep(1000*dormirSegundos);
        } catch (InterruptedException e) {
            return;
        }
    }
    private int buscarNodo(){
        for(int i=0; i<myFarm.getListaDePlantas().getTamaño(); i++){
            if(Integer.parseInt(myFarm.getListaDePlantas().obtenerNodo(i).getElemento1().toString()) == posicionFila && Integer.parseInt(myFarm.getListaDePlantas().obtenerNodo(i).getElemento2().toString()) == posicionColumna){
                return i;
            }
        }
        return 0;
    }
    
}
