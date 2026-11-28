
package com.mycompany.practica2_ps;

import Reportes.GuardarReportes;
import Buscaminas.Buscaminas;
import Hunting.Hunting;
import Reportes.ReportesSwing;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

public class LibreriaDeJuegos {
    
    private JFrame ventana;
    private JPanel panelPrincipal;
    private JLabel fondoMenuPrincipal;
    private Dimension pantalla;
    private JButton eleccionBuscaminas;
    private JButton eleccionHunting;
    private JButton reportes;
    private BotonRegresarAlMenu menu;
    private GuardarReportes reportesArchivo;
    private Buscaminas buscaminas;
    private Hunting hunting;
    private ReportesSwing reportesSwing;
    
    public LibreriaDeJuegos(){
        ventana = new JFrame("Practica 2");
    }
    public JFrame getVentana(){
        return ventana;
    }
    public Dimension getPantalla(){
        return pantalla;
    }
    
    public void juegos(){
        //Guarda los valore que tenga la pantalla
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        pantalla = toolkit.getScreenSize();
        
        //Asigna valores a la Ventana
        ventana.setSize(pantalla);
        ventana.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        ventana.getContentPane().setLayout(null);
        
        menuPrincipal(ventana);
        
        ventana.setVisible(true);
        
        reportesArchivo = new GuardarReportes();
        reportesArchivo.archivoReportes();
        menu = new BotonRegresarAlMenu(ventana, this);
        buscaminas = new Buscaminas(this, ventana, reportesArchivo);
        hunting = new Hunting(this, ventana, reportesArchivo);
        reportesSwing = new ReportesSwing(this);
    }
    
    public void menuPrincipal(JFrame ventana){
        
        //Creacion del menu principal
        reiniciarObjetos();
        ventana.getContentPane().removeAll();
        
        Font font = new Font("Arial", Font.PLAIN, 40);
        
        panelPrincipal = new JPanel();
        panelPrincipal.setSize(ventana.getSize());
        panelPrincipal.setLayout(null);
        panelPrincipal.setBackground(Color.BLACK);
        ventana.add(panelPrincipal);
        
        eleccionBuscaminas = new JButton("Buscaminas");
        eleccionBuscaminas.setBounds(350, 550, 300, 70);
        eleccionBuscaminas.setFont(font);
        panelPrincipal.add(eleccionBuscaminas);
        
        eleccionHunting = new JButton("Hunting");
        eleccionHunting.setBounds(1200, 550, 300, 70);
        panelPrincipal.add(eleccionHunting);
        eleccionHunting.setFont(font);
        
        reportes = new JButton("Reportes");
        reportes.setBounds(790, 750, 300, 70);
        reportes.setFont(font);
        panelPrincipal.add(reportes);
        
        
        eleccionBuscaminas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                buscaminas.pedirValoresAlJugador();
            }
        });
        
        
        eleccionHunting.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                hunting.pedirValoresAlJugador();
            }
        });
        
        
        reportes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                reportesSwing.reportes(ventana);
            }
        });
        
        //Colocacion de Imagen de Fondo
        ImageIcon fondo = new ImageIcon(getClass().getResource("/imagenes/menuPrincipal.jpg"));
        fondoMenuPrincipal = new JLabel();
        fondoMenuPrincipal.setSize(pantalla);
        fondoMenuPrincipal.setIcon(new ImageIcon(fondo.getImage().getScaledInstance(panelPrincipal.getWidth(), panelPrincipal.getHeight(), Image.SCALE_SMOOTH)));
        panelPrincipal.add(fondoMenuPrincipal);
        panelPrincipal.revalidate();
        panelPrincipal.repaint();
            
        ventana.revalidate();
        ventana.repaint();
        
    }
    
    private void reiniciarObjetos(){
        if(buscaminas != null){
            buscaminas = null;
            buscaminas = new Buscaminas(this, ventana, reportesArchivo);
        }
        if(hunting != null){
            hunting = null;
            hunting = new Hunting(this, ventana, reportesArchivo);
        }
    }
    
}
