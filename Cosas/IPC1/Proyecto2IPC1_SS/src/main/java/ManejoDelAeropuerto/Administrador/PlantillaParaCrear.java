/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ManejoDelAeropuerto.Administrador;

import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ManejoDelAeropuerto.OpcionesUsuarioAeropuerto;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionAdministrador;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionAvion;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionDeAerolinea;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionDeAeropuerto;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionDistancia;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionGerente;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionOperador;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionPasaporte;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionReservacion;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionTarjeta;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionVuelo;
import ManejoDelAeropuerto.VerificacionAlCrear.Verificadores;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificadoresPersonalAeropuerto;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class PlantillaParaCrear extends javax.swing.JFrame {
    
    private final OpcionesUsuarioAeropuerto opcionesUsuario;
    private final VerificacionDeAeropuerto verificarAeropuerto;
    private final VerificacionDeAerolinea verificarAerolinea;
    private final VerificacionAvion verificarAvion;
    private final VerificacionDistancia verificarDistancia;
    private final VerificacionVuelo verificarVuelo;
    private final VerificacionPasaporte verificarPasaporte;
    private final VerificacionTarjeta verificarTarjeta;
    private final VerificacionReservacion verificarReservacion;
    private final VerificacionAdministrador verificarAdministrador;
    private final VerificacionGerente verificarGerente;
    private final VerificacionOperador verificarOperador;
    
    public PlantillaParaCrear(OpcionesUsuarioAeropuerto opcionesUsuario, Verificadores verificadores, VerificadoresPersonalAeropuerto verificadoresPersonal) {
        initComponents();
        this.opcionesUsuario = opcionesUsuario;
        this.verificarAeropuerto = verificadores.getVerificarAeropuerto();
        this.verificarAerolinea = verificadores.getVerificarAerolinea();
        this.verificarAvion = verificadores.getVerificarAvion();
        this.verificarDistancia = verificadores.getVerificarDistancia();
        this.verificarVuelo = verificadores.getVerificarVuelo();
        this.verificarPasaporte = verificadores.getVerificarPasaporte();
        this.verificarTarjeta = verificadores.getVerificarTarjeta();
        this.verificarReservacion = verificadores.getVerificarReservacion();
        this.verificarAdministrador = verificadoresPersonal.getVerificarAdministrador();
        this.verificarGerente = verificadoresPersonal.getVerificarGerente();
        this.verificarOperador = verificadoresPersonal.getVerificarOperador();
    }
    
    private void limpiar() {
        jTextField1.setText("");
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
        jTextField5.setText("");
        jTextField6.setText("");
        jTextField7.setText("");
        jTextField8.setText("");
        jTextField9.setText("");
        jTextField10.setText("");
        jTextField11.setText("");
        jTextField12.setText("");
    }
    
    public void regresar() {
        cambiarVentana(opcionesUsuario);
        limpiar();
        JOptionPane.showMessageDialog(null, "Cambios guardados correctamente");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        titulo = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        botonRegresar = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jTextField7 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jTextField8 = new javax.swing.JTextField();
        jTextField9 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jTextField10 = new javax.swing.JTextField();
        jTextField11 = new javax.swing.JTextField();
        boton1 = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        jTextField12 = new javax.swing.JTextField();
        boton2 = new javax.swing.JButton();
        boton3 = new javax.swing.JButton();
        boton4 = new javax.swing.JButton();
        boton5 = new javax.swing.JButton();
        boton6 = new javax.swing.JButton();
        boton7 = new javax.swing.JButton();
        boton8 = new javax.swing.JButton();
        boton9 = new javax.swing.JButton();
        boton10 = new javax.swing.JButton();
        boton11 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        titulo.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        titulo.setText("Asigna los valores a ");

        jLabel1.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel1.setText("Espacio 1");

        botonRegresar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonRegresar.setText("Regresar");
        botonRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRegresarActionPerformed(evt);
            }
        });

        jTextField1.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel2.setText("Espacio 1");

        jTextField2.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel3.setText("Espacio 1");

        jTextField3.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel4.setText("Espacio 1");

        jLabel5.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel5.setText("Espacio 1");

        jTextField4.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        jTextField5.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        jLabel6.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel6.setText("Espacio 1");

        jLabel7.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel7.setText("Espacio 1");

        jTextField6.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        jTextField7.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        jLabel8.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel8.setText("Espacio 1");

        jLabel9.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel9.setText("Espacio 1");

        jTextField8.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        jTextField9.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel10.setText("Espacio 1");

        jLabel11.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel11.setText("Espacio 1");

        jTextField10.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        jTextField11.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        boton1.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        boton1.setText("Crear");
        boton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                boton1ActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel12.setText("Espacio 1");

        jTextField12.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N

        boton2.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        boton2.setText("Crear");
        boton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                boton2ActionPerformed(evt);
            }
        });

        boton3.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        boton3.setText("Crear");
        boton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                boton3ActionPerformed(evt);
            }
        });

        boton4.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        boton4.setText("Crear");
        boton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                boton4ActionPerformed(evt);
            }
        });

        boton5.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        boton5.setText("Crear");
        boton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                boton5ActionPerformed(evt);
            }
        });

        boton6.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        boton6.setText("Crear");
        boton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                boton6ActionPerformed(evt);
            }
        });

        boton7.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        boton7.setText("Crear");
        boton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                boton7ActionPerformed(evt);
            }
        });

        boton8.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        boton8.setText("Crear");
        boton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                boton8ActionPerformed(evt);
            }
        });

        boton9.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        boton9.setText("Crear");
        boton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                boton9ActionPerformed(evt);
            }
        });

        boton10.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        boton10.setText("Crear");
        boton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                boton10ActionPerformed(evt);
            }
        });

        boton11.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        boton11.setText("Crear");
        boton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                boton11ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(titulo)
                                .addGap(100, 100, 100)
                                .addComponent(botonRegresar))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3)
                                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5)
                                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7)
                                    .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel9)
                                    .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel11)
                                    .addComponent(jTextField11, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(65, 65, 65)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel4)
                                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6)
                                    .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel8)
                                    .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel10)
                                    .addComponent(jTextField10, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel12)
                                    .addComponent(jTextField12, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(327, 327, 327)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(boton2)
                            .addComponent(boton1)
                            .addComponent(boton3)
                            .addComponent(boton4)
                            .addComponent(boton5)
                            .addComponent(boton6)
                            .addComponent(boton7)
                            .addComponent(boton8)
                            .addComponent(boton9)
                            .addComponent(boton10)
                            .addComponent(boton11))))
                .addContainerGap(82, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(titulo))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(boton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(boton2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(boton3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(boton4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(boton5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(boton6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(boton7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(boton8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(boton9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(boton10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(boton11)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 630, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonRegresarActionPerformed
        cambiarVentana(opcionesUsuario);
        limpiar();
    }//GEN-LAST:event_botonRegresarActionPerformed

    private void boton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton1ActionPerformed
        try {
            verificarAeropuerto.verificarAeropuerto(jTextField1.getText(), jTextField2.getText(), jTextField3.getText());
            regresar();
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_boton1ActionPerformed

    private void boton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton2ActionPerformed
        try {
            verificarAerolinea.verificarAerolinea(jTextField1.getText(), jTextField2.getText());
            regresar();
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_boton2ActionPerformed

    private void boton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton3ActionPerformed
        try {
            verificarAvion.verificarAvion(jTextField1.getText(), jTextField2.getText(), jTextField3.getText(), jTextField4.getText(), jTextField5.getText(), jTextField6.getText());
            regresar();
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_boton3ActionPerformed

    private void boton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton4ActionPerformed
        try {
            verificarDistancia.verificarDistancia(jTextField1.getText(), jTextField2.getText(), jTextField3.getText());
            regresar();
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_boton4ActionPerformed

    private void boton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton5ActionPerformed
        try {
            verificarVuelo.verificarVuelo(jTextField1.getText(), jTextField2.getText(), jTextField3.getText(), jTextField4.getText(), jTextField5.getText(), jTextField6.getText());
            regresar();
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_boton5ActionPerformed

    private void boton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton6ActionPerformed
        try {
            verificarPasaporte.verificarPasaporte(jTextField1.getText(), jTextField2.getText(), jTextField3.getText(), jTextField4.getText(), jTextField5.getText(), jTextField6.getText(), jTextField7.getText(), jTextField8.getText(), jTextField9.getText(), jTextField10.getText(), jTextField11.getText(), jTextField12.getText());
            regresar();
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_boton6ActionPerformed

    private void boton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton7ActionPerformed
        try {
            verificarTarjeta.verificarTarjeta(jTextField1.getText(), jTextField2.getText(), jTextField3.getText(), jTextField4.getText());
            regresar();
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_boton7ActionPerformed

    private void boton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton8ActionPerformed
        try {
            verificarReservacion.verificarReservacion(jTextField1.getText(), jTextField2.getText(), jTextField3.getText(), jTextField4.getText());
            regresar();
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_boton8ActionPerformed

    private void boton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton9ActionPerformed
        try {
            verificarAdministrador.verificarAdministrador(jTextField1.getText(), jTextField2.getText());
            regresar();
        } catch (CreacionDeElementoException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_boton9ActionPerformed

    private void boton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton10ActionPerformed
        try {
            verificarGerente.verificarGerente(jTextField1.getText(), jTextField2.getText(), jTextField3.getText());
            regresar();
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_boton10ActionPerformed

    private void boton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton11ActionPerformed
        try {
            verificarOperador.verificarOperador(jTextField1.getText(), jTextField2.getText(), jTextField3.getText(), jTextField4.getText());
            regresar();
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_boton11ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton boton1;
    private javax.swing.JButton boton10;
    private javax.swing.JButton boton11;
    private javax.swing.JButton boton2;
    private javax.swing.JButton boton3;
    private javax.swing.JButton boton4;
    private javax.swing.JButton boton5;
    private javax.swing.JButton boton6;
    private javax.swing.JButton boton7;
    private javax.swing.JButton boton8;
    private javax.swing.JButton boton9;
    private javax.swing.JButton botonRegresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField10;
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField jTextField12;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JTextField jTextField9;
    private javax.swing.JLabel titulo;
    // End of variables declaration//GEN-END:variables
    
    public void prepararParaAeropuerto() {
        ocultarTodosLosBotones();
        boton1.setVisible(true);
        jLabel3.setVisible(true);
        jLabel4.setVisible(false);
        jTextField3.setVisible(true);
        jTextField4.setVisible(false);
        ocultarDesde5();
        titulo.setText("Asigna los valores al Aeropuerto");
        jLabel1.setText("Nombre del Aeropuerto");
        jLabel2.setText("Ciudad donde estara");
        jLabel3.setText("Pais en donde estara");
    }
    
    public void prepararParaAerolinea() {
        ocultarTodosLosBotones();
        boton2.setVisible(true);
        jLabel3.setVisible(false);
        jLabel4.setVisible(false);
        jTextField3.setVisible(false);
        jTextField4.setVisible(false);
        ocultarDesde5();
        titulo.setText("Asigna los valores a la Aerolinea");
        jLabel1.setText("Nombre del Aeropuerto");
        jLabel2.setText("Nombre del Aerolinea");
    }
    
    public void prepararParaAvion() {
        ocultarTodosLosBotones();
        boton3.setVisible(true);
        jLabel3.setVisible(true);
        jLabel4.setVisible(true);
        jLabel5.setVisible(true);
        jLabel6.setVisible(true);
        jTextField3.setVisible(true);
        jTextField4.setVisible(true);
        jTextField5.setVisible(true);
        jTextField6.setVisible(true);
        ocultarDesde7();
        titulo.setText("Asigna los valores a la Aerolinea");
        jLabel1.setText("Nombre de la aerolinea");
        jLabel2.setText("Nombre del aeropuerto actual");
        jLabel3.setText("Codigo Avion");
        jLabel4.setText("Capacidad pasjeros");
        jLabel5.setText("Capacidad Gasilina");
        jLabel6.setText("Consumo por Milla");
    }
    
    public void prepararParaDistancia() {
        ocultarTodosLosBotones();
        boton4.setVisible(true);
        jLabel3.setVisible(true);
        jLabel4.setVisible(false);
        jTextField3.setVisible(true);
        jTextField4.setVisible(false);
        ocultarDesde5();
        titulo.setText("Asigna los valores a la Distancia");
        jLabel1.setText("Nombre Aeropuerto Origen");
        jLabel2.setText("Nombre Aeropuerto Destino");
        jLabel3.setText("Cantidad de Millas");
    }
    
    public void prepararParaVuelo() {
        ocultarTodosLosBotones();
        boton5.setVisible(true);
        jLabel3.setVisible(true);
        jLabel4.setVisible(true);
        jLabel5.setVisible(true);
        jLabel6.setVisible(true);
        jTextField3.setVisible(true);
        jTextField4.setVisible(true);
        jTextField5.setVisible(true);
        jTextField6.setVisible(true);
        ocultarDesde7();
        titulo.setText("Asigna los valores para el Vuelo");
        jLabel1.setText("Codigo de Vuelo");
        jLabel2.setText("Codigo de Avion");
        jLabel3.setText("Nombre Aeropuerto Origen");
        jLabel4.setText("Nombre Aeropuerto Destino");
        jLabel5.setText("Precio Boleto");
        jLabel6.setText("FechaDeSallida");
    }
    
    public void prepararParaPasaporte() {
        ocultarTodosLosBotones();
        boton6.setVisible(true);
        jLabel3.setVisible(true);
        jLabel4.setVisible(true);
        jLabel5.setVisible(true);
        jLabel6.setVisible(true);
        jLabel7.setVisible(true);
        jLabel8.setVisible(true);
        jLabel9.setVisible(true);
        jLabel10.setVisible(true);
        jLabel11.setVisible(true);
        jLabel12.setVisible(true);
        jTextField3.setVisible(true);
        jTextField4.setVisible(true);
        jTextField5.setVisible(true);
        jTextField6.setVisible(true);
        jTextField7.setVisible(true);
        jTextField8.setVisible(true);
        jTextField9.setVisible(true);
        jTextField10.setVisible(true);
        jTextField11.setVisible(true);
        jTextField12.setVisible(true);
        titulo.setText("Asigna los valores del pasaporte");
        jLabel1.setText("Numero de Pasaporte");
        jLabel2.setText("Contraseña");
        jLabel3.setText("Fecha de Nacimiento");
        jLabel4.setText("Nacionalidad");
        jLabel5.setText("Estado Civil");
        jLabel6.setText("Nombre");
        jLabel7.setText("Apellidos");
        jLabel8.setText("Sexo");
        jLabel9.setText("Fecha de Vencimiento");
        jLabel10.setText("Fecha de Emision");
        jLabel11.setText("Pais Actual");
        jLabel12.setText("Millas Recorridas");
    }
    
    public void prepararParaTarjeta() {
        ocultarTodosLosBotones();
        boton7.setVisible(true);
        jLabel3.setVisible(true);
        jLabel4.setVisible(true);
        jTextField3.setVisible(true);
        jTextField4.setVisible(true);
        ocultarDesde5();
        titulo.setText("Asigna los valore de la tarjeta");
        jLabel1.setText("Numero de Tarjeta");
        jLabel2.setText("Numero de Pasaporte");
        jLabel3.setText("Dinero Actual");
        jLabel4.setText("Codigo CVC");
    }
    
    public void prepararParaReservacion() {
        ocultarTodosLosBotones();
        boton8.setVisible(true);
        jLabel3.setVisible(true);
        jLabel4.setVisible(true);
        jLabel5.setVisible(true);
        jLabel6.setVisible(false);
        jTextField3.setVisible(true);
        jTextField4.setVisible(true);
        jTextField5.setVisible(true);
        jTextField6.setVisible(false);
        ocultarDesde7();
        titulo.setText("Asigna los valores de la Reservacion");
        jLabel1.setText("Numero de Pasaporte");
        jLabel2.setText("codigo de Vuelo");
        jLabel3.setText("Numero de Tarjeta");
        jLabel4.setText("Numero de Asiento");
    }
    
    public void prepararParaAdministrador() {
        ocultarTodosLosBotones();
        boton9.setVisible(true);
        jLabel3.setVisible(false);
        jLabel4.setVisible(false);
        jTextField3.setVisible(false);
        jTextField4.setVisible(false);
        ocultarDesde5();
        titulo.setText("Asigna los valore para el nuevo Administrador");
        jLabel1.setText("Nombre del Administrador");
        jLabel2.setText("Contraseña");
    }
    
    public void prepararParaGerente() {
        ocultarTodosLosBotones();
        boton10.setVisible(true);
        jLabel3.setVisible(true);
        jLabel4.setVisible(false);
        jTextField3.setVisible(true);
        jTextField4.setVisible(false);
        ocultarDesde5();
        titulo.setText("Asigna los valores para el nuevo Gerente");
        jLabel1.setText("Nombre del Gerente");
        jLabel2.setText("Contraseña");
        jLabel3.setText("Aerolinea con la que trabaja");
    }
    
    public void prepararParaOperador() {
        ocultarTodosLosBotones();
        boton11.setVisible(true);
        jLabel3.setVisible(true);
        jLabel4.setVisible(true);
        jLabel5.setVisible(false);
        jLabel6.setVisible(false);
        jTextField3.setVisible(true);
        jTextField4.setVisible(true);
        jTextField5.setVisible(false);
        jTextField6.setVisible(false);
        ocultarDesde7();
        titulo.setText("Asigna los valores para el nuevo Operador");
        jLabel1.setText("Nombre del operador");
        jLabel2.setText("Contraseña");
        jLabel3.setText("Aerolinea con la que trabaja");
        jLabel4.setText("Aeropuerto en el que trabaja");
    }
    
    public void ocultarDesde5() {
        jLabel5.setVisible(false);
        jLabel6.setVisible(false);
        jTextField5.setVisible(false);
        jTextField6.setVisible(false);
        ocultarDesde7();
    }
    
    private void ocultarDesde7() {
        jLabel7.setVisible(false);
        jLabel8.setVisible(false);
        jLabel9.setVisible(false);
        jLabel10.setVisible(false);
        jLabel11.setVisible(false);
        jLabel12.setVisible(false);
        jTextField7.setVisible(false);
        jTextField8.setVisible(false);
        jTextField9.setVisible(false);
        jTextField10.setVisible(false);
        jTextField11.setVisible(false);
        jTextField12.setVisible(false);
    }
    
    private void ocultarTodosLosBotones() {
        boton1.setVisible(false);
        boton2.setVisible(false);
        boton3.setVisible(false);
        boton4.setVisible(false);
        boton5.setVisible(false);
        boton6.setVisible(false);
        boton7.setVisible(false);
        boton8.setVisible(false);
        boton9.setVisible(false);
        boton10.setVisible(false);
        boton11.setVisible(false);
    }
    
    private void cambiarVentana(JFrame ventana) {
        this.setVisible(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
}
