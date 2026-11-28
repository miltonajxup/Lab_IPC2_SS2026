
package VentanasDeOpciones.Animales;

import javax.swing.JButton;

public class PlantillaDeOpcionesAutomaticas extends javax.swing.JPanel {

    public PlantillaDeOpcionesAutomaticas() {
        initComponents();
    }
    
    public void actualizarLabel(String nombre, int cantidad) {
        espacioNombreOpcion.setText(nombre+" : "+cantidad);
    }
    
    public JButton getBotonEliminar() {
        return botonEliminar;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        espacioNombreOpcion = new javax.swing.JLabel();
        botonEliminar = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(675, 65));

        espacioNombreOpcion.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioNombreOpcion.setText("Nombre : x 000");

        botonEliminar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonEliminar.setText("Eliminar");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(espacioNombreOpcion, javax.swing.GroupLayout.DEFAULT_SIZE, 270, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(botonEliminar)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(espacioNombreOpcion, javax.swing.GroupLayout.DEFAULT_SIZE, 53, Short.MAX_VALUE)
                    .addComponent(botonEliminar))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonEliminar;
    private javax.swing.JLabel espacioNombreOpcion;
    // End of variables declaration//GEN-END:variables
}
