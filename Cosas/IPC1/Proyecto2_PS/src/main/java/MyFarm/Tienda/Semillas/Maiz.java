
package MyFarm.Tienda.Semillas;

import MyFarm.MyFarm;
import MyFarm.Tienda.EleccionCantidadCompra;
import MyFarm.Tienda.Tienda;
import java.awt.Image;
import javax.swing.ImageIcon;

public class Maiz extends javax.swing.JPanel {
    
    private MyFarm myFarm;
    private Tienda tienda;
    private ComprarSemillas semillas;
    private EleccionCantidadCompra eleccionCompra;
    
    public Maiz(MyFarm myFarm, Tienda tienda, ComprarSemillas semillas) {
        initComponents();
        this.myFarm = myFarm;
        this.tienda = tienda;
        this.semillas = semillas;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMaiz = new javax.swing.JPanel();
        maiz = new javax.swing.JLabel();
        botonCompSemMaiz = new javax.swing.JButton();

        maiz.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        maiz.setText("Maiz");

        botonCompSemMaiz.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCompSemMaizActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelMaizLayout = new javax.swing.GroupLayout(panelMaiz);
        panelMaiz.setLayout(panelMaizLayout);
        panelMaizLayout.setHorizontalGroup(
            panelMaizLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(botonCompSemMaiz, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(maiz, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
        );
        panelMaizLayout.setVerticalGroup(
            panelMaizLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMaizLayout.createSequentialGroup()
                .addComponent(maiz, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(botonCompSemMaiz, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelMaiz, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelMaiz, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void botonCompSemMaizActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCompSemMaizActionPerformed
        semillas.setVisible(false);
        eleccionCompra = new EleccionCantidadCompra(myFarm, tienda, 10);
        myFarm.componentesDeCompra(eleccionCompra);
    }//GEN-LAST:event_botonCompSemMaizActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonCompSemMaiz;
    private javax.swing.JLabel maiz;
    private javax.swing.JPanel panelMaiz;
    // End of variables declaration//GEN-END:variables
    
    public void añadirImagen(){
        ImageIcon semilla = new ImageIcon(getClass().getResource("/imagenes/tienda/semilla.jpg"));
        botonCompSemMaiz.setIcon(new ImageIcon(semilla.getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH)));
    }
}
