/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Pasajero;

import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import java.awt.GridLayout;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class EleccionDeAsiento extends javax.swing.JFrame {
    
    private final OpcionesDePasajero opcionesPasajero;
    private ControladorEleccionDeAsiento controladorAsientos;
    
    public EleccionDeAsiento(OpcionesDePasajero opcionesPasajero) {
        initComponents();
        this.opcionesPasajero = opcionesPasajero;
    }
    
    public void setControladorAsientos(ControladorEleccionDeAsiento controladorAsientos) {
        this.controladorAsientos = controladorAsientos;
    }
    
    public void limpiarPanel() {
        fondoLugares.removeAll();
        fondoLugares.repaint();
        fondoLugares.revalidate();
    }
    
    public void setTamaño(int filas, int columnas) {
        fondoLugares.setLayout(new GridLayout(filas, columnas));
    }
    
    public void agregarAFondo(JComponent componente) {
        fondoLugares.add(componente);
        fondoLugares.revalidate();
        fondoLugares.repaint();
    }
    
    public void mostrarBotonOpciones(boolean mostrar) {
        botonAsientosRecomendados.setVisible(mostrar);
    }
    
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoEleccionAsiento = new javax.swing.JPanel();
        textoTitulo = new javax.swing.JLabel();
        botonAsientosRecomendados = new javax.swing.JButton();
        botonCancelarCompra = new javax.swing.JButton();
        scrollPaneLugares = new javax.swing.JScrollPane();
        fondoLugares = new javax.swing.JPanel();
        botonConfirmar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        textoTitulo.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoTitulo.setText("Elige el/los asientos");

        botonAsientosRecomendados.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonAsientosRecomendados.setText("Elegir Asientos \nRecomendados");

        botonCancelarCompra.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonCancelarCompra.setText("Cancelar Compra");
        botonCancelarCompra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCancelarCompraActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout fondoLugaresLayout = new javax.swing.GroupLayout(fondoLugares);
        fondoLugares.setLayout(fondoLugaresLayout);
        fondoLugaresLayout.setHorizontalGroup(
            fondoLugaresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 873, Short.MAX_VALUE)
        );
        fondoLugaresLayout.setVerticalGroup(
            fondoLugaresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 652, Short.MAX_VALUE)
        );

        scrollPaneLugares.setViewportView(fondoLugares);

        botonConfirmar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonConfirmar.setText("Confirmar");
        botonConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonConfirmarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout fondoEleccionAsientoLayout = new javax.swing.GroupLayout(fondoEleccionAsiento);
        fondoEleccionAsiento.setLayout(fondoEleccionAsientoLayout);
        fondoEleccionAsientoLayout.setHorizontalGroup(
            fondoEleccionAsientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoEleccionAsientoLayout.createSequentialGroup()
                .addGroup(fondoEleccionAsientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(fondoEleccionAsientoLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(textoTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(223, 223, 223))
                    .addGroup(fondoEleccionAsientoLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(scrollPaneLugares, javax.swing.GroupLayout.PREFERRED_SIZE, 875, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(fondoEleccionAsientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(botonAsientosRecomendados, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(botonCancelarCompra, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
            .addGroup(fondoEleccionAsientoLayout.createSequentialGroup()
                .addGap(530, 530, 530)
                .addComponent(botonConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        fondoEleccionAsientoLayout.setVerticalGroup(
            fondoEleccionAsientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoEleccionAsientoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(fondoEleccionAsientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonCancelarCompra)
                    .addComponent(textoTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(fondoEleccionAsientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(fondoEleccionAsientoLayout.createSequentialGroup()
                        .addGap(313, 313, 313)
                        .addComponent(botonAsientosRecomendados))
                    .addGroup(fondoEleccionAsientoLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(scrollPaneLugares, javax.swing.GroupLayout.PREFERRED_SIZE, 654, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(botonConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoEleccionAsiento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoEleccionAsiento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonConfirmarActionPerformed
        try {
            controladorAsientos.crearReservacion();
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonConfirmarActionPerformed

    private void botonCancelarCompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCancelarCompraActionPerformed
        try {
            controladorAsientos.volverAMenuPasajero();
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonCancelarCompraActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonAsientosRecomendados;
    private javax.swing.JButton botonCancelarCompra;
    private javax.swing.JButton botonConfirmar;
    private javax.swing.JPanel fondoEleccionAsiento;
    private javax.swing.JPanel fondoLugares;
    private javax.swing.JScrollPane scrollPaneLugares;
    private javax.swing.JLabel textoTitulo;
    // End of variables declaration//GEN-END:variables
    
    public void volverMenuPasajero() {
        cambiarVentana(opcionesPasajero);
    }
    
    private void cambiarVentana(JFrame ventana) {
        this.setVisible(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
}
