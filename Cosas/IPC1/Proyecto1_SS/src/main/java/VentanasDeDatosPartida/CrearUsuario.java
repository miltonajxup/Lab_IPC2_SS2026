
package VentanasDeDatosPartida;

import javax.swing.JTextField;

public class CrearUsuario extends javax.swing.JFrame {
    
    private MenuPrincipal menuCargarPartida;
    private RevisionDePartida revisionDePartida;
    
    public CrearUsuario(MenuPrincipal menuCargarPartida) {
        initComponents();
        this.menuCargarPartida = menuCargarPartida;
    }
    
    public void setRevisionPartida(RevisionDePartida revisionPartida) {
        this.revisionDePartida = revisionPartida;
    }
    
    public JTextField getEspacioNombre() {
        return espacioNombre;
    }
    
    public JTextField getEspacioNick() {
        return espacioNick;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoCrearUsuario = new javax.swing.JPanel();
        tituloNick = new javax.swing.JLabel();
        espacioNombre = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        espacioNick = new javax.swing.JTextField();
        botonComenzar = new javax.swing.JButton();
        botonCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tituloNick.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        tituloNick.setText("Ingresa un Nickname para el Comandante");

        espacioNombre.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        jLabel2.setText("Ingresa un Nombre para el Comandante");

        espacioNick.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        botonComenzar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonComenzar.setText("Comenzar");
        botonComenzar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComenzarActionPerformed(evt);
            }
        });

        botonCancelar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCancelar.setText("Cancelar");
        botonCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCancelarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout fondoCrearUsuarioLayout = new javax.swing.GroupLayout(fondoCrearUsuario);
        fondoCrearUsuario.setLayout(fondoCrearUsuarioLayout);
        fondoCrearUsuarioLayout.setHorizontalGroup(
            fondoCrearUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoCrearUsuarioLayout.createSequentialGroup()
                .addGroup(fondoCrearUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(fondoCrearUsuarioLayout.createSequentialGroup()
                        .addGap(317, 317, 317)
                        .addComponent(espacioNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 371, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(fondoCrearUsuarioLayout.createSequentialGroup()
                        .addGap(262, 262, 262)
                        .addComponent(tituloNick, javax.swing.GroupLayout.PREFERRED_SIZE, 473, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(fondoCrearUsuarioLayout.createSequentialGroup()
                        .addGap(312, 312, 312)
                        .addComponent(espacioNick, javax.swing.GroupLayout.PREFERRED_SIZE, 371, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(274, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoCrearUsuarioLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(fondoCrearUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoCrearUsuarioLayout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 473, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(261, 261, 261))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoCrearUsuarioLayout.createSequentialGroup()
                        .addComponent(botonComenzar, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(404, 404, 404))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoCrearUsuarioLayout.createSequentialGroup()
                        .addComponent(botonCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34))))
        );
        fondoCrearUsuarioLayout.setVerticalGroup(
            fondoCrearUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoCrearUsuarioLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(botonCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(espacioNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48)
                .addComponent(tituloNick, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(espacioNick, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52)
                .addComponent(botonComenzar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(88, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoCrearUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoCrearUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonComenzarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComenzarActionPerformed
        revisionDePartida.crearPartida();
    }//GEN-LAST:event_botonComenzarActionPerformed

    private void botonCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCancelarActionPerformed
        this.setVisible(false);
        menuCargarPartida.setVisible(true);
    }//GEN-LAST:event_botonCancelarActionPerformed
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonCancelar;
    private javax.swing.JButton botonComenzar;
    private javax.swing.JTextField espacioNick;
    private javax.swing.JTextField espacioNombre;
    private javax.swing.JPanel fondoCrearUsuario;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel tituloNick;
    // End of variables declaration//GEN-END:variables
    
    public void mostrarBoton(boolean mostrar) {
        botonCancelar.setVisible(mostrar);
    }
    
}
