/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ManejoDelAeropuerto.ControlDelOperador;

import Archivos.ObjetosCargados.Vuelo;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.ControlAeropuertoException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ManejoDelAeropuerto.EfectosDeOpciones.ControladorCambiarFecha;
import ManejoDelAeropuerto.EfectosDeOpciones.ControladorDeVuelo;
import ManejoDelAeropuerto.OpcionesUsuarioAeropuerto;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class VentanaControlVuelo extends javax.swing.JFrame {
    
    private final OpcionesUsuarioAeropuerto opcionesUsuario;
    private final ControladorDeVuelo controladorVuelo;
    private final ControladorCambiarFecha controladorFecha;
    
    public VentanaControlVuelo(OpcionesUsuarioAeropuerto opcionesUsuario, ControladorDeVuelo controladorVuelo, ControladorCambiarFecha controladorFecha) {
        initComponents();
        this.opcionesUsuario = opcionesUsuario;
        this.controladorVuelo = controladorVuelo;
        this.controladorFecha = controladorFecha;
    }
    
    public void setVuelo(Vuelo vuelo) {
        controladorVuelo.setVueloElegido(vuelo);
        controladorFecha.setVueloElegido(vuelo);
    }
    
    public void mostrarVentana(boolean mostrar) {
        this.setLocationRelativeTo(null);
        this.setVisible(mostrar);
    }
    
    public void limpiar() {
        espacioDia.setText("");
        espacioMes.setText("");
        espacioAño.setText("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        botonRegresar = new javax.swing.JButton();
        espacioVuelo = new javax.swing.JLabel();
        espacioFechaSalida = new javax.swing.JLabel();
        espacioEstadoVuelo = new javax.swing.JLabel();
        botonIniciarVuelo = new javax.swing.JButton();
        botonCancelarVuelo = new javax.swing.JButton();
        botonPosponerVuelo = new javax.swing.JButton();
        espacioDia = new javax.swing.JTextField();
        espacioMes = new javax.swing.JTextField();
        espacioAño = new javax.swing.JTextField();
        textoDia = new javax.swing.JLabel();
        textoMes = new javax.swing.JLabel();
        textoAño = new javax.swing.JLabel();
        textoFecha = new javax.swing.JLabel();
        botonPosponer = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        botonRegresar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonRegresar.setText("Regresar");
        botonRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRegresarActionPerformed(evt);
            }
        });

        espacioVuelo.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        espacioVuelo.setText("Vuelo ");

        espacioFechaSalida.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        espacioFechaSalida.setText("Fecha de Salida ");

        espacioEstadoVuelo.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        espacioEstadoVuelo.setText("Estado del Vuelo : ");

        botonIniciarVuelo.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonIniciarVuelo.setText("Iniciar Vuelo");
        botonIniciarVuelo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonIniciarVueloActionPerformed(evt);
            }
        });

        botonCancelarVuelo.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonCancelarVuelo.setText("Cancelar Vuelo");
        botonCancelarVuelo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCancelarVueloActionPerformed(evt);
            }
        });

        botonPosponerVuelo.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonPosponerVuelo.setText("Posponer Vuelo");
        botonPosponerVuelo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonPosponerVueloActionPerformed(evt);
            }
        });

        espacioDia.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        espacioMes.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        espacioAño.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        textoDia.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoDia.setText("Dia");

        textoMes.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoMes.setText("Mes");

        textoAño.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoAño.setText("Año     ");

        textoFecha.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoFecha.setText("Ingresa la nueva Fecha");

        botonPosponer.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonPosponer.setText("Posponer");
        botonPosponer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonPosponerActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(botonRegresar)
                .addGap(49, 49, 49))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(177, 177, 177)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(espacioEstadoVuelo)
                            .addComponent(espacioFechaSalida)
                            .addComponent(espacioVuelo)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(65, 65, 65)
                        .addComponent(botonIniciarVuelo)
                        .addGap(104, 104, 104)
                        .addComponent(botonCancelarVuelo)
                        .addGap(72, 72, 72)
                        .addComponent(botonPosponerVuelo))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(288, 288, 288)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(textoFecha)
                            .addComponent(botonPosponer)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(textoDia, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(textoMes, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(textoAño, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                    .addComponent(espacioDia, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(espacioMes, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(espacioAño))))))
                .addContainerGap(69, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(botonRegresar)
                .addGap(10, 10, 10)
                .addComponent(espacioVuelo)
                .addGap(18, 18, 18)
                .addComponent(espacioFechaSalida)
                .addGap(18, 18, 18)
                .addComponent(espacioEstadoVuelo)
                .addGap(75, 75, 75)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonIniciarVuelo)
                    .addComponent(botonCancelarVuelo)
                    .addComponent(botonPosponerVuelo))
                .addGap(41, 41, 41)
                .addComponent(textoFecha)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoDia)
                    .addComponent(textoMes)
                    .addComponent(textoAño))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(espacioDia, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioMes, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioAño, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addComponent(botonPosponer)
                .addContainerGap(85, Short.MAX_VALUE))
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
        limpiar();
    }//GEN-LAST:event_botonRegresarActionPerformed

    private void botonIniciarVueloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonIniciarVueloActionPerformed
        try {
            controladorVuelo.iniciarVuelo();
            escribirEstadoVuelo(controladorVuelo.getEstadoVuelo());
        } catch (ControlAeropuertoException | CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonIniciarVueloActionPerformed

    private void botonCancelarVueloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCancelarVueloActionPerformed
        try {
            controladorVuelo.cancelarVuelo();
            escribirEstadoVuelo(controladorVuelo.getEstadoVuelo());
        } catch (ControlAeropuertoException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonCancelarVueloActionPerformed

    private void botonPosponerVueloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonPosponerVueloActionPerformed
        mostrarOpcionesPosponer(true);
    }//GEN-LAST:event_botonPosponerVueloActionPerformed

    private void botonPosponerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonPosponerActionPerformed
        try {
            controladorFecha.revisarFechaValida(espacioDia.getText(), espacioMes.getText(), espacioAño.getText());
            escribirFecha(controladorVuelo.getFechaVuelo());
            escribirEstadoVuelo(controladorVuelo.getEstadoVuelo());
            limpiar();
        } catch (ControlAeropuertoException | CreacionDeElementoException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonPosponerActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonCancelarVuelo;
    private javax.swing.JButton botonIniciarVuelo;
    private javax.swing.JButton botonPosponer;
    private javax.swing.JButton botonPosponerVuelo;
    private javax.swing.JButton botonRegresar;
    private javax.swing.JTextField espacioAño;
    private javax.swing.JTextField espacioDia;
    private javax.swing.JLabel espacioEstadoVuelo;
    private javax.swing.JLabel espacioFechaSalida;
    private javax.swing.JTextField espacioMes;
    private javax.swing.JLabel espacioVuelo;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel textoAño;
    private javax.swing.JLabel textoDia;
    private javax.swing.JLabel textoFecha;
    private javax.swing.JLabel textoMes;
    // End of variables declaration//GEN-END:variables
    
    public void escribirVuelo(String vuelo) {
        espacioVuelo.setText("Vuelo "+vuelo);
    }
    
    public void escribirFecha(String fecha) {
        espacioFechaSalida.setText("Fecha de salida : "+fecha);
    }
    
    public void escribirEstadoVuelo(String estado) {
        espacioEstadoVuelo.setText("Estado del Vuelo : "+estado);
    }
    
    public void mostrarOpcionesPosponer(boolean mostrar) {
        textoFecha.setVisible(mostrar);
        textoDia.setVisible(mostrar);
        textoMes.setVisible(mostrar);
        textoAño.setVisible(mostrar);
        espacioDia.setVisible(mostrar);
        espacioMes.setVisible(mostrar);
        espacioAño.setVisible(mostrar);
        botonPosponer.setVisible(mostrar);
    }
    
    private void cambiarVentana(JFrame ventana) {
        this.setVisible(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
}
