/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package EleccionesDeUsuarios;

import AeroBalamDevs.FechaDelPrograma;
import ManejoDelAeropuerto.ControlDeUsuarioAeropuerto;
import ManejoDelAeropuerto.OpcionesUsuarioAeropuerto;
import ManejoDelAeropuerto.RegistrarUsuarioAeropuerto;
import javax.swing.JFrame;

/**
 *
 * @author millin-115
 */
public class OpcionesDeAeropuerto extends javax.swing.JFrame {
    
    private final MenuEleccionDeUsuario menu;
    private final FechaDelPrograma fechaPrograma;
    private OpcionesUsuarioAeropuerto opcionesUsuario;
    private final int avanzeDeDia;
    private RegistrarUsuarioAeropuerto registrarUsuario;
    private ControlDeUsuarioAeropuerto controlUsuario;
    
    public OpcionesDeAeropuerto(MenuEleccionDeUsuario menu, FechaDelPrograma fechaPrograma) {
        initComponents();
        this.menu = menu;
        this.fechaPrograma = fechaPrograma;
        this.avanzeDeDia = 1;
        escribirFecha();
    }
    
    public void setRegistrarUsuario(RegistrarUsuarioAeropuerto registrarUsuario) {
        this.registrarUsuario = registrarUsuario;
    }
    
    public void setControlUsuario(ControlDeUsuarioAeropuerto controlUsuario) {
        this.controlUsuario = controlUsuario;
    }

    public void setOpcionesUsuario(OpcionesUsuarioAeropuerto opcionesUsuario) {
        this.opcionesUsuario = opcionesUsuario;
    }
    
    public void escribirFecha() {
        espacioFecha.setText("Fecha : "+fechaPrograma.getFecha());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoOpcionesAeropuerto = new javax.swing.JPanel();
        botonRegresar = new javax.swing.JButton();
        espacioFecha = new javax.swing.JLabel();
        botonAvanzar = new javax.swing.JButton();
        botonAdministrador = new javax.swing.JButton();
        botonGerencia = new javax.swing.JButton();
        botonOperadorDeVuelos = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        botonRegresar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonRegresar.setText("Regresar");
        botonRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRegresarActionPerformed(evt);
            }
        });

        espacioFecha.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioFecha.setText("Fecha :");

        botonAvanzar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonAvanzar.setText("Avanzar Dia");
        botonAvanzar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAvanzarActionPerformed(evt);
            }
        });

        botonAdministrador.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonAdministrador.setText("Administrador");
        botonAdministrador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAdministradorActionPerformed(evt);
            }
        });

        botonGerencia.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonGerencia.setText("Gerencia");
        botonGerencia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonGerenciaActionPerformed(evt);
            }
        });

        botonOperadorDeVuelos.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonOperadorDeVuelos.setText("Operador De Vuelos");
        botonOperadorDeVuelos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonOperadorDeVuelosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout fondoOpcionesAeropuertoLayout = new javax.swing.GroupLayout(fondoOpcionesAeropuerto);
        fondoOpcionesAeropuerto.setLayout(fondoOpcionesAeropuertoLayout);
        fondoOpcionesAeropuertoLayout.setHorizontalGroup(
            fondoOpcionesAeropuertoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoOpcionesAeropuertoLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(botonAvanzar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(espacioFecha)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(botonRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37))
            .addGroup(fondoOpcionesAeropuertoLayout.createSequentialGroup()
                .addGroup(fondoOpcionesAeropuertoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(fondoOpcionesAeropuertoLayout.createSequentialGroup()
                        .addGap(246, 246, 246)
                        .addComponent(botonAdministrador))
                    .addGroup(fondoOpcionesAeropuertoLayout.createSequentialGroup()
                        .addGap(211, 211, 211)
                        .addComponent(botonOperadorDeVuelos))
                    .addGroup(fondoOpcionesAeropuertoLayout.createSequentialGroup()
                        .addGap(272, 272, 272)
                        .addComponent(botonGerencia)))
                .addContainerGap(223, Short.MAX_VALUE))
        );
        fondoOpcionesAeropuertoLayout.setVerticalGroup(
            fondoOpcionesAeropuertoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoOpcionesAeropuertoLayout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(fondoOpcionesAeropuertoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(botonRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(fondoOpcionesAeropuertoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(espacioFecha)
                        .addComponent(botonAvanzar)))
                .addGap(69, 69, 69)
                .addComponent(botonAdministrador)
                .addGap(58, 58, 58)
                .addComponent(botonGerencia)
                .addGap(63, 63, 63)
                .addComponent(botonOperadorDeVuelos)
                .addContainerGap(136, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoOpcionesAeropuerto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoOpcionesAeropuerto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonRegresarActionPerformed
        cambiarDeVentana(menu);
    }//GEN-LAST:event_botonRegresarActionPerformed

    private void botonAvanzarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAvanzarActionPerformed
        fechaPrograma.modificarDia(avanzeDeDia);
        escribirFecha();
        opcionesUsuario.escribirFecha();
    }//GEN-LAST:event_botonAvanzarActionPerformed

    private void botonOperadorDeVuelosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonOperadorDeVuelosActionPerformed
        cambiarDeVentana(registrarUsuario);
        controlUsuario.setEsOperador(true);
    }//GEN-LAST:event_botonOperadorDeVuelosActionPerformed

    private void botonGerenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonGerenciaActionPerformed
        cambiarDeVentana(registrarUsuario);
        controlUsuario.setEsGerente(true);
    }//GEN-LAST:event_botonGerenciaActionPerformed

    private void botonAdministradorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAdministradorActionPerformed
        cambiarDeVentana(registrarUsuario);
        controlUsuario.setEsAdministrador(true);
    }//GEN-LAST:event_botonAdministradorActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonAdministrador;
    private javax.swing.JButton botonAvanzar;
    private javax.swing.JButton botonGerencia;
    private javax.swing.JButton botonOperadorDeVuelos;
    private javax.swing.JButton botonRegresar;
    private javax.swing.JLabel espacioFecha;
    private javax.swing.JPanel fondoOpcionesAeropuerto;
    // End of variables declaration//GEN-END:variables
    
    private void cambiarDeVentana(JFrame ventana) {
        this.setVisible(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
}
