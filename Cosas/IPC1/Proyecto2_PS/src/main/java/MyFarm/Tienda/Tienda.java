package MyFarm.Tienda;

import MyFarm.MyFarm;
import MyFarm.Tienda.Semillas.ComprarSemillas;
import javax.swing.JLabel;

public class Tienda extends javax.swing.JFrame {
    
    private MyFarm myFarm;
    
    public Tienda(MyFarm myFarm) {
        initComponents();
        this.myFarm = myFarm;
        compSemillas = new ComprarSemillas(myFarm, this);
    }
    public Tienda getTienda(){
        return this;
    }
    public JLabel getMonedas(){
        return monedas;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelTienda = new javax.swing.JPanel();
        monedas = new javax.swing.JLabel();
        oro1 = new javax.swing.JLabel();
        comprarSemillas = new javax.swing.JLabel();
        botonComparParcelas = new javax.swing.JButton();
        comprarParcelas = new javax.swing.JLabel();
        comprarBarcos = new javax.swing.JLabel();
        comprarParcelas3 = new javax.swing.JLabel();
        botonComparSemillas = new javax.swing.JButton();
        botonComparBarcos = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        panelTienda.setBackground(new java.awt.Color(102, 51, 0));

        monedas.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        monedas.setText("100");

        oro1.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        oro1.setText("Oro:");

        comprarSemillas.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        comprarSemillas.setText("Comprar Semillas");

        botonComparParcelas.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        botonComparParcelas.setText("Comprar");
        botonComparParcelas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComparParcelasActionPerformed(evt);
            }
        });

        comprarParcelas.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        comprarParcelas.setText("Comprar Parcelas");

        comprarBarcos.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        comprarBarcos.setText("Comprar Barcos");

        comprarParcelas3.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        comprarParcelas3.setText("Comprar parcelas");

        botonComparSemillas.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        botonComparSemillas.setText("Comprar");
        botonComparSemillas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComparSemillasActionPerformed(evt);
            }
        });

        botonComparBarcos.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        botonComparBarcos.setText("Comprar");
        botonComparBarcos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComparBarcosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelTiendaLayout = new javax.swing.GroupLayout(panelTienda);
        panelTienda.setLayout(panelTiendaLayout);
        panelTiendaLayout.setHorizontalGroup(
            panelTiendaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTiendaLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(monedas, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(panelTiendaLayout.createSequentialGroup()
                .addGap(68, 68, 68)
                .addGroup(panelTiendaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelTiendaLayout.createSequentialGroup()
                        .addComponent(comprarSemillas, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(comprarBarcos, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(55, 55, 55)
                        .addComponent(comprarParcelas3, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelTiendaLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(botonComparSemillas, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addComponent(botonComparBarcos, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 143, Short.MAX_VALUE)
                .addGroup(panelTiendaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(comprarParcelas, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelTiendaLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(botonComparParcelas, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(119, 119, 119))
            .addGroup(panelTiendaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTiendaLayout.createSequentialGroup()
                    .addContainerGap(856, Short.MAX_VALUE)
                    .addComponent(oro1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(264, 264, 264)))
        );
        panelTiendaLayout.setVerticalGroup(
            panelTiendaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTiendaLayout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(monedas)
                .addGap(65, 65, 65)
                .addGroup(panelTiendaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comprarSemillas)
                    .addComponent(comprarBarcos)
                    .addComponent(comprarParcelas3)
                    .addComponent(comprarParcelas))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelTiendaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonComparSemillas, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonComparParcelas, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonComparBarcos, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(492, Short.MAX_VALUE))
            .addGroup(panelTiendaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelTiendaLayout.createSequentialGroup()
                    .addGap(50, 50, 50)
                    .addComponent(oro1)
                    .addContainerGap(708, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelTienda, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelTienda, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonComparParcelasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComparParcelasActionPerformed
        eleccionCompra = new EleccionCantidadCompra(myFarm, this, 20);
        myFarm.componentesDeCompra(eleccionCompra);
    }//GEN-LAST:event_botonComparParcelasActionPerformed

    private void botonComparSemillasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComparSemillasActionPerformed
        compSemillas.setVisible(true);
        compSemillas.añadirComponentes();
        compSemillas.repaint();
    }//GEN-LAST:event_botonComparSemillasActionPerformed

    private void botonComparBarcosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComparBarcosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_botonComparBarcosActionPerformed
    
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonComparBarcos;
    private javax.swing.JButton botonComparParcelas;
    private javax.swing.JButton botonComparSemillas;
    private javax.swing.JLabel comprarBarcos;
    private javax.swing.JLabel comprarParcelas;
    private javax.swing.JLabel comprarParcelas3;
    private javax.swing.JLabel comprarSemillas;
    private javax.swing.JLabel monedas;
    private javax.swing.JLabel oro1;
    private javax.swing.JPanel panelTienda;
    // End of variables declaration//GEN-END:variables
    private EleccionCantidadCompra eleccionCompra;
    private ComprarSemillas compSemillas;
    
    
}
