
package MyFarm;

import Granja.EfectosParcelas.Brotes;
import Granja.EfectosParcelas.EfectosParcelas;
import Granja.EfectosParcelas.Semillas;
import Granja.LimpiezaDeParcelas.MenuDePrecios;
import Granja.TamañoDeGranja;
import Listas.ListasGenericas;
import MyFarm.Comer.Comida;
import MyFarm.Sembrar.CambiarSemilla_Brote;
import MyFarm.Tienda.EleccionCantidadCompra;
import MyFarm.Tienda.Tienda;
import Vida.BarraDeVida;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MyFarm extends javax.swing.JFrame {
    
    private ListasGenericas<Integer> listaDePlantas;
    private TamañoDeGranja tamañoGranja;
    private BarraDeVida barra;
    private Tienda tienda;
    private CambiarSemilla_Brote sembrar;
    private EfectosParcelas efecto;
    private Comida comida;
    private int oroDisponible;
    private int semiMaizDisponibles;
    private int brotesDeManzanDisponibles; 
    
    public MyFarm() {
        initComponents();
        listaDePlantas = new ListasGenericas<>();
        tamañoGranja = new TamañoDeGranja(this);
        barra = new BarraDeVida();
        tienda = new Tienda(this);
        sembrar = new CambiarSemilla_Brote(this);
        comida = new Comida(this);
        oroDisponible = 100;
        semiMaizDisponibles = 10;
        brotesDeManzanDisponibles = 10;
    }
    public ListasGenericas<Integer> getListaDePlantas(){
        return listaDePlantas;
    }
    public JLabel getTiempo(){
        return tiempo;
    }
    public JPanel getGranja(){
        return granja;
    }
    public BarraDeVida getBarra(){
        return barra;
    }
    public Comida getComer(){
        return comida;
    }
    public void setSemillasMaiz(int modificarCantidad){
        semiMaizDisponibles += modificarCantidad;
        if(semiMaizDisponibles < 0){
            semiMaizDisponibles = 0;
        }
        semillaDeMaiz.setText("Semilla de Maiz: "+semiMaizDisponibles);
    }
    public int getSemDisponibles(){
        return semiMaizDisponibles;
    }
    public void setBrotesManzano(int modificarCantidad){
        brotesDeManzanDisponibles += modificarCantidad;
        if(brotesDeManzanDisponibles < 0){
            brotesDeManzanDisponibles = 0;
        }
        brotesDeManzano.setText("Brote de Manzano: "+brotesDeManzanDisponibles);
    }
    public int getBrotesDeManDisp(){
        return brotesDeManzanDisponibles;
    }
    public TamañoDeGranja getClaseTamaño(){
        return tamañoGranja;
    }
    public int getOroDisponible(){
        return oroDisponible;
    }
    public void modificarOro(int nuevoOro){
        oroDisponible = nuevoOro;
        if(oroDisponible < 0){
            oroDisponible = 0;
        }
        tienda.getMonedas().setText(String.valueOf(oroDisponible));
        monedasDeOro.setText(String.valueOf("Oro: "+oroDisponible));
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scrollPanel = new javax.swing.JScrollPane();
        panelPrincipal = new javax.swing.JPanel();
        tiempo1 = new javax.swing.JLabel();
        tiempo = new javax.swing.JLabel();
        granja = new javax.swing.JPanel();
        salud = new javax.swing.JLabel();
        comer = new javax.swing.JButton();
        botonTienda = new javax.swing.JButton();
        monedasDeOro = new javax.swing.JLabel();
        botonSembrarManzano = new javax.swing.JButton();
        botonSembrarMaiz = new javax.swing.JButton();
        semillaDeMaiz = new javax.swing.JLabel();
        brotesDeManzano = new javax.swing.JLabel();
        vender = new javax.swing.JButton();
        limpiarParcelas = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panelPrincipal.setBackground(new java.awt.Color(0, 0, 0));
        panelPrincipal.setPreferredSize(new java.awt.Dimension(1780, 1803));

        tiempo1.setFont(new java.awt.Font("Liberation Sans", 0, 48)); // NOI18N
        tiempo1.setText("0h : 0m : 0s");

        tiempo.setFont(new java.awt.Font("Liberation Sans", 0, 48)); // NOI18N
        tiempo.setText("0h : 0m : 0s");

        granja.setPreferredSize(new java.awt.Dimension(32767, 32767));

        javax.swing.GroupLayout granjaLayout = new javax.swing.GroupLayout(granja);
        granja.setLayout(granjaLayout);
        granjaLayout.setHorizontalGroup(
            granjaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, Short.MAX_VALUE, Short.MAX_VALUE)
        );
        granjaLayout.setVerticalGroup(
            granjaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1350, Short.MAX_VALUE)
        );

        salud.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        salud.setText("Salud");

        comer.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        comer.setText("Comer");
        comer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comerActionPerformed(evt);
            }
        });

        botonTienda.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonTienda.setText("Tienda");
        botonTienda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonTiendaActionPerformed(evt);
            }
        });

        monedasDeOro.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        monedasDeOro.setText("Oro: 100");

        botonSembrarManzano.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonSembrarManzanoActionPerformed(evt);
            }
        });

        botonSembrarMaiz.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonSembrarMaizActionPerformed(evt);
            }
        });

        semillaDeMaiz.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        semillaDeMaiz.setText("Semilla de Maiz: 0");

        brotesDeManzano.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        brotesDeManzano.setText("Brote de Manzano: 0");

        vender.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        vender.setText("Vender");
        vender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                venderActionPerformed(evt);
            }
        });

        limpiarParcelas.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        limpiarParcelas.setText("Limpiar Parcela");
        limpiarParcelas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                limpiarParcelasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelPrincipalLayout = new javax.swing.GroupLayout(panelPrincipal);
        panelPrincipal.setLayout(panelPrincipalLayout);
        panelPrincipalLayout.setHorizontalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelPrincipalLayout.createSequentialGroup()
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addGap(49, 49, 49)
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(botonSembrarManzano, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonSembrarMaiz, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelPrincipalLayout.createSequentialGroup()
                        .addContainerGap(19, Short.MAX_VALUE)
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(brotesDeManzano, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(semillaDeMaiz, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addComponent(granja, javax.swing.GroupLayout.PREFERRED_SIZE, 1350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(144, 144, 144))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelPrincipalLayout.createSequentialGroup()
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelPrincipalLayout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(salud, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(monedasDeOro, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(panelPrincipalLayout.createSequentialGroup()
                                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(tiempo1)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelPrincipalLayout.createSequentialGroup()
                                        .addGap(36, 36, 36)
                                        .addComponent(tiempo)
                                        .addGap(70, 70, 70)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(limpiarParcelas, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelPrincipalLayout.createSequentialGroup()
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(comer, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(115, 115, 115)
                                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(vender, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(botonTienda, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(179, 179, 179)))
                .addContainerGap())
        );
        panelPrincipalLayout.setVerticalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPrincipalLayout.createSequentialGroup()
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(salud, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelPrincipalLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(monedasDeOro, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(1, 1, 1)))
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addGap(128, 128, 128)
                        .addComponent(tiempo, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(botonTienda, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(comer))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(vender, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(limpiarParcelas)
                        .addGap(41, 41, 41)))
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addGap(278, 278, 278)
                        .addComponent(semillaDeMaiz, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(botonSembrarMaiz, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49)
                        .addComponent(brotesDeManzano, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(botonSembrarManzano, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelPrincipalLayout.createSequentialGroup()
                        .addGap(92, 92, 92)
                        .addComponent(granja, javax.swing.GroupLayout.PREFERRED_SIZE, 1350, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(5179, 5179, 5179)
                .addComponent(tiempo1, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        scrollPanel.setViewportView(panelPrincipal);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 1780, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 2100, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void comerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comerActionPerformed
        comida.getComerMaiz().setComer(true);
        comida.getComerMaiz().setVender(false);
        comida.getComerManzana().setComer(true);
        comida.getComerManzana().setVender(false);
        comida.setLocationRelativeTo(null);
        comida.setVisible(true);
        comida.opcionesDeAlimentos();
    }//GEN-LAST:event_comerActionPerformed

    private void botonTiendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonTiendaActionPerformed
        tienda.setLocationRelativeTo(null);
        tienda.setVisible(true);
    }//GEN-LAST:event_botonTiendaActionPerformed

    private void botonSembrarMaizActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonSembrarMaizActionPerformed
        botonSembrarMaiz.setEnabled(false);
        efecto = new Semillas(this, botonSembrarMaiz);
        efecto.usarParcela();
    }//GEN-LAST:event_botonSembrarMaizActionPerformed

    private void botonSembrarManzanoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonSembrarManzanoActionPerformed
        botonSembrarManzano.setEnabled(false);
        efecto = new Brotes(this, botonSembrarManzano);
        efecto.usarParcela();
    }//GEN-LAST:event_botonSembrarManzanoActionPerformed

    private void venderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_venderActionPerformed
        comida.getComerMaiz().setComer(false);
        comida.getComerMaiz().setVender(true);
        comida.getComerManzana().setComer(false);
        comida.getComerManzana().setVender(true);
    }//GEN-LAST:event_venderActionPerformed

    private void limpiarParcelasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limpiarParcelasActionPerformed
        MenuDePrecios menuPrecios = new MenuDePrecios(this);
        menuPrecios.inicializarComponentes();
        menuPrecios.setVisible(true);
    }//GEN-LAST:event_limpiarParcelasActionPerformed
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonSembrarMaiz;
    private javax.swing.JButton botonSembrarManzano;
    private javax.swing.JButton botonTienda;
    private javax.swing.JLabel brotesDeManzano;
    private javax.swing.JButton comer;
    private javax.swing.JPanel granja;
    private javax.swing.JButton limpiarParcelas;
    private javax.swing.JLabel monedasDeOro;
    private javax.swing.JPanel panelPrincipal;
    private javax.swing.JLabel salud;
    private javax.swing.JScrollPane scrollPanel;
    private javax.swing.JLabel semillaDeMaiz;
    private javax.swing.JLabel tiempo;
    private javax.swing.JLabel tiempo1;
    private javax.swing.JButton vender;
    // End of variables declaration//GEN-END:variables
    
    public void añadirComponentes(){
        barra.ubicarBarraDeVida(panelPrincipal);
        barra.setBounds(80, 100, 700, 50);
    }
    public void componentesDeCompra(EleccionCantidadCompra eleccionCompra){
        eleccionCompra.reiniciarCantidad();
        ImageIcon mas = new ImageIcon(getClass().getResource("/imagenes/tienda/mas.jpg"));
        eleccionCompra.getMas().setIcon(new ImageIcon(mas.getImage().getScaledInstance(eleccionCompra.getMas().getWidth(), eleccionCompra.getMas().getHeight(), Image.SCALE_SMOOTH)));
        ImageIcon menos = new ImageIcon(getClass().getResource("/imagenes/tienda/menos.jpg"));
        eleccionCompra.getMenos().setIcon(new ImageIcon(menos.getImage().getScaledInstance(eleccionCompra.getMenos().getWidth(), eleccionCompra.getMenos().getHeight(), Image.SCALE_SMOOTH)));
        eleccionCompra.setVisible(true);
    }
    
    public void inicializadorDelJuego (){
        tamañoGranja.tamaño();
    }
    
}
