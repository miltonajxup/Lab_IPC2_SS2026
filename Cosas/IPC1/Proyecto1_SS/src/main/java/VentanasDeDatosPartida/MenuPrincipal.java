
package VentanasDeDatosPartida;

public class MenuPrincipal extends javax.swing.JFrame {
    
    private JugadoresDisponibles jugadoresDisponibles;
    private CrearUsuario crearUsuario;
    private MenuParaCrear menuParaCrear;
    
    public MenuPrincipal() {
        initComponents();
    }
    
    public void setJugadoresDisponibles(JugadoresDisponibles jugadoresDisponibles) {
        this.jugadoresDisponibles = jugadoresDisponibles;
    }
    
    public void setCrearUsuario(CrearUsuario crearUsuario) {
        this.crearUsuario = crearUsuario;
    }
    
    public void setMenuParaCrear(MenuParaCrear menuParaCrear) {
        this.menuParaCrear = menuParaCrear;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        botonCargarPartida = new javax.swing.JButton();
        botonNuevaPartida = new javax.swing.JButton();
        botonCrear = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        botonCargarPartida.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCargarPartida.setText("Cargar Partida");
        botonCargarPartida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCargarPartidaActionPerformed(evt);
            }
        });

        botonNuevaPartida.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonNuevaPartida.setText("Nueva Partida");
        botonNuevaPartida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonNuevaPartidaActionPerformed(evt);
            }
        });

        botonCrear.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCrear.setText("Crear");
        botonCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCrearActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(221, 221, 221)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(botonCrear, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonNuevaPartida, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonCargarPartida, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(231, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addComponent(botonCargarPartida, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59)
                .addComponent(botonNuevaPartida, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(67, 67, 67)
                .addComponent(botonCrear, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(82, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonCargarPartidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCargarPartidaActionPerformed
        this.setVisible(false);
        jugadoresDisponibles.arreglarBotones();
        jugadoresDisponibles.setVisible(true);
    }//GEN-LAST:event_botonCargarPartidaActionPerformed

    private void botonNuevaPartidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonNuevaPartidaActionPerformed
        this.setVisible(false);
        crearUsuario.mostrarBoton(true);
        crearUsuario.setVisible(true);
    }//GEN-LAST:event_botonNuevaPartidaActionPerformed

    private void botonCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCrearActionPerformed
        this.setVisible(false);
        menuParaCrear.setVisible(true);
    }//GEN-LAST:event_botonCrearActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonCargarPartida;
    private javax.swing.JButton botonCrear;
    private javax.swing.JButton botonNuevaPartida;
    // End of variables declaration//GEN-END:variables
}
