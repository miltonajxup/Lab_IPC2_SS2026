/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package CreacionesDelJugador.Productos;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Vaca.AnimalVaca;
import RecursosDelFrontent.ColocarImagenEnBoton;
import VentanasDeDatosPartida.MenuParaCrear;
import VentanasDeOpciones.CrearProducto.OpcionesProductosDisponilbles;
import VentanasDeOpciones.OpcionesDeVentana;
import VentanasDeOpciones.VentanaDeOpciones;
import java.awt.Dimension;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author millin-115
 */
public class DiseñadorDeProducto extends javax.swing.JFrame {
    
    private MenuParaCrear menuCrear;
    private VentanaDeOpciones ventanaOpciones;
    private OpcionesDeVentana opcionesVentana;
    private VerificacionParaCrearProducto verificador;
    private AnimalGallina[] gallinas;
    private AnimalVaca[] vacas;
    
    public DiseñadorDeProducto(MenuParaCrear menuCrear) {
        initComponents();
        this.menuCrear = menuCrear;
        ventanaOpciones = new VentanaDeOpciones();
    }
    
    public void setVerificador(VerificacionParaCrearProducto verificador) {
        this.verificador = verificador;
    }
    
    public void setGallinas(AnimalGallina[] gallinas) {
        this.gallinas = gallinas;
    }
    
    public void setVacas(AnimalVaca[] vacas) {
        this.vacas = vacas;
    }
    
    public JPanel getEspacioProductos() {
        return espacioProductosActuales;
    }
    
    public JTextField getEspacioNombre() {
        return espacioNombre;
    } 
            
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoDiseño = new javax.swing.JPanel();
        botonCancelar = new javax.swing.JButton();
        textoTitulo = new javax.swing.JLabel();
        textoNombre = new javax.swing.JLabel();
        espacioNombre = new javax.swing.JTextField();
        textoPorcentajes = new javax.swing.JLabel();
        botonImagen1 = new javax.swing.JButton();
        textoOpciones = new javax.swing.JLabel();
        botonEscogerAnimal = new javax.swing.JButton();
        botonImagen2 = new javax.swing.JButton();
        botonImagen3 = new javax.swing.JButton();
        botonImagen4 = new javax.swing.JButton();
        botonCrear = new javax.swing.JButton();
        fondoScrollPanel = new javax.swing.JScrollPane();
        espacioProductosActuales = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        botonCancelar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCancelar.setText("cancelar");
        botonCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCancelarActionPerformed(evt);
            }
        });

        textoTitulo.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        textoTitulo.setText("Diseña tu propio Producto");

        textoNombre.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoNombre.setText("Ingresa el nombre del producto");

        espacioNombre.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        textoPorcentajes.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoPorcentajes.setText("Reasigna Los porcentajes de los Productos");

        botonImagen1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonImagen1ActionPerformed(evt);
            }
        });

        textoOpciones.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoOpciones.setText("Ingresa el nombre del producto");

        botonEscogerAnimal.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonEscogerAnimal.setText("Escoger Animal");
        botonEscogerAnimal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonEscogerAnimalActionPerformed(evt);
            }
        });

        botonImagen2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonImagen2ActionPerformed(evt);
            }
        });

        botonImagen3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonImagen3ActionPerformed(evt);
            }
        });

        botonImagen4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonImagen4ActionPerformed(evt);
            }
        });

        botonCrear.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCrear.setText("Crear");
        botonCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCrearActionPerformed(evt);
            }
        });

        fondoScrollPanel.setPreferredSize(new Dimension(500, 200));

        espacioProductosActuales.setPreferredSize(new Dimension(500, 850));
        espacioProductosActuales.setLayout(new java.awt.GridLayout(10, 1));
        fondoScrollPanel.setViewportView(espacioProductosActuales);

        javax.swing.GroupLayout fondoDiseñoLayout = new javax.swing.GroupLayout(fondoDiseño);
        fondoDiseño.setLayout(fondoDiseñoLayout);
        fondoDiseñoLayout.setHorizontalGroup(
            fondoDiseñoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoDiseñoLayout.createSequentialGroup()
                .addContainerGap(58, Short.MAX_VALUE)
                .addGroup(fondoDiseñoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(fondoDiseñoLayout.createSequentialGroup()
                        .addGroup(fondoDiseñoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(fondoDiseñoLayout.createSequentialGroup()
                                .addComponent(textoTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 363, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(219, 219, 219)
                                .addComponent(botonCancelar))
                            .addGroup(fondoDiseñoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(fondoDiseñoLayout.createSequentialGroup()
                                    .addGroup(fondoDiseñoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(espacioNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 364, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(textoNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 364, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(textoOpciones, javax.swing.GroupLayout.PREFERRED_SIZE, 364, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(41, 41, 41)
                                    .addComponent(botonEscogerAnimal, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(fondoDiseñoLayout.createSequentialGroup()
                                    .addComponent(botonImagen1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(49, 49, 49)
                                    .addComponent(botonImagen2, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(49, 49, 49)
                                    .addComponent(botonImagen3, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(49, 49, 49)
                                    .addComponent(botonImagen4, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addContainerGap(77, Short.MAX_VALUE))
                    .addGroup(fondoDiseñoLayout.createSequentialGroup()
                        .addGroup(fondoDiseñoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(fondoScrollPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(textoPorcentajes, javax.swing.GroupLayout.DEFAULT_SIZE, 523, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoDiseñoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(botonCrear, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(420, 420, 420))
        );
        fondoDiseñoLayout.setVerticalGroup(
            fondoDiseñoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoDiseñoLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(fondoDiseñoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonCancelar)
                    .addComponent(textoTitulo))
                .addGap(29, 29, 29)
                .addComponent(textoNombre)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(fondoDiseñoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(espacioNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonEscogerAnimal, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(textoOpciones)
                .addGap(18, 18, 18)
                .addGroup(fondoDiseñoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(botonImagen3, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonImagen4, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonImagen1, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonImagen2, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(textoPorcentajes)
                .addGap(18, 18, 18)
                .addComponent(fondoScrollPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addComponent(botonCrear, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoDiseño, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoDiseño, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCancelarActionPerformed
        this.setVisible(false);
        menuCrear.setVisible(true);
        limpiarEspacioProductosActuales();
        limpiarTextField();
    }//GEN-LAST:event_botonCancelarActionPerformed

    private void botonCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCrearActionPerformed
        verificador.validadorDeProducto();
    }//GEN-LAST:event_botonCrearActionPerformed

    private void botonEscogerAnimalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonEscogerAnimalActionPerformed
        opcionesVentana = new OpcionesProductosDisponilbles(ventanaOpciones, gallinas, vacas, verificador);
        opcionesVentana.agregarOpciones();
        ventanaOpciones.setLocationRelativeTo(null);
        ventanaOpciones.setVisible(true);
    }//GEN-LAST:event_botonEscogerAnimalActionPerformed

    private void botonImagen1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonImagen1ActionPerformed
        verificador.setIcono("/imagenes/productos/pluma.png");
    }//GEN-LAST:event_botonImagen1ActionPerformed

    private void botonImagen2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonImagen2ActionPerformed
        verificador.setIcono("/imagenes/productos/cuerno.png");
    }//GEN-LAST:event_botonImagen2ActionPerformed

    private void botonImagen3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonImagen3ActionPerformed
        verificador.setIcono("/imagenes/productos/carne2.png");
    }//GEN-LAST:event_botonImagen3ActionPerformed

    private void botonImagen4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonImagen4ActionPerformed
        verificador.setIcono("/imagenes/productos/carne3.png");
    }//GEN-LAST:event_botonImagen4ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonCancelar;
    private javax.swing.JButton botonCrear;
    private javax.swing.JButton botonEscogerAnimal;
    private javax.swing.JButton botonImagen1;
    private javax.swing.JButton botonImagen2;
    private javax.swing.JButton botonImagen3;
    private javax.swing.JButton botonImagen4;
    private javax.swing.JTextField espacioNombre;
    private javax.swing.JPanel espacioProductosActuales;
    private javax.swing.JPanel fondoDiseño;
    private javax.swing.JScrollPane fondoScrollPanel;
    private javax.swing.JLabel textoNombre;
    private javax.swing.JLabel textoOpciones;
    private javax.swing.JLabel textoPorcentajes;
    private javax.swing.JLabel textoTitulo;
    // End of variables declaration//GEN-END:variables
    
    public void colocarImagenes() {
        ColocarImagenEnBoton imagenBoton = new ColocarImagenEnBoton();
        String imagenPluma = "/imagenes/productos/pluma.png";
        imagenBoton.colocarImagenEnBoton(botonImagen1, imagenPluma);
        String imagenCuerno = "/imagenes/productos/cuerno.png";
        imagenBoton.colocarImagenEnBoton(botonImagen2, imagenCuerno);
        String imagenCarne2 = "/imagenes/productos/carne2.png";
        imagenBoton.colocarImagenEnBoton(botonImagen3, imagenCarne2);
        String imagenCarne3 = "/imagenes/productos/carne3.png";
        imagenBoton.colocarImagenEnBoton(botonImagen4, imagenCarne3);
    }
    
    public void limpiarEspacioProductosActuales() {
        espacioProductosActuales.removeAll();
        espacioProductosActuales.repaint();
        espacioProductosActuales.revalidate();
    }
    
    public void limpiarTextField() {
        espacioNombre.setText("");
    }
    
}
