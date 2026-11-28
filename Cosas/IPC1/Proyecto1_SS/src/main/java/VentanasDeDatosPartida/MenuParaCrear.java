
package VentanasDeDatosPartida;

import CreacionesDelJugador.DiseñadorDeAnimales;
import CreacionesDelJugador.DiseñadorDePlantas;
import CreacionesDelJugador.Productos.DiseñadorDeProducto;
import CreacionesDelJugador.Productos.VerificacionParaCrearProducto;
import CreacionesDelJugador.VerificacionParaCrearAnimales;
import CreacionesDelJugador.VerificacionParaCrearPlantas;

/**
 *
 * @author millin-115
 */
public class MenuParaCrear extends javax.swing.JFrame {
    
    private MenuPrincipal menuPrincipal;
    private DiseñadorDePlantas diseñadorPlantas;
    private DiseñadorDeAnimales diseñadorAnimales;
    private DiseñadorDeProducto diseñadorProductos;
    private VerificacionParaCrearPlantas verificadorSemillas;
    private VerificacionParaCrearPlantas verificadorArboles;
    private VerificacionParaCrearAnimales verificadorGallinas;
    private VerificacionParaCrearAnimales verificadorVacas;
    private VerificacionParaCrearProducto verificadorProductoSinDestazar;
    private VerificacionParaCrearProducto verificadorProductoDestazado;
    
    public MenuParaCrear(MenuPrincipal menuPrincipal) {
        initComponents();
        this.menuPrincipal = menuPrincipal;
    }
    
    public void setDiseñadorPlantas(DiseñadorDePlantas creadorDeSemillas) {
        this.diseñadorPlantas = creadorDeSemillas;
    }
    
    public void setDiseñadorAnimales(DiseñadorDeAnimales creadorDeAnimales) {
        this.diseñadorAnimales = creadorDeAnimales;
    }
    
    public void setDiseñadorProductos(DiseñadorDeProducto diseñadorProductos) {
        this.diseñadorProductos = diseñadorProductos;
    }
    
    public void setVerificadorSemillas(VerificacionParaCrearPlantas verificadorSemillas) {
        this.verificadorSemillas = verificadorSemillas;
    }
    
    public void setVerificadorArboles(VerificacionParaCrearPlantas verificadorArboles) {
        this.verificadorArboles = verificadorArboles;
    }
    
    public void setVerificacorGallinas(VerificacionParaCrearAnimales verificadorGallinas) {
        this.verificadorGallinas = verificadorGallinas;
    }
    
    public void setVerificacorVacas(VerificacionParaCrearAnimales verificadorVacas) {
        this.verificadorVacas = verificadorVacas;
    }

    public void setVerificadorProductoSinDestazar(VerificacionParaCrearProducto verificadorProductoSinDestazar) {
        this.verificadorProductoSinDestazar = verificadorProductoSinDestazar;
    }

    public void setVerificadorProductoDestazado(VerificacionParaCrearProducto verificadorProductoDestazado) {
        this.verificadorProductoDestazado = verificadorProductoDestazado;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        botonCrearSemillas = new javax.swing.JButton();
        botonCrearArboles = new javax.swing.JButton();
        botonCrearVaca = new javax.swing.JButton();
        botonCancelar = new javax.swing.JButton();
        botonCrearGallina = new javax.swing.JButton();
        botonCrearProductoSinDestaze = new javax.swing.JButton();
        botonCrearProductoAlDestazar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        botonCrearSemillas.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCrearSemillas.setText("Crear Semillas");
        botonCrearSemillas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCrearSemillasActionPerformed(evt);
            }
        });

        botonCrearArboles.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCrearArboles.setText("Crear Arboles");
        botonCrearArboles.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCrearArbolesActionPerformed(evt);
            }
        });

        botonCrearVaca.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCrearVaca.setText("Crear Vaca");
        botonCrearVaca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCrearVacaActionPerformed(evt);
            }
        });

        botonCancelar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCancelar.setText("cancelar");
        botonCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCancelarActionPerformed(evt);
            }
        });

        botonCrearGallina.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCrearGallina.setText("Crear Gallina");
        botonCrearGallina.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCrearGallinaActionPerformed(evt);
            }
        });

        botonCrearProductoSinDestaze.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCrearProductoSinDestaze.setText("Crear Producto Sin Destazar");
        botonCrearProductoSinDestaze.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCrearProductoSinDestazeActionPerformed(evt);
            }
        });

        botonCrearProductoAlDestazar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCrearProductoAlDestazar.setText("Crear Producto Al Destazar");
        botonCrearProductoAlDestazar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCrearProductoAlDestazarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(247, 247, 247)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(botonCrearSemillas, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 74, Short.MAX_VALUE)
                        .addComponent(botonCancelar)
                        .addGap(44, 44, 44))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(botonCrearGallina, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonCrearArboles, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonCrearVaca, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(botonCrearProductoAlDestazar, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonCrearProductoSinDestaze, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(174, 174, 174))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(botonCancelar))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(botonCrearSemillas, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30)
                .addComponent(botonCrearArboles, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(botonCrearGallina, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(botonCrearVaca, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(botonCrearProductoSinDestaze, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(botonCrearProductoAlDestazar, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(41, Short.MAX_VALUE))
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

    private void botonCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCancelarActionPerformed
        this.setVisible(false);
        menuPrincipal.setVisible(true);
    }//GEN-LAST:event_botonCancelarActionPerformed

    private void botonCrearSemillasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCrearSemillasActionPerformed
        this.setVisible(false);
        diseñadorPlantas.setVisible(true);
        diseñadorPlantas.setVerificador(verificadorSemillas);
        diseñadorPlantas.getVerificador().arreglarVentana();
    }//GEN-LAST:event_botonCrearSemillasActionPerformed

    private void botonCrearArbolesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCrearArbolesActionPerformed
        this.setVisible(false);
        diseñadorPlantas.setVisible(true);
        diseñadorPlantas.setVerificador(verificadorArboles);
        diseñadorPlantas.getVerificador().arreglarVentana();
    }//GEN-LAST:event_botonCrearArbolesActionPerformed

    private void botonCrearGallinaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCrearGallinaActionPerformed
        this.setVisible(false);
        diseñadorAnimales.setVisible(true);
        diseñadorAnimales.setVerificador(verificadorGallinas);
        diseñadorAnimales.getVerificador().arreglarVentana();
    }//GEN-LAST:event_botonCrearGallinaActionPerformed

    private void botonCrearVacaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCrearVacaActionPerformed
        this.setVisible(false);
        diseñadorAnimales.setVisible(true);
        diseñadorAnimales.setVerificador(verificadorVacas);
        diseñadorAnimales.getVerificador().arreglarVentana();
    }//GEN-LAST:event_botonCrearVacaActionPerformed

    private void botonCrearProductoSinDestazeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCrearProductoSinDestazeActionPerformed
        this.setVisible(false);
        diseñadorProductos.setVisible(true);
        diseñadorProductos.setVerificador(verificadorProductoSinDestazar);
    }//GEN-LAST:event_botonCrearProductoSinDestazeActionPerformed

    private void botonCrearProductoAlDestazarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCrearProductoAlDestazarActionPerformed
        this.setVisible(false);
        diseñadorProductos.setVisible(true);
        diseñadorProductos.setVerificador(verificadorProductoDestazado);
    }//GEN-LAST:event_botonCrearProductoAlDestazarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonCancelar;
    private javax.swing.JButton botonCrearArboles;
    private javax.swing.JButton botonCrearGallina;
    private javax.swing.JButton botonCrearProductoAlDestazar;
    private javax.swing.JButton botonCrearProductoSinDestaze;
    private javax.swing.JButton botonCrearSemillas;
    private javax.swing.JButton botonCrearVaca;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
