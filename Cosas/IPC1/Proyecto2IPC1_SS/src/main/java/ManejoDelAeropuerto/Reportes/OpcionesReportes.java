/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ManejoDelAeropuerto.Reportes;

import Exceptions.ListaException;
import ManejoDelAeropuerto.Gerente.OpcionesPorAerolinea;
import ManejoDelAeropuerto.Gerente.VentanaReportesAdministrador;
import ManejoDelAeropuerto.OpcionesUsuarioAeropuerto;
import ManejoDelAeropuerto.VentanaDeOpciones;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class OpcionesReportes extends javax.swing.JFrame {
    
    private final OpcionesUsuarioAeropuerto opcionesUsuario;
    private final VentanaTodasLasListas ventanaListas;
    private final VentanaDeOpciones ventanaOpciones;
    private final OpcionesPorAerolinea opcionesAerolineas;
    private final ColocarListados colocarListados;
    private final VentanaReportesAdministrador ventanaAdministrador;
    
    public OpcionesReportes(OpcionesUsuarioAeropuerto opcionesUsuario, VentanaTodasLasListas ventanaListas, VentanaDeOpciones ventanaOpciones, OpcionesPorAerolinea opcionesAerolineas, ColocarListados colocarListados, VentanaReportesAdministrador ventanaAdministrador) {
        initComponents();
        this.opcionesUsuario = opcionesUsuario;
        this.ventanaListas = ventanaListas;
        this.ventanaOpciones = ventanaOpciones;
        this.opcionesAerolineas = opcionesAerolineas;
        this.colocarListados = colocarListados;
        this.ventanaAdministrador = ventanaAdministrador;
    }
    
    public void mostrarEstaVentana(boolean mostrar) {
        this.setLocationRelativeTo(null);
        this.setVisible(mostrar);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        botonListas = new javax.swing.JButton();
        botonReportesPasajeros = new javax.swing.JButton();
        botonReportesAerolineas = new javax.swing.JButton();
        botonRegresar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        botonListas.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonListas.setText("Mostrar las Listas guardadas");
        botonListas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonListasActionPerformed(evt);
            }
        });

        botonReportesPasajeros.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonReportesPasajeros.setText("Reportes Pasajeros");
        botonReportesPasajeros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonReportesPasajerosActionPerformed(evt);
            }
        });

        botonReportesAerolineas.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonReportesAerolineas.setText("Reportes Por Aerolinea");
        botonReportesAerolineas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonReportesAerolineasActionPerformed(evt);
            }
        });

        botonRegresar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonRegresar.setText("Regresar");
        botonRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRegresarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(188, 188, 188)
                        .addComponent(botonListas))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(227, 227, 227)
                        .addComponent(botonReportesPasajeros)))
                .addContainerGap(184, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(botonReportesAerolineas)
                        .addGap(210, 210, 210))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(botonRegresar)
                        .addGap(49, 49, 49))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(botonRegresar)
                .addGap(41, 41, 41)
                .addComponent(botonListas)
                .addGap(52, 52, 52)
                .addComponent(botonReportesPasajeros)
                .addGap(64, 64, 64)
                .addComponent(botonReportesAerolineas)
                .addContainerGap(129, Short.MAX_VALUE))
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
        cambiarVentana(opcionesUsuario);
    }//GEN-LAST:event_botonRegresarActionPerformed

    private void botonListasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonListasActionPerformed
        try {
            colocarListados.colocarListas();
            cambiarVentana(ventanaListas);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonListasActionPerformed

    private void botonReportesAerolineasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonReportesAerolineasActionPerformed
        try {
            ventanaOpciones.limpiarPanel();
            opcionesAerolineas.opcionesAdministrador();
            cambiarVentana(ventanaOpciones);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonReportesAerolineasActionPerformed

    private void botonReportesPasajerosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonReportesPasajerosActionPerformed
        cambiarVentana(ventanaAdministrador);
    }//GEN-LAST:event_botonReportesPasajerosActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonListas;
    private javax.swing.JButton botonRegresar;
    private javax.swing.JButton botonReportesAerolineas;
    private javax.swing.JButton botonReportesPasajeros;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
    
    private void cambiarVentana(JFrame ventana) {
        this.setVisible(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
}
