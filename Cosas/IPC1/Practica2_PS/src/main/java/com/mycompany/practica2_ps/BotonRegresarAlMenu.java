
package com.mycompany.practica2_ps;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class BotonRegresarAlMenu {
    
    private JFrame ventana;
    private LibreriaDeJuegos menu;
    
    public BotonRegresarAlMenu(JFrame ventana, LibreriaDeJuegos menu){
        this.ventana = ventana;
        this.menu = menu;
    }
    
    public void botonRegresarAlMenu(JPanel panel){
        Font font = new Font("Arial", Font.PLAIN, 25);
        JButton boton = new JButton("Regresar al menu");
        boton.setFont(font);
        boton.setBounds(ventana.getWidth()-400, ventana.getHeight()-150, 250, 30);
        panel.add(boton);
        
        boton.addActionListener( new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                menu.menuPrincipal(ventana);
            }
        });
    }
    
}
