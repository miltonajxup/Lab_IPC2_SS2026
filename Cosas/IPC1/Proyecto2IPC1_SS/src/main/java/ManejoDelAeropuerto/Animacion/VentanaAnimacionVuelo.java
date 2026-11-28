/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ManejoDelAeropuerto.Animacion;

import ExtrasFrontent.ColocarImagen;
import java.awt.Dimension;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class VentanaAnimacionVuelo extends javax.swing.JFrame {
    
    private final ColocarImagen imagen;
    
    public VentanaAnimacionVuelo() {
        initComponents();
        imagen = new ColocarImagen();
    }
    
    public void moverAvion(int x, int y) {
        espacioAvion.setLocation(x, y);
    }
    
    public int getAvionX() {
        return espacioAvion.getX();
    }
    
    public int getAvionY() {
        return espacioAvion.getY();
    }
    
    public int getInicioX() {
        return espacioCiudadOrigen.getX();
    }
    
    public int getFinX() {
        return espacioCiudadDestino.getX();
    }
    
    public void prepararVentana() {
        this.setLocationRelativeTo(null);
        this.setPreferredSize(new Dimension(1000, 600));
        colocarImagenes();
        espacioAvion.setLocation(espacioCiudadOrigen.getX(), jPanel1.getY()/2 - espacioAvion.getY());
    }
    
    public void mostrarVentana(boolean mostrar) {
        this.setVisible(mostrar);
    }
    
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje);
    }
    
    public void escribirOrigen(String ciudad, String pais) {
        textoCiudadOrigen.setText(ciudad+", "+pais);
    }
    
    public void escribirDestino(String ciudad, String pais) {
        textoCiudadDestino.setText(ciudad+", "+pais);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        espacioCiudadOrigen = new javax.swing.JLabel();
        espacioCiudadDestino = new javax.swing.JLabel();
        textoCiudadOrigen = new javax.swing.JLabel();
        textoCiudadDestino = new javax.swing.JLabel();
        espacioAvion = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        textoCiudadOrigen.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoCiudadOrigen.setText("Ciudad Origen");

        textoCiudadDestino.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoCiudadDestino.setText("Ciudad Destino");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(espacioAvion, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(781, 781, 781))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(textoCiudadOrigen)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(textoCiudadDestino))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(espacioCiudadOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(espacioCiudadDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(38, 38, 38))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(espacioAvion, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(espacioCiudadOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioCiudadDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(textoCiudadOrigen)
                    .addComponent(textoCiudadDestino)))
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel espacioAvion;
    private javax.swing.JLabel espacioCiudadDestino;
    private javax.swing.JLabel espacioCiudadOrigen;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel textoCiudadDestino;
    private javax.swing.JLabel textoCiudadOrigen;
    // End of variables declaration//GEN-END:variables
    
    private void colocarImagenes() {
        String ciudadOrigen = "/imagenes/ciudades/ciudadOrigen.jpg";
        imagen.colocarImagen(ciudadOrigen, espacioCiudadOrigen, 200, 200);
        String ciudadDestino = "/imagenes/ciudades/ciudadDestino.jpg";
        imagen.colocarImagen(ciudadDestino, espacioCiudadDestino, 200, 200);
        String avion = "/imagenes/ciudades/avion.jpg";
        imagen.colocarImagen(avion, espacioAvion, 175, 175);
    }
    
}
