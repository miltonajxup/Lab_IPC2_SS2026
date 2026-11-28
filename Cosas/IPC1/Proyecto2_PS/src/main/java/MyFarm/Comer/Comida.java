
package MyFarm.Comer;

import MyFarm.MyFarm;

public class Comida extends javax.swing.JFrame {
    
    private MyFarm myFarm;
    private ComerMaiz comerMaiz;
    private ComerManzana comerManzana;
    private boolean comer;
    private boolean vender;
    
    public Comida(MyFarm myFarm) {
        initComponents();
        comerMaiz = new ComerMaiz(myFarm);
        comerManzana = new ComerManzana(myFarm);
    }
    public boolean getComer(){
        return comer;
    }
    public boolean getVender(){
        return vender;
    }
    public ComerMaiz getComerMaiz(){
        return comerMaiz;
    }
    public ComerManzana getComerManzana(){
        return comerManzana;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scrollPane = new javax.swing.JScrollPane();
        panelComer = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        panelComer.setLayout(new java.awt.GridLayout());
        scrollPane.setViewportView(panelComer);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 1000, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel panelComer;
    private javax.swing.JScrollPane scrollPane;
    // End of variables declaration//GEN-END:variables
    
    public void opcionesDeAlimentos(){
        comerMaiz.añadirImagen();
        panelComer.add(comerMaiz);
        comerManzana.añadirImagen();
        panelComer.add(comerManzana);
    }
    
}
