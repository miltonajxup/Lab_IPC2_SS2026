
package VentanasDeOpciones.Animales;

import java.awt.Dimension;
import javax.swing.JPanel;

public class VentanaComidasAutomaticas extends javax.swing.JFrame {
    
    public VentanaComidasAutomaticas() {
        initComponents();
    }
    
    public JPanel getFondoOpcionesAutomaticas() {
        return fondoOpcionesAutomaticas;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoOpcionesAutomaticas = new javax.swing.JPanel();
        fondoTitulo = new javax.swing.JPanel();
        textoTitulo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        fondoOpcionesAutomaticas.setLayout(new java.awt.GridLayout(5, 1));

        textoTitulo.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoTitulo.setText("   Elecciones Automaticas Elegidas   ");

        javax.swing.GroupLayout fondoTituloLayout = new javax.swing.GroupLayout(fondoTitulo);
        fondoTitulo.setLayout(fondoTituloLayout);
        fondoTituloLayout.setHorizontalGroup(
            fondoTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoTituloLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(textoTitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        fondoTituloLayout.setVerticalGroup(
            fondoTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoTituloLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(textoTitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(fondoOpcionesAutomaticas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(fondoTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(fondoOpcionesAutomaticas, javax.swing.GroupLayout.DEFAULT_SIZE, 356, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel fondoOpcionesAutomaticas;
    private javax.swing.JPanel fondoTitulo;
    private javax.swing.JLabel textoTitulo;
    // End of variables declaration//GEN-END:variables
    
    public void iniciarVentana() {
        fondoOpcionesAutomaticas.setPreferredSize(new Dimension(541, 356));
    }
    
    public void actualizarPanel() {
        fondoOpcionesAutomaticas.repaint();
        fondoOpcionesAutomaticas.revalidate();
    }
    
}

