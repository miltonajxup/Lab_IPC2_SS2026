/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Pasajero.Registro;

import Exceptions.BusquedaIncorrectaException;
import Exceptions.ErrorDeUsuarioException;
import Exceptions.ListaException;
import Pasajero.OpcionesDePasajero;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class RegistrarPasajero extends javax.swing.JFrame {
    
    private final OpcionesDePasajero opcionesPasajero;
    private ControlRegistroPasajero controlRegistro;
    private RegistrosVentana registrosVentana;
    
    public RegistrarPasajero(OpcionesDePasajero opcionesPasajero) {
        this.opcionesPasajero = opcionesPasajero;
        initComponents();
    }
    
    public void setControlRegistro(ControlRegistroPasajero controlRegistro) {
        this.controlRegistro = controlRegistro;
    }
    
    public void setRegistrosVentana(RegistrosVentana registrosVentana) {
        this.registrosVentana = registrosVentana;
    }
    
    public String getPasaporte() {
        return espacioNumeroPasaporte.getText();
    }
    
    public String getContraseña() {
        return espacioContraseña.getText();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoRegistrar = new javax.swing.JPanel();
        botonCancelar = new javax.swing.JButton();
        espacioNumeroPasaporte = new javax.swing.JTextField();
        espacioContraseña = new javax.swing.JTextField();
        botonIngresar = new javax.swing.JButton();
        textoContraseña = new javax.swing.JLabel();
        textoPasaporte = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        botonCancelar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonCancelar.setText("Cancelar");
        botonCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCancelarActionPerformed(evt);
            }
        });

        espacioNumeroPasaporte.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        espacioContraseña.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        botonIngresar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonIngresar.setText("Ingresar");
        botonIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonIngresarActionPerformed(evt);
            }
        });

        textoContraseña.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoContraseña.setText("Contraseña");

        textoPasaporte.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoPasaporte.setText("Pasaporte");

        javax.swing.GroupLayout fondoRegistrarLayout = new javax.swing.GroupLayout(fondoRegistrar);
        fondoRegistrar.setLayout(fondoRegistrarLayout);
        fondoRegistrarLayout.setHorizontalGroup(
            fondoRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoRegistrarLayout.createSequentialGroup()
                .addContainerGap(469, Short.MAX_VALUE)
                .addComponent(botonCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(47, 47, 47))
            .addGroup(fondoRegistrarLayout.createSequentialGroup()
                .addGroup(fondoRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(fondoRegistrarLayout.createSequentialGroup()
                        .addGap(243, 243, 243)
                        .addComponent(botonIngresar, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(fondoRegistrarLayout.createSequentialGroup()
                        .addGap(261, 261, 261)
                        .addComponent(textoPasaporte))
                    .addGroup(fondoRegistrarLayout.createSequentialGroup()
                        .addGap(107, 107, 107)
                        .addGroup(fondoRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(espacioContraseña, javax.swing.GroupLayout.PREFERRED_SIZE, 401, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(espacioNumeroPasaporte, javax.swing.GroupLayout.PREFERRED_SIZE, 401, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(fondoRegistrarLayout.createSequentialGroup()
                .addGap(256, 256, 256)
                .addComponent(textoContraseña)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        fondoRegistrarLayout.setVerticalGroup(
            fondoRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoRegistrarLayout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(botonCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(textoPasaporte)
                .addGap(18, 18, 18)
                .addComponent(espacioNumeroPasaporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(textoContraseña)
                .addGap(18, 18, 18)
                .addComponent(espacioContraseña, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(53, 53, 53)
                .addComponent(botonIngresar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(63, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoRegistrar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoRegistrar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCancelarActionPerformed
        cambiarDeVentana(opcionesPasajero);
        limpiar();
    }//GEN-LAST:event_botonCancelarActionPerformed

    private void botonIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonIngresarActionPerformed
        try {
            controlRegistro.ingresar();
            cambiarDeVentana(registrosVentana);
            limpiar();
        } catch (ErrorDeUsuarioException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonIngresarActionPerformed
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonCancelar;
    private javax.swing.JButton botonIngresar;
    private javax.swing.JTextField espacioContraseña;
    private javax.swing.JTextField espacioNumeroPasaporte;
    private javax.swing.JPanel fondoRegistrar;
    private javax.swing.JLabel textoContraseña;
    private javax.swing.JLabel textoPasaporte;
    // End of variables declaration//GEN-END:variables
    
    private void cambiarDeVentana(JFrame ventana) {
        this.setVisible(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
    private void limpiar() {
        espacioNumeroPasaporte.setText("");
        espacioContraseña.setText("");
    }
    
}
