
package MyFarm.Comer;

import MyFarm.MyFarm;
import Vida.BarraDeVida;
import java.awt.Image;
import javax.swing.ImageIcon;

public class ComerMaiz extends javax.swing.JPanel {
    
    private MyFarm myFarm;
    private BarraDeVida barra;
    private int cantidadDeMaiz;
    private boolean comer;
    private boolean vender;
    
    public ComerMaiz(MyFarm myFarm) {
        initComponents();
        this.myFarm = myFarm;
        barra = myFarm.getBarra();
        cantidadDeMaiz = 0;
    }
    public void setComer(boolean comer){
        this.comer = comer;
    }
    public void setVender(boolean vender){
        this.vender = vender;
    }
    public void modificarManzanas(int cambioDeMaiz){
        cantidadDeMaiz += cambioDeMaiz;
        if(cantidadDeMaiz < 0){
            cantidadDeMaiz = 0;
        }
        maiz.setText("Maiz : "+cantidadDeMaiz);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        botonComerMaiz = new javax.swing.JButton();
        maiz = new javax.swing.JLabel();

        setPreferredSize(new java.awt.Dimension(200, 200));

        botonComerMaiz.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComerMaizActionPerformed(evt);
            }
        });

        maiz.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        maiz.setText("Maiz : 0");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(botonComerMaiz, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(maiz, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(maiz, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(botonComerMaiz, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void botonComerMaizActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComerMaizActionPerformed
        if(comer){
            if(cantidadDeMaiz > 0){
                modificarManzanas(-1);
                barra.getFuncionamiento().recuperarVida(25);
            }
        }
        if(vender){
            
        }
    }//GEN-LAST:event_botonComerMaizActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonComerMaiz;
    private javax.swing.JLabel maiz;
    // End of variables declaration//GEN-END:variables
    
    public void añadirImagen(){
        ImageIcon semilla = new ImageIcon(getClass().getResource("/imagenes/granja/plantas/maiz.jpg"));
        botonComerMaiz.setIcon(new ImageIcon(semilla.getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH)));
    }
}
