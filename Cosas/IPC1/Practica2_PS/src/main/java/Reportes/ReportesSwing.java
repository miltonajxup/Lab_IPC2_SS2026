
package Reportes;

import com.mycompany.practica2_ps.BotonRegresarAlMenu;
import com.mycompany.practica2_ps.LibreriaDeJuegos;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

public class ReportesSwing {
    
    private JPanel panelReportes;
    private JTextArea areaReportes;
    private LibreriaDeJuegos menu;
    
    public ReportesSwing (LibreriaDeJuegos menu){
        this.menu = menu;
    }
    
    public void setAreaReportes(String reportes){
        try {
            areaReportes.append(reportes+"\n");
        } catch (NullPointerException e) {
        }
    }
    
    public void reportes(JFrame ventana){
        ventana.getContentPane().removeAll();
        
        panelReportes = new JPanel();
        panelReportes.setSize(ventana.getSize());
        panelReportes.setBackground(Color.BLACK);
        panelReportes.setLayout(null);
        
        ventana.add(panelReportes);
        
        titulo(ventana.getSize(), 50);
        añadirReportes(ventana.getSize());
        BotonRegresarAlMenu regresar = new BotonRegresarAlMenu(ventana, menu);
        regresar.botonRegresarAlMenu(panelReportes);
        
        ventana.revalidate();
        ventana.repaint();
        GuardarReportes reportesGuardados = new GuardarReportes();
        reportesGuardados.leerArchivo(this);
    }
    
    private void titulo(Dimension pantalla, int altura){
        JLabel tituloJuego = new JLabel("REPORTES");
        tituloJuego.setFont(new Font ("Arial", Font.PLAIN, 85));
        tituloJuego.setBounds(0, altura, pantalla.width, 100);
        tituloJuego.setForeground(Color.WHITE);
        tituloJuego.setHorizontalAlignment(SwingConstants.CENTER);
        panelReportes.add(tituloJuego);
    }
    
    private void añadirReportes(Dimension pantalla){
        areaReportes = new JTextArea();
        areaReportes.setFont(new Font("Arial", Font.PLAIN, 30));
        int width = pantalla.width/2;
        int height = pantalla.height/2+pantalla.height/6;
        areaReportes.setSize(width, height);
        int x = pantalla.width/2 - areaReportes.getWidth()/2;
        int y = pantalla.height/2 - areaReportes.getHeight()/2;
        areaReportes.setBounds(x, y, width, height);
        areaReportes.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(areaReportes);
        scrollPane.setBounds(x, y, width, height);
        scrollPane.revalidate();
        scrollPane.repaint();
        panelReportes.add(scrollPane);
        panelReportes.revalidate();
        panelReportes.repaint();
    }
}
