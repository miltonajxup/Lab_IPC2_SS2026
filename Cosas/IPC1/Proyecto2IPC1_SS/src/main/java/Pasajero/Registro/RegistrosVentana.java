/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Pasajero.Registro;

/**
 *
 * @author millin-115
 */
public class RegistrosVentana extends javax.swing.JFrame {
    
    private final RegistrarPasajero registrarPasajero;
    
    public RegistrosVentana(RegistrarPasajero registrarPasajero) {
        initComponents();
        this.registrarPasajero = registrarPasajero;
    }
    
    public void escribirNombre(String nombre) {
        espacioNombre.setText("Nombre : "+nombre);
    }
    
    public void escribirApellidos(String apellido) {
        espacioApellidos.setText("Apellidos : "+apellido);
    }
    
    public void escribirFechaNacimiento(String fecha) {
        espacioFechaNacimiento.setText("Fecha de Nacimiento : "+fecha);
    }
    
    public void escribirNacionalida(String nacionalidad) {
        espacioNacionalidad.setText("Nacionalidad : "+nacionalidad);
    }
    
    public void escribirEstadoCivil(String estadoCivil) {
        espacioEstadoCivil.setText("Estado Civil : "+estadoCivil);
    }
    
    public void escribirSexo(String texto) {
        espacioSexo.setText("Sexo : "+texto);
    }
    
    public void escribirFechaVencimiento(String fecha) {
        espacioFechaVencimiento.setText("Fecha de Vencimiento : "+fecha);
    }
    
    public void escribirPaisActual(String pais) {
        espacioPaisActual.setText("Pais Actual : "+pais);
    }
    
    public void escribirMillas(int millas) {
        espacioMillas.setText("Millas reccoridas : "+millas);
    }
    
    public void escribirBoletosComprados(int boletos) {
        espacioBoletos.setText("Boletos Comprados : "+boletos);
    }
    
    public void escribirGastosTarjeta(double gastos) {
        espacioGastos.setText("Gastos de tarjeta : "+gastos);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        textoTitulo = new javax.swing.JLabel();
        espacioNombre = new javax.swing.JLabel();
        espacioApellidos = new javax.swing.JLabel();
        espacioFechaNacimiento = new javax.swing.JLabel();
        botonRegresar = new javax.swing.JButton();
        espacioNacionalidad = new javax.swing.JLabel();
        espacioEstadoCivil = new javax.swing.JLabel();
        espacioSexo = new javax.swing.JLabel();
        espacioFechaVencimiento = new javax.swing.JLabel();
        espacioPaisActual = new javax.swing.JLabel();
        espacioMillas = new javax.swing.JLabel();
        espacioBoletos = new javax.swing.JLabel();
        espacioGastos = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        textoTitulo.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        textoTitulo.setText("Datos Del Usuario");

        espacioNombre.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioNombre.setText("Nombre : ");

        espacioApellidos.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioApellidos.setText("Apellidos : ");

        espacioFechaNacimiento.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioFechaNacimiento.setText("Fecha de Nacimiento :");

        botonRegresar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonRegresar.setText("Regresar");
        botonRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRegresarActionPerformed(evt);
            }
        });

        espacioNacionalidad.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioNacionalidad.setText("Nacionalidad :");

        espacioEstadoCivil.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioEstadoCivil.setText("Estado Civil :");

        espacioSexo.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioSexo.setText("Sexo : ");

        espacioFechaVencimiento.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioFechaVencimiento.setText("Fecha de Vencimiento :");

        espacioPaisActual.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioPaisActual.setText("Pais Actual :");

        espacioMillas.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioMillas.setText("Millas Recorridas :");

        espacioBoletos.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioBoletos.setText("Boletos Comprados :");

        espacioGastos.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        espacioGastos.setText("Gastos de Tarjeta :");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(245, 245, 245)
                .addComponent(textoTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 63, Short.MAX_VALUE)
                .addComponent(botonRegresar)
                .addGap(68, 68, 68))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(67, 67, 67)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(espacioGastos)
                    .addComponent(espacioBoletos)
                    .addComponent(espacioMillas)
                    .addComponent(espacioPaisActual)
                    .addComponent(espacioFechaVencimiento)
                    .addComponent(espacioSexo)
                    .addComponent(espacioEstadoCivil)
                    .addComponent(espacioNacionalidad)
                    .addComponent(espacioApellidos)
                    .addComponent(espacioNombre)
                    .addComponent(espacioFechaNacimiento))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoTitulo)
                    .addComponent(botonRegresar))
                .addGap(18, 18, 18)
                .addComponent(espacioNombre)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(espacioApellidos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(espacioFechaNacimiento)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(espacioNacionalidad)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(espacioEstadoCivil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(espacioSexo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(espacioFechaVencimiento)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(espacioPaisActual)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(espacioMillas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(espacioBoletos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(espacioGastos)
                .addContainerGap(46, Short.MAX_VALUE))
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
        this.setVisible(false);
        registrarPasajero.setLocationRelativeTo(null);
        registrarPasajero.setVisible(true);
    }//GEN-LAST:event_botonRegresarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonRegresar;
    private javax.swing.JLabel espacioApellidos;
    private javax.swing.JLabel espacioBoletos;
    private javax.swing.JLabel espacioEstadoCivil;
    private javax.swing.JLabel espacioFechaNacimiento;
    private javax.swing.JLabel espacioFechaVencimiento;
    private javax.swing.JLabel espacioGastos;
    private javax.swing.JLabel espacioMillas;
    private javax.swing.JLabel espacioNacionalidad;
    private javax.swing.JLabel espacioNombre;
    private javax.swing.JLabel espacioPaisActual;
    private javax.swing.JLabel espacioSexo;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel textoTitulo;
    // End of variables declaration//GEN-END:variables
}
