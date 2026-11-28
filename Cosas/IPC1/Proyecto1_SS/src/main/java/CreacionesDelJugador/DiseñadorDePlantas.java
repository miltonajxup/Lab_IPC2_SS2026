
package CreacionesDelJugador;

import VentanasDeDatosPartida.MenuParaCrear;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class DiseñadorDePlantas extends javax.swing.JFrame {
    
    private MenuParaCrear menuCrear;
    private VerificacionParaCrearPlantas verificador;
    
    public DiseñadorDePlantas(MenuParaCrear menuCrear) {
        initComponents();
        this.menuCrear = menuCrear;
    }
    
    public VerificacionParaCrearPlantas getVerificador() {
        return verificador;
    }
    
    public void setVerificador(VerificacionParaCrearPlantas verificador) {
        this.verificador = verificador;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoDiseñadorSemilla = new javax.swing.JPanel();
        textoTitulo = new javax.swing.JLabel();
        textoNombre = new javax.swing.JLabel();
        textoEleccionImagen = new javax.swing.JLabel();
        botonCrear = new javax.swing.JButton();
        espacioNombre = new javax.swing.JTextField();
        textoCantidadPlantar = new javax.swing.JLabel();
        textoPrecio = new javax.swing.JLabel();
        textoTiempoMaximoCrecer = new javax.swing.JLabel();
        textoTiempoMaximoDegradarse = new javax.swing.JLabel();
        espacioCantidadPlantar = new javax.swing.JTextField();
        espacioPrecio = new javax.swing.JTextField();
        espacioTiempoCrecer = new javax.swing.JTextField();
        espacioTiempoDegradarse = new javax.swing.JTextField();
        botonCancelar = new javax.swing.JButton();
        botonOpcion2 = new javax.swing.JButton();
        botonOpcion1 = new javax.swing.JButton();
        textoRecuperacionDeVida = new javax.swing.JLabel();
        espacioValorRecuperacionVida = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        textoTitulo.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        textoTitulo.setText("Diseña tu propia semilla");

        textoNombre.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoNombre.setText("Ingresa un nombre a la planta");

        textoEleccionImagen.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoEleccionImagen.setText("Elige una imagen para la planta");

        botonCrear.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCrear.setText("Crear");
        botonCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCrearActionPerformed(evt);
            }
        });

        espacioNombre.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        textoCantidadPlantar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoCantidadPlantar.setText("Cantidad de semillas para plantar");

        textoPrecio.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoPrecio.setText("Colocale un precio a la planta");

        textoTiempoMaximoCrecer.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoTiempoMaximoCrecer.setText("Tiempo maximo para Crecer seg");

        textoTiempoMaximoDegradarse.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoTiempoMaximoDegradarse.setText("Tiempo maximo para degradarse seg");

        espacioCantidadPlantar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        espacioPrecio.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        espacioTiempoCrecer.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        espacioTiempoDegradarse.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        botonCancelar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCancelar.setText("cancelar");
        botonCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCancelarActionPerformed(evt);
            }
        });

        botonOpcion2.setText("opcion2");
        botonOpcion2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonOpcion2ActionPerformed(evt);
            }
        });

        botonOpcion1.setText("opcion1");
        botonOpcion1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonOpcion1ActionPerformed(evt);
            }
        });

        textoRecuperacionDeVida.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoRecuperacionDeVida.setText("Valor de recuperacion de vida");

        espacioValorRecuperacionVida.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        javax.swing.GroupLayout fondoDiseñadorSemillaLayout = new javax.swing.GroupLayout(fondoDiseñadorSemilla);
        fondoDiseñadorSemilla.setLayout(fondoDiseñadorSemillaLayout);
        fondoDiseñadorSemillaLayout.setHorizontalGroup(
            fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoDiseñadorSemillaLayout.createSequentialGroup()
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(fondoDiseñadorSemillaLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(textoTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(127, 127, 127)
                        .addComponent(botonCancelar))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, fondoDiseñadorSemillaLayout.createSequentialGroup()
                        .addGap(59, 59, 59)
                        .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(fondoDiseñadorSemillaLayout.createSequentialGroup()
                                .addComponent(botonOpcion1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(62, 62, 62)
                                .addComponent(botonOpcion2, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(fondoDiseñadorSemillaLayout.createSequentialGroup()
                                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(textoEleccionImagen, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(espacioTiempoDegradarse)
                                    .addComponent(textoTiempoMaximoDegradarse, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(espacioCantidadPlantar)
                                    .addComponent(espacioNombre)
                                    .addComponent(textoNombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(textoCantidadPlantar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(64, 64, 64)
                                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(textoPrecio, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(espacioPrecio)
                                    .addComponent(espacioTiempoCrecer)
                                    .addComponent(textoTiempoMaximoCrecer, javax.swing.GroupLayout.DEFAULT_SIZE, 352, Short.MAX_VALUE)
                                    .addComponent(espacioValorRecuperacionVida)
                                    .addComponent(textoRecuperacionDeVida, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
                .addGap(68, 68, 68))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoDiseñadorSemillaLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(botonCrear, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(410, 410, 410))
        );
        fondoDiseñadorSemillaLayout.setVerticalGroup(
            fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoDiseñadorSemillaLayout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoTitulo)
                    .addComponent(botonCancelar))
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(fondoDiseñadorSemillaLayout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(textoNombre))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoDiseñadorSemillaLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(textoPrecio)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(espacioNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoCantidadPlantar)
                    .addComponent(textoTiempoMaximoCrecer))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(espacioCantidadPlantar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioTiempoCrecer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(41, 41, 41)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoTiempoMaximoDegradarse)
                    .addComponent(textoRecuperacionDeVida))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(espacioTiempoDegradarse, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioValorRecuperacionVida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(44, 44, 44)
                .addComponent(textoEleccionImagen)
                .addGap(44, 44, 44)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonOpcion2, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonOpcion1, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(botonCrear, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoDiseñadorSemilla, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoDiseñadorSemilla, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    public JLabel getTextoTitulo(){
        return textoTitulo;
    }
    
    public JTextField getEspacioCantidadPlantar() {
        return espacioCantidadPlantar;
    }

    public JTextField getEspacioNombre() {
        return espacioNombre;
    }

    public JTextField getEspacioPrecio() {
        return espacioPrecio;
    }

    public JTextField getEspacioTiempoCrecer() {
        return espacioTiempoCrecer;
    }

    public JTextField getEspacioTiempoDegradarse() {
        return espacioTiempoDegradarse;
    }
    
    public JTextField getEspacioValorRecuperacionVida() {
        return espacioValorRecuperacionVida;
    }
    
    public JButton getBotonOpcion1() {
        return botonOpcion1;
    }
    
    public JButton getBotonOpcion2() {
        return botonOpcion2;
    }
    
    private void botonCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCrearActionPerformed
        verificador.validadorParaCrearPlanta();
    }//GEN-LAST:event_botonCrearActionPerformed

    private void botonCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCancelarActionPerformed
        this.setVisible(false);
        menuCrear.setVisible(true);
        verificador.limpiarTextField();
    }//GEN-LAST:event_botonCancelarActionPerformed

    private void botonOpcion1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonOpcion1ActionPerformed
        verificador.imagenesOpcion1();
    }//GEN-LAST:event_botonOpcion1ActionPerformed

    private void botonOpcion2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonOpcion2ActionPerformed
        verificador.imagenesOpcion2();
    }//GEN-LAST:event_botonOpcion2ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonCancelar;
    private javax.swing.JButton botonCrear;
    private javax.swing.JButton botonOpcion1;
    private javax.swing.JButton botonOpcion2;
    private javax.swing.JTextField espacioCantidadPlantar;
    private javax.swing.JTextField espacioNombre;
    private javax.swing.JTextField espacioPrecio;
    private javax.swing.JTextField espacioTiempoCrecer;
    private javax.swing.JTextField espacioTiempoDegradarse;
    private javax.swing.JTextField espacioValorRecuperacionVida;
    private javax.swing.JPanel fondoDiseñadorSemilla;
    private javax.swing.JLabel textoCantidadPlantar;
    private javax.swing.JLabel textoEleccionImagen;
    private javax.swing.JLabel textoNombre;
    private javax.swing.JLabel textoPrecio;
    private javax.swing.JLabel textoRecuperacionDeVida;
    private javax.swing.JLabel textoTiempoMaximoCrecer;
    private javax.swing.JLabel textoTiempoMaximoDegradarse;
    private javax.swing.JLabel textoTitulo;
    // End of variables declaration//GEN-END:variables
    
    
}
