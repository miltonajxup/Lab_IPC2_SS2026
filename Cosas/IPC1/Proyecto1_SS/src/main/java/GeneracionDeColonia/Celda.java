
package GeneracionDeColonia;

import CreacionesDelJugador.Animal;
import CreacionesDelJugador.Planta;
import MySpaceColony.VentanaMyColony;
import java.awt.Image;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class Celda {
    
    private Celda celdaCompañero;
    private Thread hiloDelBoton;
    private JButton boton;
    private ActionListener listener;
    private JLabel imagenDelBoton;
    private Planta planta;
    private Animal animal;
    private int posicionX;
    private int posicionY;
    private boolean tieneExtractor;
    private boolean tienePlanta;
    private boolean tieneAnimal;
    private boolean limpiar;
    private boolean parcelaActivada;
    private int mejoraDeAbono;
    private int unidadesPorCosecha;
    
    public Celda(VentanaMyColony ventana, ImageIcon imagen, int posicionX, int posicionY) {
        boton = new JButton();
        imagenDelBoton = new JLabel();
        boton.setIcon(imagen);
        this.posicionX = posicionX;
        this.posicionY = posicionY;
        unidadesPorCosecha = 1;
    }
    
    public Celda getCompañero() {
        return celdaCompañero;
    }
    
    public void setCompañero(Celda celdaCompañero) {
        this.celdaCompañero = celdaCompañero;
    }

    public Thread getHiloDelBoton() {
        return hiloDelBoton;
    }

    public void setHiloDelBoton(Thread hiloDelBoton) {
        this.hiloDelBoton = hiloDelBoton;
    }
    
    public JButton getBoton() {
        return boton;
    }
    
    public ActionListener getListener() {
        return listener;
    }
    
    public void agregarListener(ActionListener listener) {
        this.listener = listener;
        boton.addActionListener(listener);
    }

    public JLabel getImgDelBoton() {
        return imagenDelBoton;
    }

    public void dimensionarLabelDelBoton() {
        boton.setLayout(null);
        imagenDelBoton.setBounds(10 ,10, boton.getWidth()-20, boton.getHeight()-20);
        boton.add(imagenDelBoton);
    }

    public Planta getPlanta() {
        return planta;
    }

    public void setPlanta(Planta planta) {
        this.planta = planta;
    }
    
    public Animal getAnimal() {
        return animal;
    }
    
    public void setAnimal(Animal animal) {
        this.animal = animal;
    }
    
    public int getPosicionX() {
        return posicionX;
    }
    
    public int getPosicionY() {
        return posicionY;
    }
    
    public void setTieneExtractor(boolean tieneExtractor) {
        this.tieneExtractor = tieneExtractor;
    }
    
    public boolean tieneExtractor() {
        return tieneExtractor;
    }

    public boolean tienePlanta() {
        return tienePlanta;
    }

    public void setTienePlanta(boolean tienePlanta) {
        this.tienePlanta = tienePlanta;
    }

    public boolean tieneAnimal() {
        return tieneAnimal;
    }

    public void setTieneAnimal(boolean animal) {
        this.tieneAnimal = animal;
    }

    public boolean limpiar() {
        return limpiar;
    }

    public void setLimpiar(boolean limpiar) {
        this.limpiar = limpiar;
    }
    
    public boolean tieneParcela() {
        return parcelaActivada;
    }
    
    public void setActivarParcela(boolean parcelaActivada) {
        this.parcelaActivada = parcelaActivada;
    }

    public int getMejoraDeAbono() {
        return mejoraDeAbono;
    }

    public void setMejoraDeAbono(int mejoraDeAbono) {
        this.mejoraDeAbono = mejoraDeAbono;
    }
    
    public int getUnidadesPorCosecha() {
        return unidadesPorCosecha;
    }
    
    public void setUnidadesPorCosecha(int unidadesPorCosecha) {
        this.unidadesPorCosecha = unidadesPorCosecha;
    }
    
    public void agregarImagen(String direccion) {
        ImageIcon imageIcon1 = new ImageIcon(getClass().getResource(direccion));
        Image imgSemilla = imageIcon1.getImage().getScaledInstance(boton.getWidth()-20, boton.getHeight()-20, Image.SCALE_SMOOTH);
        imagenDelBoton.setHorizontalAlignment(SwingConstants.CENTER);
        imagenDelBoton.setIcon(new ImageIcon(imgSemilla));
    }
    
}
