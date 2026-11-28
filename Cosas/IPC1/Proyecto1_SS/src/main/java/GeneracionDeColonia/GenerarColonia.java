
package GeneracionDeColonia;

import CreacionDeListeners.CreacionDeListener;
import CreacionDeListeners.ListenerLimpiarTodo;
import CreacionDeListeners.Fertil.ListenersDeFertil;
import CreacionDeListeners.Acuifero.ListenerAcuifero;
import Exceptions.ColoniaException;
import Exceptions.CreditosException;
import MySpaceColony.VentanaMyColony;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class GenerarColonia {
    
    private VentanaMyColony ventana;
    private ColaDeCoordenadas colaCoordenadasSiembra;
    private ColaDeCoordenadas colaCoordenadasLimpieza;
    private CreacionDeListener listenerDeFertil;
    private CreacionDeListener listenerDeAcuifero;
    private Celda[][] colonia;
    private JPanel panel;
    private final int inicioX;
    private final int inicioY;
    private final int tamañoBtn;
    private int ultimaPosicionX;
    private int ultimaPosicionY;
    private int cantidadDeCeldasFertil;

    public GenerarColonia(VentanaMyColony ventana, JPanel panel) {
        this.ventana = ventana;
        listenerDeFertil = new ListenersDeFertil(ventana);
        listenerDeAcuifero = new ListenerAcuifero(ventana);
        colonia = new Celda[15][15];
        this.panel = panel;
        inicioX = 50;
        inicioY = 50;
        tamañoBtn = 90;
        ultimaPosicionX = 0;
        ultimaPosicionY = 0;
        cantidadDeCeldasFertil = 0;
    }
    
    public ColaDeCoordenadas getColaCoordenadasSiembra() {
        return colaCoordenadasSiembra;
    }
    
    public CreacionDeListener getListenerCeldasFertil() {
        return listenerDeFertil;
    }
    
    public CreacionDeListener getListenerCeldasAcuifero() {
        return listenerDeAcuifero;
    }
    
    public Celda[][] getColonia() {
        return colonia;
    }
    
    public void activarLimpieza() {
        listenerDeFertil.setActivarLimpieza(true);
        listenerDeAcuifero.setActivarLimpieza(true);
    }
    
    public void desactivarLimpieza() {
        listenerDeFertil.setActivarLimpieza(false);
        listenerDeAcuifero.setActivarLimpieza(false);
    }
    
    public void generarColonia() {
        String tipoDeCelda;
        ImageIcon icono;
        
        for (int i = 0; i < colonia.length; i++) {
            for (int j = 0; j < colonia[0].length; j++) {
                tipoDeCelda = celdaAleatoria();
                icono = imagenDeCelda(tipoDeCelda);
                colonia[i][j] = new Celda(ventana, icono, j, i);
                colonia[i][j].getBoton().setBounds(inicioX+(tamañoBtn*j), inicioY+(tamañoBtn*i), tamañoBtn, tamañoBtn);
                colonia[i][j].dimensionarLabelDelBoton();
                if ("Fertil".equals(tipoDeCelda)) {
                    cantidadDeCeldasFertil++;
                    listenerDeFertil.crearListenerPrincipal(colonia[i][j]);
                } else if ("Acuifero".equals(tipoDeCelda)){
                    listenerDeAcuifero.crearListenerPrincipal(colonia[i][j]);
                }
            }
        }
        
        crearColasDeCoordenadas();
        
        agregarActionListenerLimpiarTodo();
        
    }
    
    public void añadirCelda(int cantidad) throws ColoniaException {
        if (ultimaPosicionX == colonia.length) {
            throw new ColoniaException("Ya tienes las celdas maximas, no puedes comprar mas");
        }
        int celdasAgregadas = 0;
        int i = ultimaPosicionY;
        int j = ultimaPosicionX;
        while (celdasAgregadas < cantidad) {
            
            panel.add(colonia[i][j].getBoton());
            if (i == j) {
                i = 0;
                j++;
            } else if ((i+1) == j) {
                i++;
                j = 0;
            } else if (i < j) {
                i++;
            } else {
                j++;
            }
            ultimaPosicionY = i;
            ultimaPosicionX = j;
            celdasAgregadas++;
            panel.repaint();
        }
        
    }
    
    private String celdaAleatoria() {
        Random random = new Random();
        int celda = random.nextInt(100);
        String tipoDeCelda;
        if (celda < 40) {
            tipoDeCelda = "Fertil";
        } else if (celda >= 40 && celda < 75) {
            tipoDeCelda = "Acuifero";
        } else {
            tipoDeCelda = "Arido";
        }
        return tipoDeCelda;
    }
    
    private ImageIcon imagenDeCelda(String celda) {
        ImageIcon original = null;
        if ("Fertil".equals(celda)) {
            original = new ImageIcon(getClass().getResource("/imagenes/granja/cesped.png"));
        } else if ("Acuifero".equals(celda)) {
            original = new ImageIcon(getClass().getResource("/imagenes/granja/agua.png"));
        } else if ("Arido".equals(celda)) {
            original = new ImageIcon(getClass().getResource("/imagenes/granja/arido.png"));
        }
        Image imagen = original.getImage().getScaledInstance(tamañoBtn, tamañoBtn, Image.SCALE_SMOOTH);
        ImageIcon redimensionado = new ImageIcon(imagen);
        return redimensionado;
    }
    
    private void crearColasDeCoordenadas() {
        colaCoordenadasSiembra = new ColaDeCoordenadas(cantidadDeCeldasFertil);
        ((ListenersDeFertil)listenerDeFertil).setColaCoordenadasSiembra(colaCoordenadasSiembra);
        colaCoordenadasLimpieza = new ColaDeCoordenadas(cantidadDeCeldasFertil);
        ((ListenersDeFertil)listenerDeFertil).setColaCoordenadasLimpieza(colaCoordenadasLimpieza);
    }
    
    private void agregarActionListenerLimpiarTodo() {
        ListenerLimpiarTodo listenerLimpiarTodo = new ListenerLimpiarTodo(colonia, colaCoordenadasLimpieza, ((ListenersDeFertil)listenerDeFertil), ventana.getGestorDeRecursos());
        listenerLimpiarTodo.agregarEfectoDeLimpiezaTotal(ventana.getBotonLimpiarTodo());
    }
    
    public void bloquearBotones(boolean botonesActivados) {
        for (int i = 0; i < colonia.length; i++) {
            for (int j = 0; j < colonia[0].length; j++) {
                colonia[i][j].getBoton().setEnabled(botonesActivados);
            }
        }
    }
    
}
