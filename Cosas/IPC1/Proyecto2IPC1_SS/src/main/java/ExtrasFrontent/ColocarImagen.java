/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExtrasFrontent;

import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

/**
 *
 * @author millin-115
 */
public class ColocarImagen {
    
    public void colocarImagen(String direccionImagen, JButton boton) {
        ImageIcon imageIcon = new ImageIcon(getClass().getResource(direccionImagen));
        Image icon = imageIcon.getImage().getScaledInstance(boton.getWidth(), boton.getHeight(), Image.SCALE_SMOOTH);
        boton.setIcon(new ImageIcon(icon));
    }
    
    public void colocarImagen(String direccionImagen, JLabel label, int width, int height) {
        ImageIcon imageIcon = new ImageIcon(getClass().getResource(direccionImagen));
        Image icon = imageIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        label.setIcon(new ImageIcon(icon));
    }
    
}
