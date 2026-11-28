/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ManejoDelAeropuerto.Administrador;

import ManejoDelAeropuerto.OpcionesUsuarioAeropuerto;
import javax.swing.JFrame;

/**
 *
 * @author millin-115
 */
public class OpcionesParaCrear extends javax.swing.JFrame {
    
    private final OpcionesUsuarioAeropuerto opcionesAeropuerto;
    private PlantillaParaCrear plantillaParaCrear;
    
    public OpcionesParaCrear(OpcionesUsuarioAeropuerto opcionesAeropuerto) {
        initComponents();
        this.opcionesAeropuerto = opcionesAeropuerto;
    }
    
    public void setPlantillaCrear(PlantillaParaCrear plantillaParaCrear) {
        this.plantillaParaCrear = plantillaParaCrear;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        botonRegresar = new javax.swing.JButton();
        botonAeropuerto = new javax.swing.JButton();
        botonAerolinea = new javax.swing.JButton();
        botonAvion = new javax.swing.JButton();
        botonDistancia = new javax.swing.JButton();
        botonVuelo = new javax.swing.JButton();
        botonPasaporte = new javax.swing.JButton();
        botonTarjeta = new javax.swing.JButton();
        botonReservacion = new javax.swing.JButton();
        botonAdministrador = new javax.swing.JButton();
        botonGerente = new javax.swing.JButton();
        botonOperador = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        botonRegresar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonRegresar.setText("Regresar");
        botonRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRegresarActionPerformed(evt);
            }
        });

        botonAeropuerto.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonAeropuerto.setText("Aeropuerto");
        botonAeropuerto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAeropuertoActionPerformed(evt);
            }
        });

        botonAerolinea.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonAerolinea.setText("Aerolinea");
        botonAerolinea.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAerolineaActionPerformed(evt);
            }
        });

        botonAvion.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonAvion.setText("Avion");
        botonAvion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAvionActionPerformed(evt);
            }
        });

        botonDistancia.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonDistancia.setText("Distancia");
        botonDistancia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonDistanciaActionPerformed(evt);
            }
        });

        botonVuelo.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonVuelo.setText("Vuelo");
        botonVuelo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonVueloActionPerformed(evt);
            }
        });

        botonPasaporte.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonPasaporte.setText("Pasaporte");
        botonPasaporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonPasaporteActionPerformed(evt);
            }
        });

        botonTarjeta.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonTarjeta.setText("Tarjeta");
        botonTarjeta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonTarjetaActionPerformed(evt);
            }
        });

        botonReservacion.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonReservacion.setText("Reservacion");
        botonReservacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonReservacionActionPerformed(evt);
            }
        });

        botonAdministrador.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonAdministrador.setText("Administrador");
        botonAdministrador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAdministradorActionPerformed(evt);
            }
        });

        botonGerente.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonGerente.setText("Gerente");
        botonGerente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonGerenteActionPerformed(evt);
            }
        });

        botonOperador.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonOperador.setText("Operador");
        botonOperador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonOperadorActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(botonRegresar)
                .addGap(51, 51, 51))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(277, 277, 277)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(botonAeropuerto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(botonAerolinea, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(botonAvion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(botonDistancia, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(botonVuelo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(botonPasaporte, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(botonTarjeta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(botonReservacion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(botonAdministrador, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(botonGerente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(botonOperador, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(276, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(botonRegresar)
                .addGap(18, 18, 18)
                .addComponent(botonAeropuerto)
                .addGap(18, 18, 18)
                .addComponent(botonAerolinea)
                .addGap(18, 18, 18)
                .addComponent(botonAvion)
                .addGap(18, 18, 18)
                .addComponent(botonDistancia)
                .addGap(18, 18, 18)
                .addComponent(botonVuelo)
                .addGap(18, 18, 18)
                .addComponent(botonPasaporte)
                .addGap(18, 18, 18)
                .addComponent(botonTarjeta)
                .addGap(18, 18, 18)
                .addComponent(botonReservacion)
                .addGap(18, 18, 18)
                .addComponent(botonAdministrador)
                .addGap(18, 18, 18)
                .addComponent(botonGerente)
                .addGap(18, 18, 18)
                .addComponent(botonOperador)
                .addContainerGap(75, Short.MAX_VALUE))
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
        cambiarVentana(opcionesAeropuerto);
    }//GEN-LAST:event_botonRegresarActionPerformed

    private void botonAeropuertoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAeropuertoActionPerformed
        plantillaParaCrear.prepararParaAeropuerto();
        cambiarVentana(plantillaParaCrear);
    }//GEN-LAST:event_botonAeropuertoActionPerformed

    private void botonAerolineaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAerolineaActionPerformed
        plantillaParaCrear.prepararParaAerolinea();
        cambiarVentana(plantillaParaCrear);
    }//GEN-LAST:event_botonAerolineaActionPerformed

    private void botonAvionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAvionActionPerformed
        plantillaParaCrear.prepararParaAvion();
        cambiarVentana(plantillaParaCrear);
    }//GEN-LAST:event_botonAvionActionPerformed

    private void botonDistanciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonDistanciaActionPerformed
        plantillaParaCrear.prepararParaDistancia();
        cambiarVentana(plantillaParaCrear);
    }//GEN-LAST:event_botonDistanciaActionPerformed

    private void botonVueloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonVueloActionPerformed
        plantillaParaCrear.prepararParaVuelo();
        cambiarVentana(plantillaParaCrear);
    }//GEN-LAST:event_botonVueloActionPerformed

    private void botonPasaporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonPasaporteActionPerformed
        plantillaParaCrear.prepararParaPasaporte();
        cambiarVentana(plantillaParaCrear);
    }//GEN-LAST:event_botonPasaporteActionPerformed

    private void botonTarjetaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonTarjetaActionPerformed
        plantillaParaCrear.prepararParaTarjeta();
        cambiarVentana(plantillaParaCrear);
    }//GEN-LAST:event_botonTarjetaActionPerformed

    private void botonReservacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonReservacionActionPerformed
        plantillaParaCrear.prepararParaReservacion();
        cambiarVentana(plantillaParaCrear);
    }//GEN-LAST:event_botonReservacionActionPerformed

    private void botonAdministradorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAdministradorActionPerformed
        plantillaParaCrear.prepararParaAdministrador();
        cambiarVentana(plantillaParaCrear);
    }//GEN-LAST:event_botonAdministradorActionPerformed

    private void botonGerenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonGerenteActionPerformed
        plantillaParaCrear.prepararParaGerente();
        cambiarVentana(plantillaParaCrear);
    }//GEN-LAST:event_botonGerenteActionPerformed

    private void botonOperadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonOperadorActionPerformed
        plantillaParaCrear.prepararParaOperador();
        cambiarVentana(plantillaParaCrear);
    }//GEN-LAST:event_botonOperadorActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonAdministrador;
    private javax.swing.JButton botonAerolinea;
    private javax.swing.JButton botonAeropuerto;
    private javax.swing.JButton botonAvion;
    private javax.swing.JButton botonDistancia;
    private javax.swing.JButton botonGerente;
    private javax.swing.JButton botonOperador;
    private javax.swing.JButton botonPasaporte;
    private javax.swing.JButton botonRegresar;
    private javax.swing.JButton botonReservacion;
    private javax.swing.JButton botonTarjeta;
    private javax.swing.JButton botonVuelo;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
    
    private void cambiarVentana(JFrame ventana) {
        this.setVisible(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
}
