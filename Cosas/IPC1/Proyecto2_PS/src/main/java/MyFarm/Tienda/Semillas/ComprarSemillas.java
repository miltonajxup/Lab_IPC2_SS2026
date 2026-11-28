
package MyFarm.Tienda.Semillas;

import MyFarm.MyFarm;
import MyFarm.Tienda.Tienda;

public class ComprarSemillas extends javax.swing.JFrame {
    
    private MyFarm myFarm;
    private Tienda tienda;
    private Maiz maiz;
    private Manzano manzano;
    
    public ComprarSemillas(MyFarm myFarm, Tienda tienda) {
        initComponents();
        this.myFarm = myFarm;
        this.tienda = tienda;
        maiz = new Maiz(myFarm, tienda, this);
        manzano = new Manzano(myFarm, tienda, this);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scrollPane = new javax.swing.JScrollPane();
        panelCompSemillas = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        panelCompSemillas.setLayout(new java.awt.GridLayout());
        scrollPane.setViewportView(panelCompSemillas);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel panelCompSemillas;
    private javax.swing.JScrollPane scrollPane;
    // End of variables declaration//GEN-END:variables
    
    public void añadirComponentes(){
        this.setLocationRelativeTo(null);
        maiz.añadirImagen();
        panelCompSemillas.add(maiz);
        manzano.añadirImagen();
        panelCompSemillas.add(manzano);
        panelCompSemillas.repaint();
    }
    
}
