
package Reportes;

import java.awt.Dimension;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class PanelReportes extends javax.swing.JPanel {
    
    private ExportarReportes exportar;
    
    public PanelReportes() {
        initComponents();
    }
    
    public void setExportar(ExportarReportes exportar) {
        this.exportar = exportar;
    }
    
    public JLabel getEspacioNombre() {
        return espacioNombre;
    }
    
    public void escribirNombre(String nombre) {
        espacioNombre.setText("Nombre : "+nombre);
    }
    
    public JLabel getEspacioDuracionPartida() {
        return espacioDuracionPartida;
    }
    
    public void escribirDuracionPartida(int horas, int minutos, int segundos) {
        espacioDuracionPartida.setText("Duracion de la mision : "+horas+"h : "+minutos+"m : "+segundos+"s");
    }
    
    public void escribirCreditosGenerados(int creditosGenerados) {
        espacioCreditosGenerados.setText("Creditos generados : "+creditosGenerados);
    }
    
    public void escribirAlimentosGenerados(int alimentosGenerados) {
        espacioAlimentoGenerado.setText("Alimentos Generados : "+alimentosGenerados);
    }
    
    public void escribirAlimentosConsumidos(int alimentosConsumidos) {
        espacioAlimentoConsumido.setText("Alimentos Consumidos : "+alimentosConsumidos);
    }
    
    public void escribirCeldasCompradas(int celdasCompradas) {
        espacioCeldasCompradas.setText("Celdas Compradas : "+celdasCompradas);
    }
    
    public void escribirCriasCompradasTotales(int criasCompradasTotales) {
        espacioCriasCompradasTotales.setText("Crias Adquiridas "+criasCompradasTotales);
    }
    
    public JPanel getEspacioCriasAdquiridasPanel() {
        return espacioCriasAdquiridasPanel;
    }
    
    public void escribirUnidadesDestazadasTotales(int unidadesDestazadasTotales) {
        espacioUnidadesDestazadasTotales.setText("Unidades Destazadas : "+unidadesDestazadasTotales);
    }
    
    public JPanel getEspacioDestazadosTotales() {
        return espacioDestazadosPanel;
    }
    
    public void escribirSemillasAdquiridasTotales(int semillasAdquiridasTotales) {
        espacioSemillasAdquiridasTotales.setText("Semillas Adquiridas : "+semillasAdquiridasTotales);
    }
    
    public JPanel getEspacioSemillasAdquiridasPanel() {
        return espacioSemillasAdquiridasPanel;
    }
    
    public void escribirCeldasSembradasTotales(int celdasSembradasTotales) {
        espacioCeldasSembradasTotales.setText("Celdas Sembradas : "+celdasSembradasTotales);
    }
    
    public JPanel getEspacioCeldasSembradasPanel() {
        return espacioCeldasSembradasPanel;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        textoTitulo = new javax.swing.JLabel();
        espacioNombre = new javax.swing.JLabel();
        espacioDuracionPartida = new javax.swing.JLabel();
        espacioCreditosGenerados = new javax.swing.JLabel();
        espacioAlimentoGenerado = new javax.swing.JLabel();
        espacioAlimentoConsumido = new javax.swing.JLabel();
        espacioCeldasCompradas = new javax.swing.JLabel();
        espacioCriasCompradasTotales = new javax.swing.JLabel();
        espacioUnidadesDestazadasTotales = new javax.swing.JLabel();
        espacioSemillasAdquiridasTotales = new javax.swing.JLabel();
        espacioCeldasSembradasTotales = new javax.swing.JLabel();
        textoReportesMisiones = new javax.swing.JLabel();
        botonExportarReportes = new javax.swing.JButton();
        scrollPaneCrias = new javax.swing.JScrollPane();
        espacioCriasAdquiridasPanel = new javax.swing.JPanel();
        scrollPaneDestazados = new javax.swing.JScrollPane();
        espacioDestazadosPanel = new javax.swing.JPanel();
        scrollPaneSemillas = new javax.swing.JScrollPane();
        espacioSemillasAdquiridasPanel = new javax.swing.JPanel();
        scrollPaneCeldasSembradas = new javax.swing.JScrollPane();
        espacioCeldasSembradasPanel = new javax.swing.JPanel();

        textoTitulo.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        textoTitulo.setText("Reportes");

        espacioNombre.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        espacioNombre.setText("Nombre :");

        espacioDuracionPartida.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        espacioDuracionPartida.setText("Duracion de la mision : ");

        espacioCreditosGenerados.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        espacioCreditosGenerados.setText("Creditos Generados :");

        espacioAlimentoGenerado.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        espacioAlimentoGenerado.setText("Alimento Generado :");

        espacioAlimentoConsumido.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        espacioAlimentoConsumido.setText("Alimento Consumido : ");

        espacioCeldasCompradas.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        espacioCeldasCompradas.setText("Celdas compradas : ");

        espacioCriasCompradasTotales.setFont(new java.awt.Font("Liberation Sans", 0, 26)); // NOI18N
        espacioCriasCompradasTotales.setText("Crias Adquiridas : ");

        espacioUnidadesDestazadasTotales.setFont(new java.awt.Font("Liberation Sans", 0, 26)); // NOI18N
        espacioUnidadesDestazadasTotales.setText("Unidades Destazadas : ");

        espacioSemillasAdquiridasTotales.setFont(new java.awt.Font("Liberation Sans", 0, 26)); // NOI18N
        espacioSemillasAdquiridasTotales.setText("Semillas Adquiridas : ");

        espacioCeldasSembradasTotales.setFont(new java.awt.Font("Liberation Sans", 0, 26)); // NOI18N
        espacioCeldasSembradasTotales.setText("Todas las Celdas Sembradas : ");

        textoReportesMisiones.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        textoReportesMisiones.setText("Reportes de Todas las misiones");

        botonExportarReportes.setFont(new java.awt.Font("Liberation Sans", 0, 30)); // NOI18N
        botonExportarReportes.setText("Exportar Reportes");
        botonExportarReportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonExportarReportesActionPerformed(evt);
            }
        });

        espacioCriasAdquiridasPanel.setLayout(new java.awt.GridLayout(13, 1));
        scrollPaneCrias.setViewportView(espacioCriasAdquiridasPanel);

        espacioDestazadosPanel.setLayout(new java.awt.GridLayout(13, 1));
        scrollPaneDestazados.setViewportView(espacioDestazadosPanel);

        espacioSemillasAdquiridasPanel.setLayout(new java.awt.GridLayout(13, 1));
        scrollPaneSemillas.setViewportView(espacioSemillasAdquiridasPanel);

        espacioCeldasSembradasPanel.setLayout(new java.awt.GridLayout(13, 1));
        scrollPaneCeldasSembradas.setViewportView(espacioCeldasSembradasPanel);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addComponent(scrollPaneCrias, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(scrollPaneDestazados))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(espacioCriasCompradasTotales, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(espacioUnidadesDestazadasTotales, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(scrollPaneSemillas)
                                    .addComponent(espacioSemillasAdquiridasTotales, javax.swing.GroupLayout.DEFAULT_SIZE, 364, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(textoTitulo)
                                .addGap(285, 285, 285)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(botonExportarReportes, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(espacioCeldasSembradasTotales, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(scrollPaneCeldasSembradas, javax.swing.GroupLayout.PREFERRED_SIZE, 441, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(591, 591, 591)
                        .addComponent(textoReportesMisiones, javax.swing.GroupLayout.PREFERRED_SIZE, 453, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 564, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(espacioNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioDuracionPartida, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioCreditosGenerados, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioAlimentoGenerado, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioAlimentoConsumido, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(espacioCeldasCompradas, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(509, 509, 509))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonExportarReportes)
                    .addComponent(textoTitulo))
                .addGap(23, 23, 23)
                .addComponent(espacioNombre)
                .addGap(18, 18, 18)
                .addComponent(espacioDuracionPartida)
                .addGap(18, 18, 18)
                .addComponent(espacioCreditosGenerados)
                .addGap(18, 18, 18)
                .addComponent(espacioAlimentoGenerado)
                .addGap(18, 18, 18)
                .addComponent(espacioAlimentoConsumido)
                .addGap(18, 18, 18)
                .addComponent(espacioCeldasCompradas)
                .addGap(52, 52, 52)
                .addComponent(textoReportesMisiones)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(espacioCriasCompradasTotales)
                    .addComponent(espacioUnidadesDestazadasTotales)
                    .addComponent(espacioSemillasAdquiridasTotales)
                    .addComponent(espacioCeldasSembradasTotales))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrollPaneCrias, javax.swing.GroupLayout.DEFAULT_SIZE, 226, Short.MAX_VALUE)
                    .addComponent(scrollPaneDestazados, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(scrollPaneSemillas, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(scrollPaneCeldasSembradas, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(22, 22, 22))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void botonExportarReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonExportarReportesActionPerformed
        exportar.exportarReportes();
        JOptionPane.showMessageDialog(null, "Los Reportes se Guardaron");
    }//GEN-LAST:event_botonExportarReportesActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonExportarReportes;
    private javax.swing.JLabel espacioAlimentoConsumido;
    private javax.swing.JLabel espacioAlimentoGenerado;
    private javax.swing.JLabel espacioCeldasCompradas;
    private javax.swing.JPanel espacioCeldasSembradasPanel;
    private javax.swing.JLabel espacioCeldasSembradasTotales;
    private javax.swing.JLabel espacioCreditosGenerados;
    private javax.swing.JPanel espacioCriasAdquiridasPanel;
    private javax.swing.JLabel espacioCriasCompradasTotales;
    private javax.swing.JPanel espacioDestazadosPanel;
    private javax.swing.JLabel espacioDuracionPartida;
    private javax.swing.JLabel espacioNombre;
    private javax.swing.JPanel espacioSemillasAdquiridasPanel;
    private javax.swing.JLabel espacioSemillasAdquiridasTotales;
    private javax.swing.JLabel espacioUnidadesDestazadasTotales;
    private javax.swing.JScrollPane scrollPaneCeldasSembradas;
    private javax.swing.JScrollPane scrollPaneCrias;
    private javax.swing.JScrollPane scrollPaneDestazados;
    private javax.swing.JScrollPane scrollPaneSemillas;
    private javax.swing.JLabel textoReportesMisiones;
    private javax.swing.JLabel textoTitulo;
    // End of variables declaration//GEN-END:variables
    
    public void inicializarPaneles() {
        espacioCriasAdquiridasPanel.setPreferredSize(new Dimension(320, 1000));
        espacioDestazadosPanel.setPreferredSize(new Dimension(400, 1000));
        espacioSemillasAdquiridasPanel.setPreferredSize(new Dimension(320, 1000));
        espacioCeldasSembradasPanel.setPreferredSize(new Dimension(420, 1000));
    }
    
}
