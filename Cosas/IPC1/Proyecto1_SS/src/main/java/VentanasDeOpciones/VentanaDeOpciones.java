
package VentanasDeOpciones;

import RecursosDelFrontent.ColocarImagenEnBoton;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JPanel;

public class VentanaDeOpciones extends javax.swing.JFrame {
    
    private OpcionesDeVentana opcionesVentana;
    private ActionListener efectoBotonMenos;
    private ActionListener efectoBotonMas;
    
    public VentanaDeOpciones() {
        initComponents();
    }
    
    public void setOpcionesVentana(OpcionesDeVentana opcionesVentana) {
        this.opcionesVentana = opcionesVentana;
    }
    
    public JPanel getEspacioParaOpciones() {
        return espacioParaOpciones;
    }
    
    public JButton getBotonSalir() {
        return botonSalir;
    }
    
    public JButton getBotonMenos() {
        return botonMenos;
    }
    
    public JButton getBotonMas() {
        return botonMas;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoScrollPane = new javax.swing.JScrollPane();
        espacioParaOpciones = new javax.swing.JPanel();
        fondoParaTitulo = new javax.swing.JPanel();
        tituloComidas = new javax.swing.JLabel();
        botonSalir = new javax.swing.JButton();
        botonMas = new javax.swing.JButton();
        botonMenos = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        espacioParaOpciones.setLayout(null);
        fondoScrollPane.setViewportView(espacioParaOpciones);

        tituloComidas.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        tituloComidas.setText("Opciones Disponibles");

        botonSalir.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonSalir.setText("Salir");

        javax.swing.GroupLayout fondoParaTituloLayout = new javax.swing.GroupLayout(fondoParaTitulo);
        fondoParaTitulo.setLayout(fondoParaTituloLayout);
        fondoParaTituloLayout.setHorizontalGroup(
            fondoParaTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoParaTituloLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(tituloComidas, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(botonMenos, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(botonMas, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(botonSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        fondoParaTituloLayout.setVerticalGroup(
            fondoParaTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoParaTituloLayout.createSequentialGroup()
                .addGroup(fondoParaTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(fondoParaTituloLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(botonSalir)
                        .addGap(16, 16, 16))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, fondoParaTituloLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(fondoParaTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoParaTituloLayout.createSequentialGroup()
                                .addComponent(tituloComidas, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(botonMenos, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(botonMas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 818, Short.MAX_VALUE)
            .addComponent(fondoParaTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(fondoParaTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(fondoScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonMas;
    private javax.swing.JButton botonMenos;
    private javax.swing.JButton botonSalir;
    private javax.swing.JPanel espacioParaOpciones;
    private javax.swing.JPanel fondoParaTitulo;
    private javax.swing.JScrollPane fondoScrollPane;
    private javax.swing.JLabel tituloComidas;
    // End of variables declaration//GEN-END:variables
    
    public void ajustarTamaño() {
        espacioParaOpciones.setPreferredSize(new Dimension(800, 3000));
        mostrarBotones(false);
        colocarImagenes();
    }
    
    public void actualizarPanel() {
        espacioParaOpciones.removeAll();
        espacioParaOpciones.repaint();
        espacioParaOpciones.revalidate();
    }
    
    public void mostrarBotones(boolean mostrar) {
        botonMenos.setVisible(mostrar);
        botonMas.setVisible(mostrar);
    }
    
    private void colocarImagenes() {
        ColocarImagenEnBoton imagenBoton = new ColocarImagenEnBoton();
        String imagenMenos = "/imagenes/tienda/menos.jpg";
        imagenBoton.colocarImagenEnBoton(botonMenos, imagenMenos);
        String imagenMas = "/imagenes/tienda/mas.jpg";
        imagenBoton.colocarImagenEnBoton(botonMas, imagenMas);
    }
    
    public void modificarVentas() {
        eliminarListeners();
        ActionListener reducirVenta = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                opcionesVentana.efectoReducir();
            }
        };
        botonMenos.addActionListener(reducirVenta);
        efectoBotonMenos = reducirVenta;
        
        ActionListener aumentarVenta = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                opcionesVentana.efectoAumentar();
            }
        };
        botonMas.addActionListener(aumentarVenta);
        efectoBotonMas = aumentarVenta;
    }
    
    private void eliminarListeners() {
        botonMenos.removeActionListener(efectoBotonMenos);
        botonMas.removeActionListener(efectoBotonMas);
    }
     
    
}
