
package CreacionesDelJugador;

import VentanasDeDatosPartida.MenuParaCrear;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class DiseñadorDeAnimales extends javax.swing.JFrame {
    
    private MenuParaCrear menuCrear;
    private VerificacionParaCrearAnimales verificador;
    
    public DiseñadorDeAnimales(MenuParaCrear menuCrear) {
        initComponents();
        this.menuCrear = menuCrear;
    }
    
    public VerificacionParaCrearAnimales getVerificador() {
        return verificador;
    }
    
    public void setVerificador(VerificacionParaCrearAnimales verificador) {
        this.verificador = verificador;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoDiseñadorSemilla = new javax.swing.JPanel();
        textoTitulo = new javax.swing.JLabel();
        textoNombre = new javax.swing.JLabel();
        botonCrear = new javax.swing.JButton();
        espacioNombre = new javax.swing.JTextField();
        textoProduccionSinDestazar = new javax.swing.JLabel();
        textoPrecio = new javax.swing.JLabel();
        textoTiempoMaximoDeVida = new javax.swing.JLabel();
        textoTiempoMaximoSinComer = new javax.swing.JLabel();
        espacioProduccionSinDestazar = new javax.swing.JTextField();
        espacioPrecio = new javax.swing.JTextField();
        espacioTiempoMaximoDeVida = new javax.swing.JTextField();
        espacioTiempoMaximoSinComer = new javax.swing.JTextField();
        botonCancelar = new javax.swing.JButton();
        textoAumentoConDestaze = new javax.swing.JLabel();
        espacioAumentoDestazado = new javax.swing.JTextField();
        textoValorRecuperacionVida2 = new javax.swing.JLabel();
        espacioValorRecuperacionVida2 = new javax.swing.JTextField();
        textoRecuperacionVida1 = new javax.swing.JLabel();
        espacioValorRecuperacionVida1 = new javax.swing.JTextField();
        textoProduccionDestazado = new javax.swing.JLabel();
        espacioProduccionDestazado1 = new javax.swing.JTextField();
        textoAlimentarPorAlimentacion = new javax.swing.JLabel();
        espacioAumentoSinDestazar = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        textoTitulo.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        textoTitulo.setText("Diseña tu propio animal");

        textoNombre.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoNombre.setText("Ingresa un nombre al animal");

        botonCrear.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCrear.setText("Crear");
        botonCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCrearActionPerformed(evt);
            }
        });

        espacioNombre.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        textoProduccionSinDestazar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoProduccionSinDestazar.setText("Produccion Inicial Sin Destazar");

        textoPrecio.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoPrecio.setText("Colocale un precio a la cria");

        textoTiempoMaximoDeVida.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoTiempoMaximoDeVida.setText("Tiempo maximo de vida seg");

        textoTiempoMaximoSinComer.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoTiempoMaximoSinComer.setText("Tiempo maximo sin comer seg");

        espacioProduccionSinDestazar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        espacioPrecio.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        espacioTiempoMaximoDeVida.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        espacioTiempoMaximoSinComer.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        botonCancelar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonCancelar.setText("cancelar");
        botonCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCancelarActionPerformed(evt);
            }
        });

        textoAumentoConDestaze.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoAumentoConDestaze.setText("Aumento por alimentacion");

        espacioAumentoDestazado.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        textoValorRecuperacionVida2.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoValorRecuperacionVida2.setText("Valor de recuperacion de vida");

        espacioValorRecuperacionVida2.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        textoRecuperacionVida1.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoRecuperacionVida1.setText("Valor de recuperacion de vida");

        espacioValorRecuperacionVida1.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        textoProduccionDestazado.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoProduccionDestazado.setText("Produccion Inicial Destazado");

        espacioProduccionDestazado1.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        textoAlimentarPorAlimentacion.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoAlimentarPorAlimentacion.setText("Aumento por alimentacion");

        espacioAumentoSinDestazar.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N

        javax.swing.GroupLayout fondoDiseñadorSemillaLayout = new javax.swing.GroupLayout(fondoDiseñadorSemilla);
        fondoDiseñadorSemilla.setLayout(fondoDiseñadorSemillaLayout);
        fondoDiseñadorSemillaLayout.setHorizontalGroup(
            fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoDiseñadorSemillaLayout.createSequentialGroup()
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(fondoDiseñadorSemillaLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(textoTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 524, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36)
                        .addComponent(botonCancelar))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, fondoDiseñadorSemillaLayout.createSequentialGroup()
                        .addGap(59, 59, 59)
                        .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(textoRecuperacionVida1, javax.swing.GroupLayout.PREFERRED_SIZE, 362, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(espacioValorRecuperacionVida1, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(textoTiempoMaximoSinComer, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(espacioProduccionSinDestazar, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(espacioNombre, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(textoNombre, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(textoProduccionSinDestazar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 347, Short.MAX_VALUE)
                                .addComponent(espacioTiempoMaximoSinComer, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(textoValorRecuperacionVida2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(espacioValorRecuperacionVida2, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(textoProduccionDestazado, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(espacioProduccionDestazado1, javax.swing.GroupLayout.Alignment.LEADING)))
                        .addGap(64, 64, 64)
                        .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(textoPrecio, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(espacioPrecio)
                            .addComponent(espacioTiempoMaximoDeVida)
                            .addComponent(textoTiempoMaximoDeVida, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE)
                            .addComponent(espacioAumentoDestazado)
                            .addComponent(textoAumentoConDestaze, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(espacioAumentoSinDestazar)
                            .addComponent(textoAlimentarPorAlimentacion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(68, 68, 68))
            .addGroup(fondoDiseñadorSemillaLayout.createSequentialGroup()
                .addGap(402, 402, 402)
                .addComponent(botonCrear, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        fondoDiseñadorSemillaLayout.setVerticalGroup(
            fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoDiseñadorSemillaLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoTitulo)
                    .addComponent(botonCancelar))
                .addGap(0, 0, 0)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(fondoDiseñadorSemillaLayout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(textoNombre))
                    .addComponent(textoPrecio, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(espacioNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoTiempoMaximoDeVida)
                    .addComponent(textoTiempoMaximoSinComer))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(espacioTiempoMaximoDeVida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioTiempoMaximoSinComer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoProduccionSinDestazar)
                    .addComponent(textoAlimentarPorAlimentacion))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(espacioProduccionSinDestazar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioAumentoSinDestazar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(textoRecuperacionVida1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(espacioValorRecuperacionVida1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoProduccionDestazado)
                    .addComponent(textoAumentoConDestaze))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(fondoDiseñadorSemillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(espacioProduccionDestazado1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioAumentoDestazado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(textoValorRecuperacionVida2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(espacioValorRecuperacionVida2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addComponent(botonCrear, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(140, 140, 140))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoDiseñadorSemilla, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(fondoDiseñadorSemilla, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCancelarActionPerformed
        this.setVisible(false);
        menuCrear.setVisible(true);
        verificador.limpiarTextField();
    }//GEN-LAST:event_botonCancelarActionPerformed

    private void botonCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCrearActionPerformed
        verificador.validadorParaCrearAnimal();
    }//GEN-LAST:event_botonCrearActionPerformed
    
    public JLabel getTextoTitulo(){
        return textoTitulo;
    }
    
    public JTextField getEspacioNombre() {
        return espacioNombre;
    }

    public JTextField getEspacioPrecio() {
        return espacioPrecio;
    }

    public JTextField getEspacioTiempoMaximoSinComer() {
        return espacioTiempoMaximoSinComer;
    }
    
    public JTextField getEspacioTiempoMaximoDeVida() {
        return espacioTiempoMaximoDeVida;
    }

    public JTextField getEspacioProduccionSinDestazar() {
        return espacioProduccionSinDestazar;
    }

    public JTextField getEspacioAumentoSinDestazar() {
        return espacioAumentoSinDestazar;
    }

    public JTextField getEspacioValorRecuperacionVidaSinDestazar() {
        return espacioValorRecuperacionVida1;
    }

    public JTextField getEspacioProduccionDestazado1() {
        return espacioProduccionDestazado1;
    }

    public JTextField getEspacioAumentoDestazado() {
        return espacioAumentoDestazado;
    }

    public JTextField getEspacioValorRecuperacionVidaDestazado() {
        return espacioValorRecuperacionVida2;
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonCancelar;
    private javax.swing.JButton botonCrear;
    private javax.swing.JTextField espacioAumentoDestazado;
    private javax.swing.JTextField espacioAumentoSinDestazar;
    private javax.swing.JTextField espacioNombre;
    private javax.swing.JTextField espacioPrecio;
    private javax.swing.JTextField espacioProduccionDestazado1;
    private javax.swing.JTextField espacioProduccionSinDestazar;
    private javax.swing.JTextField espacioTiempoMaximoDeVida;
    private javax.swing.JTextField espacioTiempoMaximoSinComer;
    private javax.swing.JTextField espacioValorRecuperacionVida1;
    private javax.swing.JTextField espacioValorRecuperacionVida2;
    private javax.swing.JPanel fondoDiseñadorSemilla;
    private javax.swing.JLabel textoAlimentarPorAlimentacion;
    private javax.swing.JLabel textoAumentoConDestaze;
    private javax.swing.JLabel textoNombre;
    private javax.swing.JLabel textoPrecio;
    private javax.swing.JLabel textoProduccionDestazado;
    private javax.swing.JLabel textoProduccionSinDestazar;
    private javax.swing.JLabel textoRecuperacionVida1;
    private javax.swing.JLabel textoTiempoMaximoDeVida;
    private javax.swing.JLabel textoTiempoMaximoSinComer;
    private javax.swing.JLabel textoTitulo;
    private javax.swing.JLabel textoValorRecuperacionVida2;
    // End of variables declaration//GEN-END:variables
    
    
}
