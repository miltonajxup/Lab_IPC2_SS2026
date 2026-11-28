
package MyFarm.Comer;

import MyFarm.MyFarm;
import Vida.BarraDeVida;
import java.awt.Image;
import javax.swing.ImageIcon;

public class ComerManzana extends javax.swing.JPanel {

    private MyFarm myFarm;
    private BarraDeVida barra;
    private int cantidadManzanas;
    private boolean comer;
    private boolean vender;
    
    public ComerManzana(MyFarm myFarm) {
        initComponents();
        this.myFarm = myFarm;
        barra = myFarm.getBarra();
        cantidadManzanas = 0;
    }
    public void setComer(boolean comer){
        this.comer = comer;
    }
    public void setVender(boolean vender){
        this.vender = vender;
    }
    public void modificarManzanas(int cambioDeMaiz){
        cantidadManzanas += cambioDeMaiz;
        if(cantidadManzanas < 0){
            cantidadManzanas = 0;
        }
        manzanas.setText("Maiz : "+cantidadManzanas);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        manzanas = new javax.swing.JLabel();
        botonComerManzano = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(200, 200));

        manzanas.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        manzanas.setText("Manzano: 0");

        botonComerManzano.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComerManzanoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(manzanas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(botonComerManzano, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(manzanas, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(botonComerManzano, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void botonComerManzanoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComerManzanoActionPerformed
        if(comer){
            if(cantidadManzanas > 0){
                modificarManzanas(-1);
                barra.getFuncionamiento().recuperarVida(10);
            }
        }
    }//GEN-LAST:event_botonComerManzanoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonComerManzano;
    private javax.swing.JLabel manzanas;
    // End of variables declaration//GEN-END:variables
    
    public void añadirImagen(){
        ImageIcon semilla = new ImageIcon(getClass().getResource("/imagenes/granja/plantas/manzana.jpg"));
        botonComerManzano.setIcon(new ImageIcon(semilla.getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH)));
    }
    
}
