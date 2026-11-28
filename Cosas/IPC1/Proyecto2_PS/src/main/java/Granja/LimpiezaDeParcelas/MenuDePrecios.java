
package Granja.LimpiezaDeParcelas;

import MyFarm.MyFarm;
import java.awt.Image;
import javax.swing.ImageIcon;

public class MenuDePrecios extends javax.swing.JFrame {
    
    private MyFarm myFarm;
    
    public MenuDePrecios(MyFarm myFarm) {
        initComponents();
        this.myFarm = myFarm;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelDeFondo = new javax.swing.JPanel();
        imagenMaiz = new javax.swing.JLabel();
        precioPorMaiz = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        imagenManzana = new javax.swing.JLabel();
        precioPorManzanas = new javax.swing.JLabel();
        limpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        precioPorMaiz.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        precioPorMaiz.setText("Limpiar Parcela Con Maiz : 15");

        jLabel1.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        jLabel1.setText("Precios Para Limpiar Parcelas");

        precioPorManzanas.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        precioPorManzanas.setText("Limpiar Parcela Con Manzanas : 5");

        limpiar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        limpiar.setText("Limpiar");
        limpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                limpiarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelDeFondoLayout = new javax.swing.GroupLayout(panelDeFondo);
        panelDeFondo.setLayout(panelDeFondoLayout);
        panelDeFondoLayout.setHorizontalGroup(
            panelDeFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDeFondoLayout.createSequentialGroup()
                .addGroup(panelDeFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDeFondoLayout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addGroup(panelDeFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(imagenManzana, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(imagenMaiz, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(47, 47, 47)
                        .addGroup(panelDeFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(precioPorMaiz, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(precioPorManzanas, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelDeFondoLayout.createSequentialGroup()
                        .addGap(217, 217, 217)
                        .addComponent(limpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelDeFondoLayout.createSequentialGroup()
                        .addGap(175, 175, 175)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(79, Short.MAX_VALUE))
        );
        panelDeFondoLayout.setVerticalGroup(
            panelDeFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDeFondoLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelDeFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(precioPorMaiz, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(imagenMaiz, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelDeFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(imagenManzana, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(precioPorManzanas, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 198, Short.MAX_VALUE)
                .addComponent(limpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelDeFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelDeFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void limpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limpiarActionPerformed
        LimpiarParcelas limpiar = new LimpiarParcelas(myFarm);
        limpiar.limpiar();
        this.setVisible(false);
    }//GEN-LAST:event_limpiarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel imagenMaiz;
    private javax.swing.JLabel imagenManzana;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton limpiar;
    private javax.swing.JPanel panelDeFondo;
    private javax.swing.JLabel precioPorMaiz;
    private javax.swing.JLabel precioPorManzanas;
    // End of variables declaration//GEN-END:variables
    
    public void inicializarComponentes(){
        ImageIcon maiz = new ImageIcon(getClass().getResource("/imagenes/granja/plantas/maiz.jpg"));
        imagenMaiz.setIcon(new ImageIcon(maiz.getImage().getScaledInstance(imagenMaiz.getWidth(), imagenMaiz.getHeight(), Image.SCALE_SMOOTH)));
        ImageIcon manzana = new ImageIcon(getClass().getResource("/imagenes/granja/plantas/manzana.jpg"));
        imagenManzana.setIcon(new ImageIcon(manzana.getImage().getScaledInstance(imagenManzana.getWidth(), imagenManzana.getHeight(), Image.SCALE_SMOOTH)));
        this.setLocationRelativeTo(null);
    }
    
}
