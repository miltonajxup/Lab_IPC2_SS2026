/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Pasajero;

import Pasajero.Registro.RegistrarPasajero;
import EleccionesDeUsuarios.MenuEleccionDeUsuario;
import javax.swing.JFrame;

/**
 *
 * @author millin-115
 */
public class OpcionesDePasajero extends javax.swing.JFrame {
    
    private MenuEleccionDeUsuario menu;
    private ComprarBoletos comprarBoletos;
    private RegistrarPasajero registrarPasajero;
    
    public OpcionesDePasajero(MenuEleccionDeUsuario menu) {
        this.menu = menu;
        initComponents();
    }
    
    public void setComprarBoletos(ComprarBoletos comprarBoletos) {
        this.comprarBoletos = comprarBoletos;
    }
    
    public void setRegistrarPasajero(RegistrarPasajero registrarPasajero) {
        this.registrarPasajero = registrarPasajero;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoOpcionesPasajero = new javax.swing.JPanel();
        botonRegresar = new javax.swing.JButton();
        botonComprarBoleto = new javax.swing.JButton();
        botonRegistrarse = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        botonRegresar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonRegresar.setText("Regresar");
        botonRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRegresarActionPerformed(evt);
            }
        });

        botonComprarBoleto.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonComprarBoleto.setText("Comprar Boleto");
        botonComprarBoleto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComprarBoletoActionPerformed(evt);
            }
        });

        botonRegistrarse.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonRegistrarse.setText("Registrarse");
        botonRegistrarse.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRegistrarseActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout fondoOpcionesPasajeroLayout = new javax.swing.GroupLayout(fondoOpcionesPasajero);
        fondoOpcionesPasajero.setLayout(fondoOpcionesPasajeroLayout);
        fondoOpcionesPasajeroLayout.setHorizontalGroup(
            fondoOpcionesPasajeroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoOpcionesPasajeroLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(botonRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37))
            .addGroup(fondoOpcionesPasajeroLayout.createSequentialGroup()
                .addGap(204, 204, 204)
                .addGroup(fondoOpcionesPasajeroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(botonRegistrarse, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonComprarBoleto, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(231, Short.MAX_VALUE))
        );
        fondoOpcionesPasajeroLayout.setVerticalGroup(
            fondoOpcionesPasajeroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoOpcionesPasajeroLayout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(botonRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(56, 56, 56)
                .addComponent(botonComprarBoleto, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(56, 56, 56)
                .addComponent(botonRegistrarse, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(118, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoOpcionesPasajero, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoOpcionesPasajero, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonRegresarActionPerformed
        cambiarDeVentana(menu);
    }//GEN-LAST:event_botonRegresarActionPerformed

    private void botonComprarBoletoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComprarBoletoActionPerformed
        comprarBoletos.colocarOpcionesDeCompra();
        cambiarDeVentana(comprarBoletos);
    }//GEN-LAST:event_botonComprarBoletoActionPerformed

    private void botonRegistrarseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonRegistrarseActionPerformed
        cambiarDeVentana(registrarPasajero);
    }//GEN-LAST:event_botonRegistrarseActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonComprarBoleto;
    private javax.swing.JButton botonRegistrarse;
    private javax.swing.JButton botonRegresar;
    private javax.swing.JPanel fondoOpcionesPasajero;
    // End of variables declaration//GEN-END:variables
    
    private void cambiarDeVentana(JFrame ventana) {
        this.setVisible(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
}
