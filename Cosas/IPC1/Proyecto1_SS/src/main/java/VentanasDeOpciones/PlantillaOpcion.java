
package VentanasDeOpciones;

import javax.swing.JButton;
import javax.swing.JLabel;

public class PlantillaOpcion extends javax.swing.JPanel {

    public PlantillaOpcion() {
        initComponents();
    }
    
    public void limpiarCantidad() {
        espacioCantidad.setText("");
    }
    
    public void colocarNombre(String nombre) {
        espacioNombreComida.setText(nombre);
    }
    
    public JLabel getEspacioNombre() {
        return espacioNombreComida;
    }
    
    public void modificarCantidad(int cantidad) {
        espacioCantidad.setText("x"+cantidad);
    }
    
    public JButton getBoton() {
        return botonElegirComida;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        espacioNombreComida = new javax.swing.JLabel();
        botonElegirComida = new javax.swing.JButton();
        espacioCantidad = new javax.swing.JLabel();

        espacioNombreComida.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioNombreComida.setText("Comida");

        espacioCantidad.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioCantidad.setText("x100");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(botonElegirComida, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(espacioNombreComida, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(espacioCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(espacioNombreComida, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(espacioCantidad, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(botonElegirComida, javax.swing.GroupLayout.DEFAULT_SIZE, 194, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents
    

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonElegirComida;
    private javax.swing.JLabel espacioCantidad;
    private javax.swing.JLabel espacioNombreComida;
    // End of variables declaration//GEN-END:variables
    
    
    
}
