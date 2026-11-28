
package Granja;

import MyFarm.MyFarm;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class Parcelas {
    
    private MyFarm myFarm;
    private JButton parcela;
    private ActionListener efectoParcela;
    private JLabel imagenDelRecurso;
    private ImageIcon identificador;
    private int probabilidad;
    private boolean primeraEtapa;
    private boolean segundaEtapa;
    private boolean necesitaLimpiarse;
    
    
    public Parcelas(MyFarm myFarm){
        this.myFarm = myFarm;
        parcela = new JButton();
        imagenDelRecurso = new JLabel();
    }
    public JButton getParcela(){
        return parcela;
    }
    public ActionListener getEfectoParcela() {
        return efectoParcela;
    }
    public void setEfectoParcela(ActionListener efectoParcela) {
        this.efectoParcela = efectoParcela;
        parcela.addActionListener(efectoParcela);
    }
    public void removerActionListener(){
        parcela.removeActionListener(efectoParcela);
        efectoParcela = null;
    }
    public JLabel getImagenDelRecurso(){
        return imagenDelRecurso;
    }
    public boolean getPrimeraEtapa() {
        return primeraEtapa;
    }
    public void setPrimeraEtapa(boolean primeraEtapa) {
        this.primeraEtapa = primeraEtapa;
    }
    public boolean getSegundaEtapa() {
        return segundaEtapa;
    }
    public void setSegundaEtapa(boolean segundaEtapa) {
        this.segundaEtapa = segundaEtapa;
    }
    public boolean getNeedClean() {
        return necesitaLimpiarse;
    }
    public void setNeedClean(boolean caducado) {
        this.necesitaLimpiarse = caducado;
    }
    
    
    private void eleccionAleatoria(){
        Random random = new Random();
        probabilidad = random.nextInt(1, 101);
    }
    private void colocarImagen(){
        parcela.setIcon(new ImageIcon (identificador.getImage().getScaledInstance(parcela.getWidth(), parcela.getHeight(), Image.SCALE_SMOOTH)));
    }
    
    public void capacidadParcela(){
        eleccionAleatoria();
        if (probabilidad <= 40){
            identificador = new ImageIcon(getClass().getResource("/imagenes/granja/cesped.jpg"));
            colocarImagen();
            parcela.setName("cesped");
            
        } else if (probabilidad > 40 && probabilidad <= 75){
            identificador = new ImageIcon(getClass().getResource("/imagenes/granja/agua.jpg"));
            colocarImagen();
            parcela.setName("agua");
        } else if (probabilidad > 75 && probabilidad <= 100){
            identificador = new ImageIcon(getClass().getResource("/imagenes/granja/desierto.jpg"));
            colocarImagen();
            parcela.setName("desierto");
        }
    }
    
}
