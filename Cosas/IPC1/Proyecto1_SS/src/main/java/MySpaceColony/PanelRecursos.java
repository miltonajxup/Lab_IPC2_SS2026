
package MySpaceColony;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import RecursosDelFrontent.ColocarImagenEnBoton;
import VentanasDeOpciones.Animales.OpcionesComidasAutomaticas;
import VentanasDeOpciones.MostrarRecursos.OpcionesRecursosArticulosTienda;
import VentanasDeOpciones.MostrarRecursos.OpcionesRecursosCrias;
import VentanasDeOpciones.MostrarRecursos.OpcionesRecursosProductosAnimales;
import VentanasDeOpciones.MostrarRecursos.OpcionesRecursosSemillas;
import VentanasDeOpciones.OpcionesDeVentana;
import VentanasDeOpciones.OpcionesParaComer;
import VentanasDeOpciones.VentanaDeOpciones;

public class PanelRecursos extends javax.swing.JPanel {
    
    private final VentanaMyColony ventana;
    private final ArreglosDeOpciones arreglos;
    private final VentanaDeOpciones ventanaOpciones;
    private OpcionesDeVentana agregarOpciones;
    
    public PanelRecursos(VentanaMyColony ventana, VentanaDeOpciones ventanaOpciones, ArreglosDeOpciones arreglos) {
        initComponents();
        this.ventana = ventana;
        this.ventanaOpciones = ventanaOpciones;
        this.arreglos = arreglos;
        agregarImagenRecursos();
    }
    
    public void escribirCantidadResursosSub(int cantidad) {
        espacioRecursosSubmarinos.setText("Recursos Submarinos : "+cantidad);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        botonAlimentosDisponibles = new javax.swing.JButton();
        botonCriasDisponibles = new javax.swing.JButton();
        botonRecursosAnimales = new javax.swing.JButton();
        botonSemillasDisponibles = new javax.swing.JButton();
        iconoRecursosSumbarinos = new javax.swing.JButton();
        espacioRecursosSubmarinos = new javax.swing.JLabel();
        botonArticulosDeTienda = new javax.swing.JButton();

        botonAlimentosDisponibles.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonAlimentosDisponibles.setText("Alimentos Disponibles");
        botonAlimentosDisponibles.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAlimentosDisponiblesActionPerformed(evt);
            }
        });

        botonCriasDisponibles.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCriasDisponibles.setText("Crias Disponibles");
        botonCriasDisponibles.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCriasDisponiblesActionPerformed(evt);
            }
        });

        botonRecursosAnimales.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonRecursosAnimales.setText("Recursos Animales");
        botonRecursosAnimales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRecursosAnimalesActionPerformed(evt);
            }
        });

        botonSemillasDisponibles.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonSemillasDisponibles.setText("Semillas Disponibles");
        botonSemillasDisponibles.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonSemillasDisponiblesActionPerformed(evt);
            }
        });

        iconoRecursosSumbarinos.setText("submarinos");

        espacioRecursosSubmarinos.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioRecursosSubmarinos.setText("Recursos Submarinos : ");

        botonArticulosDeTienda.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonArticulosDeTienda.setText("Articulos De Tienda");
        botonArticulosDeTienda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonArticulosDeTiendaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(botonRecursosAnimales, javax.swing.GroupLayout.PREFERRED_SIZE, 349, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonCriasDisponibles, javax.swing.GroupLayout.PREFERRED_SIZE, 349, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(botonAlimentosDisponibles, javax.swing.GroupLayout.PREFERRED_SIZE, 349, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonSemillasDisponibles, javax.swing.GroupLayout.PREFERRED_SIZE, 349, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(113, 113, 113)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(botonArticulosDeTienda, javax.swing.GroupLayout.PREFERRED_SIZE, 349, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(iconoRecursosSumbarinos, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(espacioRecursosSubmarinos, javax.swing.GroupLayout.PREFERRED_SIZE, 327, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(94, 94, 94)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(iconoRecursosSumbarinos, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioRecursosSubmarinos, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonAlimentosDisponibles, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(73, 73, 73)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonSemillasDisponibles, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonArticulosDeTienda, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(79, 79, 79)
                .addComponent(botonCriasDisponibles, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(75, 75, 75)
                .addComponent(botonRecursosAnimales, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(85, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void botonAlimentosDisponiblesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAlimentosDisponiblesActionPerformed
        agregarOpciones = new OpcionesParaComer(ventana, arreglos, ventanaOpciones);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonAlimentosDisponiblesActionPerformed

    private void botonCriasDisponiblesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCriasDisponiblesActionPerformed
        agregarOpciones = new OpcionesRecursosCrias(ventana, arreglos, ventanaOpciones);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonCriasDisponiblesActionPerformed

    private void botonRecursosAnimalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonRecursosAnimalesActionPerformed
        agregarOpciones = new OpcionesRecursosProductosAnimales(ventana, arreglos, ventanaOpciones);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonRecursosAnimalesActionPerformed

    private void botonSemillasDisponiblesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonSemillasDisponiblesActionPerformed
        agregarOpciones = new OpcionesRecursosSemillas(ventana, arreglos, ventanaOpciones);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonSemillasDisponiblesActionPerformed

    private void botonArticulosDeTiendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonArticulosDeTiendaActionPerformed
        agregarOpciones = new OpcionesRecursosArticulosTienda(ventana, arreglos, ventanaOpciones);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonArticulosDeTiendaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonAlimentosDisponibles;
    private javax.swing.JButton botonArticulosDeTienda;
    private javax.swing.JButton botonCriasDisponibles;
    private javax.swing.JButton botonRecursosAnimales;
    private javax.swing.JButton botonSemillasDisponibles;
    private javax.swing.JLabel espacioRecursosSubmarinos;
    private javax.swing.JButton iconoRecursosSumbarinos;
    // End of variables declaration//GEN-END:variables
    
    private void agregarImagenRecursos() {
        String iconoRecursosSubmarinos = "/imagenes/granja/extractor.png";
        ColocarImagenEnBoton imagenBoton = new ColocarImagenEnBoton();
        imagenBoton.colocarImagenEnBoton(iconoRecursosSumbarinos, iconoRecursosSubmarinos, 125, 101);
    }
    
    private void activarVentanaOpciones() {
        agregarOpciones.agregarOpciones();
        ventanaOpciones.setVisible(true);
        if (!(agregarOpciones instanceof OpcionesComidasAutomaticas)) {
            ventanaOpciones.setLocationRelativeTo(null);
        }
    }
    
}
