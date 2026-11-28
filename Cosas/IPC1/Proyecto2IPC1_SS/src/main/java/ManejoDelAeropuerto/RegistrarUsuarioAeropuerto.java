/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ManejoDelAeropuerto;

import EleccionesDeUsuarios.OpcionesDeAeropuerto;
import Exceptions.ErrorDeUsuarioException;
import Exceptions.ListaException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class RegistrarUsuarioAeropuerto extends javax.swing.JFrame {
    
    private final OpcionesDeAeropuerto opcionesDeAeropuerto;
    private OpcionesUsuarioAeropuerto opcionesUsuario;
    private ControlDeUsuarioAeropuerto controlUsuario;
    
    public RegistrarUsuarioAeropuerto(OpcionesDeAeropuerto opcionesDeAeropuerto) {
        initComponents();
        this.opcionesDeAeropuerto = opcionesDeAeropuerto;
    }
    
    public void setControlUsuario(ControlDeUsuarioAeropuerto controlUsuario) {
        this.controlUsuario = controlUsuario;
    }
    
    public void setOpcionesUsuario(OpcionesUsuarioAeropuerto opcionesUsuario) {
        this.opcionesUsuario = opcionesUsuario;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        botonRegresar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        espacioUsuario = new javax.swing.JTextField();
        espacioContraseña = new javax.swing.JTextField();
        textoUsuario = new javax.swing.JLabel();
        textoContraseña = new javax.swing.JLabel();
        botonIngresar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        botonRegresar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonRegresar.setText("Regresar");
        botonRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRegresarActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel1.setText("Ingresa al Sitema");

        espacioUsuario.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        espacioContraseña.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        textoUsuario.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoUsuario.setText("Escribe el Usuario");

        textoContraseña.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoContraseña.setText("Contraseña");

        botonIngresar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonIngresar.setText("Ingresar");
        botonIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonIngresarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(botonRegresar)
                .addGap(25, 25, 25))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(265, 265, 265)
                        .addComponent(textoContraseña))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(151, 151, 151)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(espacioContraseña, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(espacioUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(234, 234, 234)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(textoUsuario))))
                .addGap(0, 156, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(269, 269, 269)
                .addComponent(botonIngresar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonRegresar)
                    .addComponent(jLabel1))
                .addGap(56, 56, 56)
                .addComponent(textoUsuario)
                .addGap(18, 18, 18)
                .addComponent(espacioUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(textoContraseña)
                .addGap(18, 18, 18)
                .addComponent(espacioContraseña, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addComponent(botonIngresar)
                .addContainerGap(88, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonRegresarActionPerformed
        cambiarVentana(opcionesDeAeropuerto);
        controlUsuario.limpiarEleccion();
        limpiar();
    }//GEN-LAST:event_botonRegresarActionPerformed

    private void botonIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonIngresarActionPerformed
        try {
            controlUsuario.verificarIngreso(espacioUsuario.getText(), espacioContraseña.getText());
            cambiarVentana(opcionesUsuario);
            limpiar();
        } catch (ErrorDeUsuarioException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonIngresarActionPerformed
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonIngresar;
    private javax.swing.JButton botonRegresar;
    private javax.swing.JTextField espacioContraseña;
    private javax.swing.JTextField espacioUsuario;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel textoContraseña;
    private javax.swing.JLabel textoUsuario;
    // End of variables declaration//GEN-END:variables
    
    private void cambiarVentana(JFrame ventana) {
        this.setVisible(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
    public void limpiar() {
        espacioUsuario.setText("");
        espacioContraseña.setText("");
    }
    
}
