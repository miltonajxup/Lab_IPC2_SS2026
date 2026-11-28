/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package EleccionesDeUsuarios;

import Archivos.GuardadoManual;
import Pasajero.OpcionesDePasajero;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class MenuEleccionDeUsuario extends javax.swing.JFrame {
    
    private OpcionesDePasajero opPasajero;
    private OpcionesDeAeropuerto opAeropuerto;
    private GuardadoManual guardadoManual;
    
    public MenuEleccionDeUsuario(GuardadoManual guardadoManual) {
        initComponents();
        this.guardadoManual = guardadoManual;
    }
    
    public void setOpPasajero(OpcionesDePasajero opPasajero) {
        this.opPasajero = opPasajero;
    }
    
    public void setOpAeropuerto(OpcionesDeAeropuerto opAeropuerto) {
        this.opAeropuerto = opAeropuerto;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoMenu = new javax.swing.JPanel();
        textoEleccion = new javax.swing.JLabel();
        botonOpcionesPasajero = new javax.swing.JButton();
        botonOpcionesPersonal = new javax.swing.JButton();
        botonGuardarArchivos = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        textoEleccion.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoEleccion.setText("Elige que tipo de Usuario Eres");

        botonOpcionesPasajero.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonOpcionesPasajero.setText("Pasajero");
        botonOpcionesPasajero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonOpcionesPasajeroActionPerformed(evt);
            }
        });

        botonOpcionesPersonal.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonOpcionesPersonal.setText("Personal del Aeropuerto");
        botonOpcionesPersonal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonOpcionesPersonalActionPerformed(evt);
            }
        });

        botonGuardarArchivos.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonGuardarArchivos.setText("Guardar Archivos");
        botonGuardarArchivos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonGuardarArchivosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout fondoMenuLayout = new javax.swing.GroupLayout(fondoMenu);
        fondoMenu.setLayout(fondoMenuLayout);
        fondoMenuLayout.setHorizontalGroup(
            fondoMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoMenuLayout.createSequentialGroup()
                .addContainerGap(213, Short.MAX_VALUE)
                .addGroup(fondoMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoMenuLayout.createSequentialGroup()
                        .addComponent(textoEleccion, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(203, 203, 203))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoMenuLayout.createSequentialGroup()
                        .addGroup(fondoMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(botonOpcionesPersonal, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonOpcionesPasajero, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonGuardarArchivos, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(220, 220, 220))))
        );
        fondoMenuLayout.setVerticalGroup(
            fondoMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoMenuLayout.createSequentialGroup()
                .addGap(92, 92, 92)
                .addComponent(textoEleccion, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(49, 49, 49)
                .addComponent(botonOpcionesPasajero, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(62, 62, 62)
                .addComponent(botonOpcionesPersonal, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52)
                .addComponent(botonGuardarArchivos, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(53, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonOpcionesPasajeroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonOpcionesPasajeroActionPerformed
        cambiarDeVentana(opPasajero);
    }//GEN-LAST:event_botonOpcionesPasajeroActionPerformed

    private void botonOpcionesPersonalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonOpcionesPersonalActionPerformed
        this.setVisible(false);
        opAeropuerto.setLocationRelativeTo(null);
        opAeropuerto.setVisible(true);
    }//GEN-LAST:event_botonOpcionesPersonalActionPerformed

    private void botonGuardarArchivosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonGuardarArchivosActionPerformed
        guardadoManual.guardarArchivos();
        JOptionPane.showMessageDialog(null, "Los archivos se guardaron de forma correcta");
    }//GEN-LAST:event_botonGuardarArchivosActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonGuardarArchivos;
    private javax.swing.JButton botonOpcionesPasajero;
    private javax.swing.JButton botonOpcionesPersonal;
    private javax.swing.JPanel fondoMenu;
    private javax.swing.JLabel textoEleccion;
    // End of variables declaration//GEN-END:variables
    
    private void cambiarDeVentana(JFrame ventana) {
        this.setVisible(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
}
