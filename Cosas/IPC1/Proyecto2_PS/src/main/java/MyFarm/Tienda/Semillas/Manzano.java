
package MyFarm.Tienda.Semillas;

import MyFarm.MyFarm;
import MyFarm.Tienda.EleccionCantidadCompra;
import MyFarm.Tienda.Tienda;
import java.awt.Image;
import javax.swing.ImageIcon;

public class Manzano extends javax.swing.JPanel {

    private MyFarm myFarm;
    private Tienda tienda;
    private ComprarSemillas semillas;
    private EleccionCantidadCompra eleccionCompra;
    
    public Manzano(MyFarm myFarm, Tienda tienda, ComprarSemillas semillas) {
        initComponents();
        this.myFarm = myFarm;
        this.tienda = tienda;
        this.semillas = semillas;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        manzano = new javax.swing.JLabel();
        botonCompManzano = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(200, 200));

        manzano.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        manzano.setText("Manzano");

        botonCompManzano.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCompManzanoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(manzano, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
            .addComponent(botonCompManzano, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(manzano, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(botonCompManzano, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void botonCompManzanoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCompManzanoActionPerformed
        semillas.setVisible(false);
        eleccionCompra = new EleccionCantidadCompra(myFarm, tienda, 30);
        myFarm.componentesDeCompra(eleccionCompra);
    }//GEN-LAST:event_botonCompManzanoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonCompManzano;
    private javax.swing.JLabel manzano;
    // End of variables declaration//GEN-END:variables
    
    public void añadirImagen(){
        ImageIcon semilla = new ImageIcon(getClass().getResource("/imagenes/tienda/broteSinCrecer.jpg"));
        botonCompManzano.setIcon(new ImageIcon(semilla.getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH)));
    }
    
}
