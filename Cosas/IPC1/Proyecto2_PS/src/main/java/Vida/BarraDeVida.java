
package Vida;

import javax.swing.JPanel;

public class BarraDeVida extends javax.swing.JPanel {
    
    private FuncionamientoBarraDeVida funcionamiento;
    
    public BarraDeVida() {
        initComponents();
        funcionamiento = new FuncionamientoBarraDeVida(this);
    }
    public FuncionamientoBarraDeVida getFuncionamiento(){
        return funcionamiento;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setPreferredSize(new java.awt.Dimension(700, 60));
        setLayout(null);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
    
    
    public void ubicarBarraDeVida(JPanel panelJuego){
        panelJuego.add(this);
        funcionamiento.armarBarra();
        funcionamiento.start();
    }
    
}
