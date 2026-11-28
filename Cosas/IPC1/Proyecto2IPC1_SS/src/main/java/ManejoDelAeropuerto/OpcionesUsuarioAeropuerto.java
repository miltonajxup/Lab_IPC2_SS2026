/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ManejoDelAeropuerto;

import AeroBalamDevs.FechaDelPrograma;
import EleccionesDeUsuarios.OpcionesDeAeropuerto;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ManejoDelAeropuerto.Administrador.OpcionesDeEdicion;
import ManejoDelAeropuerto.Administrador.OpcionesParaCrear;
import ManejoDelAeropuerto.Administrador.PlantillaParaCrear;
import ManejoDelAeropuerto.Administrador.VentanaCargarArchivos;
import ManejoDelAeropuerto.EfectosDeOpciones.ControladorVisualizadorAviones;
import ManejoDelAeropuerto.EfectosDeOpciones.OpcionesControlVuelo;
import ManejoDelAeropuerto.Gerente.DecicionReportes;
import ManejoDelAeropuerto.Secundarios.VentanaAgregarAeropuerto;
import ManejoDelAeropuerto.Secundarios.VentanaModificarFecha;
import ManejoDelAeropuerto.Secundarios.VentanaRenovarPasaporte;
import ManejoDelAeropuerto.Usuarios.PersonalAeropuerto;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class OpcionesUsuarioAeropuerto extends javax.swing.JFrame {
    
    private final OpcionesDeAeropuerto opcionesDeAeropuerto;
    private final FechaDelPrograma fechaPrograma;
    private VentanaDeOpciones ventanaOpciones;
    private OpcionesControlVuelo controlDeVuelo;
    private ControladorVisualizadorAviones controlVentanaAsientos;
    private OpcionesParaCrear opcionesCrear;
    private VentanaCargarArchivos ventanaArchivos;
    private OpcionesDeEdicion opcionesEdicion;
    private VentanaRenovarPasaporte renovarPasaporte;
    private VentanaAgregarAeropuerto ventanaAgregar;
    private VentanaModificarFecha modificarFecha;
    private PlantillaParaCrear plantillaCrear;
    private DecicionReportes decicionReportes;
    private PersonalAeropuerto personal;
    
    public OpcionesUsuarioAeropuerto(OpcionesDeAeropuerto opcionesDeAeropuerto, FechaDelPrograma fechaPrograma) {
        initComponents();
        this.opcionesDeAeropuerto = opcionesDeAeropuerto;
        this.fechaPrograma = fechaPrograma;
        escribirFecha();
    }
    
    public void setVentanaOpciones(VentanaDeOpciones ventanaOpciones) {
        this.ventanaOpciones = ventanaOpciones;
    }

    public void setControlDeVuelo(OpcionesControlVuelo controlDeVuelo) {
        this.controlDeVuelo = controlDeVuelo;
    }
    
    public void setControlVentanaAsientos(ControladorVisualizadorAviones controlVentanaAsientos) {
        this.controlVentanaAsientos = controlVentanaAsientos;
    }
    
    public void setOpcionesCrear(OpcionesParaCrear opcionesCrear) {
        this.opcionesCrear = opcionesCrear;
    }
    
    public void setVentanaArchivos(VentanaCargarArchivos ventanaArchivos) {
        this.ventanaArchivos = ventanaArchivos;
    }
    
    public void setOpcionesEdicion(OpcionesDeEdicion opcionesEdicion) {
        this.opcionesEdicion = opcionesEdicion;
    }
    
    public void setRenovarPasaporte(VentanaRenovarPasaporte renovarPasaporte) {
        this.renovarPasaporte = renovarPasaporte;
    }
    
    public void setAgregarAeropuerto(VentanaAgregarAeropuerto ventanaAgregar) {
        this.ventanaAgregar = ventanaAgregar;
    }
    
    public void setModificarFecha(VentanaModificarFecha modificarFecha) {
        this.modificarFecha = modificarFecha;
    }
    
    public void setPlantillaCrear(PlantillaParaCrear plantillaParaCrear) {
        this.plantillaCrear = plantillaParaCrear;
    }

    public void setDecicionReportes(DecicionReportes decicionReportes) {
        this.decicionReportes = decicionReportes;
    }
    
    
    
    public void setPersonal(PersonalAeropuerto personal) {
        this.personal = personal;
    }
    
    public void escribirFecha() {
        espacioFecha.setText("Fecha : "+fechaPrograma.getFecha());
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        botonVerAsientos = new javax.swing.JButton();
        botonOperarVuelo = new javax.swing.JButton();
        botonVerReportes = new javax.swing.JButton();
        botonCrear = new javax.swing.JButton();
        botonModificarAviones = new javax.swing.JButton();
        botonRegresar = new javax.swing.JButton();
        botonModificarFecha = new javax.swing.JButton();
        botonCargarArchivos = new javax.swing.JButton();
        botonRenovarPasaporte = new javax.swing.JButton();
        botonAgregarAerolinea = new javax.swing.JButton();
        botonVerContraseñas = new javax.swing.JButton();
        botonProgramarVuelo = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        espacioFecha = new javax.swing.JLabel();
        botonAvanzarDia = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        botonVerAsientos.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonVerAsientos.setText("Observar Distribucion De Asientos");
        botonVerAsientos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonVerAsientosActionPerformed(evt);
            }
        });

        botonOperarVuelo.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonOperarVuelo.setText("Operar Vuelo");
        botonOperarVuelo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonOperarVueloActionPerformed(evt);
            }
        });

        botonVerReportes.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonVerReportes.setText("Ver Reportes");
        botonVerReportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonVerReportesActionPerformed(evt);
            }
        });

        botonCrear.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCrear.setText("Crear");
        botonCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCrearActionPerformed(evt);
            }
        });

        botonModificarAviones.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonModificarAviones.setText("Modificar Aviones");
        botonModificarAviones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonModificarAvionesActionPerformed(evt);
            }
        });

        botonRegresar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonRegresar.setText("Regresar");
        botonRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRegresarActionPerformed(evt);
            }
        });

        botonModificarFecha.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonModificarFecha.setText("Modificar Fecha");
        botonModificarFecha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonModificarFechaActionPerformed(evt);
            }
        });

        botonCargarArchivos.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCargarArchivos.setText("Cargar Archivos");
        botonCargarArchivos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCargarArchivosActionPerformed(evt);
            }
        });

        botonRenovarPasaporte.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonRenovarPasaporte.setText("Renovar Pasaporte");
        botonRenovarPasaporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRenovarPasaporteActionPerformed(evt);
            }
        });

        botonAgregarAerolinea.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonAgregarAerolinea.setText("Agregar Aerolinea a Aeropuerto");
        botonAgregarAerolinea.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAgregarAerolineaActionPerformed(evt);
            }
        });

        botonVerContraseñas.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonVerContraseñas.setText("Ver las contraseñas");
        botonVerContraseñas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonVerContraseñasActionPerformed(evt);
            }
        });

        botonProgramarVuelo.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonProgramarVuelo.setText("Programar Vuelo");
        botonProgramarVuelo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonProgramarVueloActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 26, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 48, Short.MAX_VALUE)
        );

        espacioFecha.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        espacioFecha.setText("Fecha dd/mm/aa");

        botonAvanzarDia.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonAvanzarDia.setText("Avanzar Dia");
        botonAvanzarDia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAvanzarDiaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(botonAvanzarDia)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(espacioFecha)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(215, 215, 215)
                .addComponent(botonRegresar)
                .addGap(27, 27, 27))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(158, 158, 158)
                        .addComponent(botonAgregarAerolinea))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(145, 145, 145)
                        .addComponent(botonVerAsientos))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(216, 216, 216)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(botonRenovarPasaporte, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(botonCargarArchivos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(botonModificarAviones, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(botonCrear, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(botonVerReportes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(botonProgramarVuelo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(botonOperarVuelo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(217, 217, 217)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(botonVerContraseñas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(botonModificarFecha, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(botonRegresar)
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(botonAvanzarDia)
                            .addComponent(espacioFecha))))
                .addGap(18, 18, 18)
                .addComponent(botonModificarFecha)
                .addGap(18, 18, 18)
                .addComponent(botonVerContraseñas)
                .addGap(18, 18, 18)
                .addComponent(botonAgregarAerolinea)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(botonRenovarPasaporte)
                .addGap(18, 18, 18)
                .addComponent(botonCargarArchivos)
                .addGap(18, 18, 18)
                .addComponent(botonModificarAviones)
                .addGap(18, 18, 18)
                .addComponent(botonCrear)
                .addGap(18, 18, 18)
                .addComponent(botonVerReportes)
                .addGap(18, 18, 18)
                .addComponent(botonProgramarVuelo)
                .addGap(18, 18, 18)
                .addComponent(botonOperarVuelo)
                .addGap(18, 18, 18)
                .addComponent(botonVerAsientos)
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
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonRegresarActionPerformed
        cambiarVentana(opcionesDeAeropuerto);
    }//GEN-LAST:event_botonRegresarActionPerformed

    private void botonOperarVueloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonOperarVueloActionPerformed
        try {
            ventanaOpciones.limpiarPanel();
            controlDeVuelo.filtarVuelo(personal);
            cambiarVentana(ventanaOpciones);
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonOperarVueloActionPerformed

    private void botonVerAsientosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonVerAsientosActionPerformed
        try {
            ventanaOpciones.limpiarPanel();
            controlVentanaAsientos.filtrarAvion(personal);
            cambiarVentana(ventanaOpciones);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonVerAsientosActionPerformed

    private void botonVerReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonVerReportesActionPerformed
        try {
            decicionReportes.decidirRerporte(personal);
            this.setVisible(false);
        } catch (BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonVerReportesActionPerformed

    private void botonCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCrearActionPerformed
        cambiarVentana(opcionesCrear);
    }//GEN-LAST:event_botonCrearActionPerformed

    private void botonModificarAvionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonModificarAvionesActionPerformed
        try {
            ventanaOpciones.limpiarPanel();
            opcionesEdicion.colocarOpciones();
            cambiarVentana(ventanaOpciones);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonModificarAvionesActionPerformed

    private void botonCargarArchivosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCargarArchivosActionPerformed
        cambiarVentana(ventanaArchivos);
    }//GEN-LAST:event_botonCargarArchivosActionPerformed

    private void botonRenovarPasaporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonRenovarPasaporteActionPerformed
        cambiarVentana(renovarPasaporte);
    }//GEN-LAST:event_botonRenovarPasaporteActionPerformed

    private void botonAgregarAerolineaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAgregarAerolineaActionPerformed
        cambiarVentana(ventanaAgregar);
    }//GEN-LAST:event_botonAgregarAerolineaActionPerformed

    private void botonModificarFechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonModificarFechaActionPerformed
        cambiarVentana(modificarFecha);
    }//GEN-LAST:event_botonModificarFechaActionPerformed

    private void botonProgramarVueloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonProgramarVueloActionPerformed
        plantillaCrear.prepararParaVuelo();
        cambiarVentana(plantillaCrear);
    }//GEN-LAST:event_botonProgramarVueloActionPerformed

    private void botonAvanzarDiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAvanzarDiaActionPerformed
        fechaPrograma.modificarDia(1);
        escribirFecha();
        opcionesDeAeropuerto.escribirFecha();
    }//GEN-LAST:event_botonAvanzarDiaActionPerformed

    private void botonVerContraseñasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonVerContraseñasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_botonVerContraseñasActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonAgregarAerolinea;
    private javax.swing.JButton botonAvanzarDia;
    private javax.swing.JButton botonCargarArchivos;
    private javax.swing.JButton botonCrear;
    private javax.swing.JButton botonModificarAviones;
    private javax.swing.JButton botonModificarFecha;
    private javax.swing.JButton botonOperarVuelo;
    private javax.swing.JButton botonProgramarVuelo;
    private javax.swing.JButton botonRegresar;
    private javax.swing.JButton botonRenovarPasaporte;
    private javax.swing.JButton botonVerAsientos;
    private javax.swing.JButton botonVerContraseñas;
    private javax.swing.JButton botonVerReportes;
    private javax.swing.JLabel espacioFecha;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
    
    public void botonesOperador() {
        botonProgramarVuelo.setVisible(false);
        botonModificarFecha.setVisible(false);
        botonVerContraseñas.setVisible(false);
        botonAgregarAerolinea.setVisible(false);
        botonRenovarPasaporte.setVisible(false);
        botonCargarArchivos.setVisible(false);
        botonModificarAviones.setVisible(false);
        botonCrear.setVisible(false);
        botonVerReportes.setVisible(false);
    }
    
    public void botonesGerente() {
        botonModificarFecha.setVisible(false);
        botonVerContraseñas.setVisible(false);
        botonAgregarAerolinea.setVisible(false);
        botonRenovarPasaporte.setVisible(false);
        botonCargarArchivos.setVisible(false);
        botonModificarAviones.setVisible(false);
        botonCrear.setVisible(false);
        botonVerReportes.setVisible(true);
        botonProgramarVuelo.setVisible(true);
    }
    
    public void botonesAdmin() {
        botonModificarFecha.setVisible(true);
        botonVerContraseñas.setVisible(false);
        botonAgregarAerolinea.setVisible(true);
        botonRenovarPasaporte.setVisible(true);
        botonCargarArchivos.setVisible(true);
        botonModificarAviones.setVisible(true);
        botonCrear.setVisible(true);
        botonVerReportes.setVisible(true);
        botonProgramarVuelo.setVisible(true);
    }
    
    private void cambiarVentana(JFrame ventana) {
        this.setVisible(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
}
