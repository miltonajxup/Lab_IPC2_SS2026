
package Vida;

import java.awt.Color;
import javax.swing.JPanel;

public class FuncionamientoBarraDeVida extends Thread {
    
    private BarraDeVida barra;
    private JPanel[] puntosDeVida;
    private int vidaFaltante;
    
    public FuncionamientoBarraDeVida(BarraDeVida barra){
        this.barra = barra;
        puntosDeVida = new JPanel[100];
        vidaFaltante = 0;
    }
    public void recuperarVida(int recuperacion){
        vidaFaltante -= recuperacion;
        if(vidaFaltante < 0){
            vidaFaltante = -1;
        }
    }
    
    public void armarBarra(){
        barra.removeAll();
        for(int i=0; i<100-vidaFaltante; i++){
            puntosDeVida[i] = new JPanel();
            puntosDeVida[i].setBackground(Color.GREEN);
            puntosDeVida[i].setBounds(i*7, 0, 7, 50);
            barra.add(puntosDeVida[i]);
        }
        barra.revalidate();
        barra.repaint();
    }
    
    @Override
    public void run(){
        while(vidaFaltante < 100){
            try {
                Thread.sleep(2000);
                reducirVida();
            } catch (InterruptedException e) {
            }
        }
    }
    
    public void reducirVida(){
        vidaFaltante++;
        armarBarra();
    }
    
}
