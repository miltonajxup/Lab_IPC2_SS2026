/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DisposicionesDelAvion;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.io.Serializable;
import javax.swing.JButton;

/**
 *
 * @author millin-115
 */
public class LugarDelAvion implements Serializable {
    
    private final transient JButton botonLugar;
    private transient ActionListener listenerBoton;
    private boolean estaOcupado;
    private boolean estaSeleccionado;
    private boolean estaRecomendado;
    private int numeroDeAsiento;
    
    public LugarDelAvion () {
        this.botonLugar = new JButton();
        this.botonLugar.setPreferredSize(new Dimension(80, 80));
    }

    public JButton getBotonLugar() {
        return botonLugar;
    }
    
    public void setTextoBoton(String texto) {
        botonLugar.setText(texto);
        if (!texto.equals("Pasillo")) {
            botonLugar.setForeground(Color.white);
        }
    }
    
    public void agregarActionListener(ActionListener listener) {
        this.listenerBoton = listener;
        this.botonLugar.addActionListener(listenerBoton);
    }
    
    public void activarActionListener() {
        botonLugar.addActionListener(listenerBoton);
    }
    
    public void desactivarActionListener() {
        botonLugar.removeActionListener(listenerBoton);
    }
    
    public void eliminarListener() {
        this.botonLugar.removeActionListener(listenerBoton);
        this.listenerBoton = null;
    }
    
    public boolean getEstaOcupado() {
        return estaOcupado;
    }
    
    public void ocuparLugar(boolean estaOcupado) {
        this.estaOcupado = estaOcupado;
        if (estaOcupado) {
            this.botonLugar.setBackground(Color.red);
        } else {
            this.botonLugar.setBackground(Color.blue);
        }
    }
    
    public boolean getEstaRecomendado() {
        return estaRecomendado;
    }
    
    public void recomendarLugar(boolean recomendar) {
        this.estaRecomendado = recomendar;
        if (!estaOcupado) {
            if (recomendar) {
                botonLugar.setBackground(Color.yellow);
            } else {
                botonLugar.setBackground(Color.blue);
            }
        }
    }
    
    public boolean getEstaSeleccionado() {
        return estaSeleccionado;
    }
    
    public void seleccionarLugar(boolean seleccionar) {
        this.estaSeleccionado = seleccionar;
        if (!estaOcupado) {
            if (estaRecomendado && !seleccionar) {
                botonLugar.setBackground(Color.yellow);
            } else if (seleccionar) {
                botonLugar.setBackground(Color.green);
            } else if (!seleccionar) {
                botonLugar.setBackground(Color.blue);
            }
        }
    }
    
    public int getNumeroDeAsiento() {
        return numeroDeAsiento;
    }
    
    public void setNuemroDeAsiento(int numeroAsiento) {
        this.numeroDeAsiento = numeroAsiento;
    }
    
    public void inicializarComoPasillo(String texto) {
        setTextoBoton(texto);
    }
    
    public void inicializarComoAsiento(int numeroAsiento) {
        this.numeroDeAsiento = numeroAsiento;
        setTextoBoton(String.valueOf(numeroAsiento));
    }
    
}
