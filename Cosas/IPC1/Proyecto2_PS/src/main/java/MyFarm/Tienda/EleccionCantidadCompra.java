
package MyFarm.Tienda;

import Excepciones.ExcepcionCompra;
import MyFarm.MyFarm;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class EleccionCantidadCompra extends javax.swing.JFrame {
    
    private MyFarm myFarm;
    private Tienda tienda;
    private int cantidadNumero;
    private int precio;
    
    public EleccionCantidadCompra(MyFarm myFarm, Tienda tienda, int precio) {
        initComponents();
        this.myFarm = myFarm;
        this.tienda = tienda;
        this.precio = precio;
        etiquetaPrecio.setText("Precio: "+precio);
        cantidadNumero = 1;
    }
    public void reiniciarCantidad(){
        this.setLocationRelativeTo(null);
        cantidadNumero = 1;
        if(myFarm.getOroDisponible() < precio){
            cantidadNumero = 0;
        }
        cantidad.setText(String.valueOf(cantidadNumero));
    }
    public JButton getMas() {
        return mas;
    }
    public JButton getMenos() {
        return menos;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelCompras = new javax.swing.JPanel();
        mas = new javax.swing.JButton();
        menos = new javax.swing.JButton();
        cantidad = new javax.swing.JLabel();
        completarCompra = new javax.swing.JButton();
        cancelar = new javax.swing.JButton();
        etiquetaPrecio = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        panelCompras.setBackground(new java.awt.Color(51, 102, 0));

        mas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                masActionPerformed(evt);
            }
        });

        menos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menosActionPerformed(evt);
            }
        });

        cantidad.setFont(new java.awt.Font("Liberation Sans", 0, 75)); // NOI18N
        cantidad.setText("1");

        completarCompra.setText("Comprar");
        completarCompra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                completarCompraActionPerformed(evt);
            }
        });

        cancelar.setText("Cancelar");
        cancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelarActionPerformed(evt);
            }
        });

        etiquetaPrecio.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        etiquetaPrecio.setText("Precio: 0");

        javax.swing.GroupLayout panelComprasLayout = new javax.swing.GroupLayout(panelCompras);
        panelCompras.setLayout(panelComprasLayout);
        panelComprasLayout.setHorizontalGroup(
            panelComprasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelComprasLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(cancelar)
                .addGap(20, 20, 20))
            .addGroup(panelComprasLayout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(panelComprasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(menos, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(mas, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                .addGroup(panelComprasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelComprasLayout.createSequentialGroup()
                        .addComponent(completarCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(43, 43, 43))
                    .addComponent(cantidad, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(etiquetaPrecio, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        panelComprasLayout.setVerticalGroup(
            panelComprasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelComprasLayout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(panelComprasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelComprasLayout.createSequentialGroup()
                        .addComponent(mas, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49)
                        .addComponent(menos, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelComprasLayout.createSequentialGroup()
                        .addComponent(etiquetaPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cantidad)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(completarCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(cancelar)
                .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelCompras, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelCompras, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelarActionPerformed
        this.setVisible(false);
    }//GEN-LAST:event_cancelarActionPerformed

    private void masActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_masActionPerformed
        cantidadNumero++;
        if(myFarm.getOroDisponible() < precio*cantidadNumero){
            try {
                throw new ExcepcionCompra("No puedes comprar mas de "+(cantidadNumero-1)+" porque no tienes suficiente oro");
            } catch (ExcepcionCompra ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
                cantidadNumero--;
            }
        }
        if(cantidadNumero > myFarm.getClaseTamaño().getLimite()){
            cantidadNumero = myFarm.getClaseTamaño().getLimite();
        }
        cantidad.setText(String.valueOf(cantidadNumero));
    }//GEN-LAST:event_masActionPerformed

    private void menosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menosActionPerformed
        cantidadNumero--;
        if(cantidadNumero < 0){
            cantidadNumero = 0;
        }
        cantidad.setText(String.valueOf(cantidadNumero));
    }//GEN-LAST:event_menosActionPerformed

    private void completarCompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_completarCompraActionPerformed
        boolean ocurrioExcepcion = false;
        int nuevoOro = myFarm.getOroDisponible() - precio*cantidadNumero;
        if(nuevoOro < 0){
            try {
                throw new ExcepcionCompra("No puedes comprar porque no tienes oro");
            } catch (ExcepcionCompra ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
                ocurrioExcepcion = true;
            }
        }
        if(!ocurrioExcepcion){
            myFarm.modificarOro(nuevoOro);
            if(precio == 20){
                myFarm.getClaseTamaño().aumentarParcelas(cantidadNumero);
            }
            if(precio == 10){
                myFarm.setSemillasMaiz(cantidadNumero);
            }
            if(precio == 30){
                myFarm.setBrotesManzano(cantidadNumero);
            }
            this.setVisible(false);
            tienda.setVisible(false);
        }
    }//GEN-LAST:event_completarCompraActionPerformed
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cancelar;
    private javax.swing.JLabel cantidad;
    private javax.swing.JButton completarCompra;
    private javax.swing.JLabel etiquetaPrecio;
    private javax.swing.JButton mas;
    private javax.swing.JButton menos;
    private javax.swing.JPanel panelCompras;
    // End of variables declaration//GEN-END:variables
    
}
