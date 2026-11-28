
package Reportes;

import javax.swing.JLabel;

public class PlantillaReportesGlobales extends javax.swing.JPanel {

    public PlantillaReportesGlobales() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        espacioNombre = new javax.swing.JLabel();
        espacioCantidad = new javax.swing.JLabel();

        espacioNombre.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioNombre.setText("jLabel1");

        espacioCantidad.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioCantidad.setText("0");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(espacioNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 265, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(espacioCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(espacioCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(18, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents
    
    public JLabel getEspacioNombre() {
        return espacioNombre;
    }
    
    public void escribirNombre(String nombre) {
        espacioNombre.setText(nombre);
    } 
    
    public JLabel getEspacioCantidad() {
        return espacioCantidad;
    }
    
    public void escribirCantidadSemillas(int cantidad) {
        espacioCantidad.setText(String.valueOf(cantidad));
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel espacioCantidad;
    private javax.swing.JLabel espacioNombre;
    // End of variables declaration//GEN-END:variables
}
