
package MySpaceColony;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import Exceptions.CantidadException;
import Exceptions.ColoniaException;
import Exceptions.CreditosException;
import VentanasDeOpciones.Animales.OpcionesComidasAutomaticas;
import VentanasDeOpciones.CrianzaAnimales.OpcionesComprarAnimales;
import VentanasDeOpciones.CrianzaAnimales.OpcionesVentaProductosAnimales;
import VentanasDeOpciones.OpcionesDeVentana;
import VentanasDeOpciones.Plantas.OpcionesComprarArticuloTienda;
import VentanasDeOpciones.Plantas.OpcionesDeCompraPlantas;
import VentanasDeOpciones.Plantas.OpcionesDeVentaPlantas;
import VentanasDeOpciones.VentanaDeOpciones;
import javax.swing.JOptionPane;

public class PanelTienda extends javax.swing.JPanel {
    
    private final VentanaMyColony ventana;
    private final ArreglosDeOpciones arreglos;
    private final GestorDeRecursos recursosPartida;
    private final VentanaDeOpciones ventanaOpciones;
    private OpcionesDeVentana agregarOpciones;
    private final int costoCeldaExtra;
    private final int precioExtractor;
    
    public PanelTienda(VentanaMyColony ventana, VentanaDeOpciones ventanaOpciones, ArreglosDeOpciones arreglos) {
        initComponents();
        this.ventana = ventana;
        this.ventanaOpciones = ventanaOpciones;
        this.arreglos = arreglos;
        recursosPartida = ventana.getGestorDeRecursos();
        costoCeldaExtra = 15;
        precioExtractor = 200;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        textoComprarCeldas = new javax.swing.JLabel();
        botonComprarCeldas = new javax.swing.JButton();
        textoComprarPlantas = new javax.swing.JLabel();
        botonComprarPlantas = new javax.swing.JButton();
        textoVenderPlantas = new javax.swing.JLabel();
        botonVenderPlantas = new javax.swing.JButton();
        textoComprarAbonos = new javax.swing.JLabel();
        botonComprarAbonos = new javax.swing.JButton();
        textoVenderProductosSubmarinos = new javax.swing.JLabel();
        botonVenderProductosSumbarinos = new javax.swing.JButton();
        textoComprarCrias = new javax.swing.JLabel();
        botonComprarCrias = new javax.swing.JButton();
        textoVentasAnimales = new javax.swing.JLabel();
        botonVentasAnimales = new javax.swing.JButton();
        textoComprarComidaAnimales = new javax.swing.JLabel();
        botonComprarComidaAnimales = new javax.swing.JButton();
        botonComprarExtractores = new javax.swing.JButton();

        textoComprarCeldas.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        textoComprarCeldas.setText("Comprar Celdas");

        botonComprarCeldas.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonComprarCeldas.setText("Compar Celda : 15 Creditos");
        botonComprarCeldas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComprarCeldasActionPerformed(evt);
            }
        });

        textoComprarPlantas.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        textoComprarPlantas.setText("Comprar Plantas");

        botonComprarPlantas.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonComprarPlantas.setText("Plantas Disponibles");
        botonComprarPlantas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComprarPlantasActionPerformed(evt);
            }
        });

        textoVenderPlantas.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        textoVenderPlantas.setText("Vender productos de Plantas");

        botonVenderPlantas.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonVenderPlantas.setText("Vender Articulos de Plantas");
        botonVenderPlantas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonVenderPlantasActionPerformed(evt);
            }
        });

        textoComprarAbonos.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        textoComprarAbonos.setText("Comprar Abonos");

        botonComprarAbonos.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonComprarAbonos.setText("Abonos Disponibles");
        botonComprarAbonos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComprarAbonosActionPerformed(evt);
            }
        });

        textoVenderProductosSubmarinos.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        textoVenderProductosSubmarinos.setText("Vender de 10 en 10 (1 credito por unidad)");

        botonVenderProductosSumbarinos.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonVenderProductosSumbarinos.setText("Vender Productos Submarinos");
        botonVenderProductosSumbarinos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonVenderProductosSumbarinosActionPerformed(evt);
            }
        });

        textoComprarCrias.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        textoComprarCrias.setText("Comprar Crias de Animales");

        botonComprarCrias.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonComprarCrias.setText("Crias Disponibles");
        botonComprarCrias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComprarCriasActionPerformed(evt);
            }
        });

        textoVentasAnimales.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        textoVentasAnimales.setText("Vender productos de Animales");

        botonVentasAnimales.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonVentasAnimales.setText("Vender Articulos de Animales");
        botonVentasAnimales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonVentasAnimalesActionPerformed(evt);
            }
        });

        textoComprarComidaAnimales.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        textoComprarComidaAnimales.setText("Comprar Comida Para Animales");

        botonComprarComidaAnimales.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonComprarComidaAnimales.setText("Comida Para Animales");
        botonComprarComidaAnimales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComprarComidaAnimalesActionPerformed(evt);
            }
        });

        botonComprarExtractores.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        botonComprarExtractores.setText("Comprar Extractores (200 creditos)");
        botonComprarExtractores.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComprarExtractoresActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(botonComprarCeldas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(textoComprarCeldas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(botonComprarAbonos, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(textoComprarAbonos, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(textoVenderPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonComprarPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(textoComprarPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonVenderPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, 349, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 68, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(textoVenderProductosSubmarinos, javax.swing.GroupLayout.PREFERRED_SIZE, 565, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(textoComprarCrias, javax.swing.GroupLayout.PREFERRED_SIZE, 407, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonComprarCrias, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(textoVentasAnimales, javax.swing.GroupLayout.PREFERRED_SIZE, 423, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonVentasAnimales, javax.swing.GroupLayout.PREFERRED_SIZE, 366, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(textoComprarComidaAnimales, javax.swing.GroupLayout.PREFERRED_SIZE, 454, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonComprarComidaAnimales, javax.swing.GroupLayout.PREFERRED_SIZE, 293, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(botonVenderProductosSumbarinos, javax.swing.GroupLayout.PREFERRED_SIZE, 373, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 237, Short.MAX_VALUE)
                        .addComponent(botonComprarExtractores)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoComprarCeldas)
                    .addComponent(textoVenderProductosSubmarinos))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonComprarCeldas, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonVenderProductosSumbarinos, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonComprarExtractores, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoComprarPlantas)
                    .addComponent(textoComprarCrias))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonComprarPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonComprarCrias, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoVenderPlantas)
                    .addComponent(textoVentasAnimales))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonVenderPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonVentasAnimales, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoComprarAbonos)
                    .addComponent(textoComprarComidaAnimales))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonComprarAbonos, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonComprarComidaAnimales, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(40, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void botonComprarCeldasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComprarCeldasActionPerformed
        try {
            recursosPartida.gastarCreditos(costoCeldaExtra);
            ventana.actualizarCreditos(recursosPartida.getCreditos());
            ventana.getGenerarColonia().añadirCelda(1);
            ventana.getReportes().actualizarCeldasCompradas();
        } catch (CreditosException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } catch (ColoniaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonComprarCeldasActionPerformed

    private void botonComprarPlantasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComprarPlantasActionPerformed
        agregarOpciones = new OpcionesDeCompraPlantas(ventana, arreglos, ventanaOpciones);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonComprarPlantasActionPerformed

    private void botonVenderPlantasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonVenderPlantasActionPerformed
        agregarOpciones = new OpcionesDeVentaPlantas(ventana, arreglos, ventanaOpciones);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonVenderPlantasActionPerformed

    private void botonComprarAbonosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComprarAbonosActionPerformed
        agregarOpciones = new OpcionesComprarArticuloTienda(ventana, arreglos, ventanaOpciones, true, false);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonComprarAbonosActionPerformed

    private void botonVenderProductosSumbarinosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonVenderProductosSumbarinosActionPerformed
        try {
            ventana.getValidarRecurso().puedeConsumirse(recursosPartida.getRecursosSubmarinos(), 10, "Recursos Submarinos");
            recursosPartida.actualizarRecursosSubmarinos(-10);
            recursosPartida.aumentarCreditos(10);
            ventana.getPanelRecursos().escribirCantidadResursosSub(recursosPartida.getRecursosSubmarinos());
            ventana.actualizarCreditos(recursosPartida.getCreditos());
            ventana.getReportes().actualizarCreditosGenerados(10);
        } catch (CantidadException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonVenderProductosSumbarinosActionPerformed

    private void botonComprarCriasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComprarCriasActionPerformed
        agregarOpciones = new OpcionesComprarAnimales(ventana, arreglos, ventanaOpciones);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonComprarCriasActionPerformed

    private void botonVentasAnimalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonVentasAnimalesActionPerformed
        agregarOpciones = new OpcionesVentaProductosAnimales(ventana, arreglos, ventanaOpciones);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonVentasAnimalesActionPerformed

    private void botonComprarComidaAnimalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComprarComidaAnimalesActionPerformed
        agregarOpciones = new OpcionesComprarArticuloTienda(ventana, arreglos, ventanaOpciones, false, true);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonComprarComidaAnimalesActionPerformed

    private void botonComprarExtractoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComprarExtractoresActionPerformed
        try {
            recursosPartida.gastarCreditos(precioExtractor);
            ventana.actualizarCreditos(recursosPartida.getCreditos());
            recursosPartida.modificarExtractores(1);
        } catch (CreditosException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonComprarExtractoresActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonComprarAbonos;
    private javax.swing.JButton botonComprarCeldas;
    private javax.swing.JButton botonComprarComidaAnimales;
    private javax.swing.JButton botonComprarCrias;
    private javax.swing.JButton botonComprarExtractores;
    private javax.swing.JButton botonComprarPlantas;
    private javax.swing.JButton botonVenderPlantas;
    private javax.swing.JButton botonVenderProductosSumbarinos;
    private javax.swing.JButton botonVentasAnimales;
    private javax.swing.JLabel textoComprarAbonos;
    private javax.swing.JLabel textoComprarCeldas;
    private javax.swing.JLabel textoComprarComidaAnimales;
    private javax.swing.JLabel textoComprarCrias;
    private javax.swing.JLabel textoComprarPlantas;
    private javax.swing.JLabel textoVenderPlantas;
    private javax.swing.JLabel textoVenderProductosSubmarinos;
    private javax.swing.JLabel textoVentasAnimales;
    // End of variables declaration//GEN-END:variables
    
    private void activarVentanaOpciones() {
        ventanaOpciones.setOpcionesVentana(agregarOpciones);
        ventanaOpciones.modificarVentas();
        agregarOpciones.agregarOpciones();
        ventanaOpciones.setVisible(true);
        if (!(agregarOpciones instanceof OpcionesComidasAutomaticas)) {
            ventanaOpciones.setLocationRelativeTo(null);
        }
    }
    
    public void bloquearBotones(boolean botonesActivados) {
        botonComprarAbonos.setEnabled(botonesActivados);
        botonComprarCeldas.setEnabled(botonesActivados);
        botonComprarComidaAnimales.setEnabled(botonesActivados);
        botonComprarCrias.setEnabled(botonesActivados);
        botonComprarExtractores.setEnabled(botonesActivados);
        botonComprarPlantas.setEnabled(botonesActivados);
        botonVenderPlantas.setEnabled(botonesActivados);
        botonVenderProductosSumbarinos.setEnabled(botonesActivados);
        botonVentasAnimales.setEnabled(botonesActivados);
    }
    
    
}
