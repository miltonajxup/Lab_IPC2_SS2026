
package VentanasDeOpciones.Animales;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import ArreglosExtrasDeOpciones.ArticuloDeTienda;
import CreacionesDelJugador.Animal;
import CreacionesDelJugador.Planta;
import Exceptions.ElementoDuplicadoException;
import MySpaceColony.VentanaMyColony;
import VentanasDeOpciones.OpcionesDePlantas;
import VentanasDeOpciones.PlantillaOpcion;
import VentanasDeOpciones.VentanaDeOpciones;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class OpcionesComidasAutomaticas extends OpcionesDePlantas {
    
    private VentanaComidasAutomaticas ventanaComidas;
    private AlimentosAutomaticos alimentosAutomaticos;
    private int posicionOriginalX;
    private int posicionOriginalY;

    public OpcionesComidasAutomaticas(VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones, AlimentosAutomaticos alimentosAutomaticos) {
        super(ventana, arreglos, ventanaOpciones);
        this.alimentosAutomaticos = alimentosAutomaticos;
        ventanaComidas = alimentosAutomaticos.getVentanaComidasAutomaticas();
    }

    @Override
    public void agregarOpciones() {
        getVentanaOpciones().getEspacioParaOpciones().removeAll();
        efectoBotonSalir();
        botonesPlanta();
        botonesComidaAnimales();
        arreglarVentana();
    }
    
    private void arreglarVentana() {
        moverVentana();
        agregarOpcionesElegidas();
        ventanaComidas.iniciarVentana();
    }
    
    @Override
    protected void efectoBoton(PlantillaOpcion plantilla, JButton boton, Planta planta) {
        plantilla.modificarCantidad(planta.obtenerUnidadesParaConsumir(getNumPartidaActual()));
        ActionListener seleccion = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    PlantillaDeOpcionesAutomaticas plantillaAutomatica = new PlantillaDeOpcionesAutomaticas();
                    alimentosAutomaticos.agregarAlimento(planta, plantillaAutomatica);
                    plantillaAutomatica.actualizarLabel(planta.getNombreDeLaPlanta(), planta.obtenerUnidadesParaConsumir(getNumPartidaActual()));
                    ventanaComidas.getFondoOpcionesAutomaticas().add(plantillaAutomatica);
                    ventanaComidas.actualizarPanel();
                    efectoBotonEliminar(plantillaAutomatica, plantillaAutomatica.getBotonEliminar(), planta);
                } catch (ElementoDuplicadoException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        boton.addActionListener(seleccion);
    }

    @Override
    protected void efectoBoton(PlantillaOpcion plantilla, JButton boton, ArticuloDeTienda articulo) {
        ActionListener seleccion = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    PlantillaDeOpcionesAutomaticas plantillaAutomatica = new PlantillaDeOpcionesAutomaticas();
                    alimentosAutomaticos.agregarAlimento(articulo, plantillaAutomatica);
                    plantillaAutomatica.actualizarLabel(articulo.getNombre(), articulo.getUnidadesExistentes());
                    ventanaComidas.getFondoOpcionesAutomaticas().add(plantillaAutomatica);
                    ventanaComidas.actualizarPanel();
                    efectoBotonEliminar(plantillaAutomatica, plantillaAutomatica.getBotonEliminar(), articulo);
                } catch (ElementoDuplicadoException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        boton.addActionListener(seleccion);
    }
    
    private void moverVentana() {
        posicionOriginalX = getVentanaOpciones().getX();
        posicionOriginalY = getVentanaOpciones().getY();
        getVentanaOpciones().setLocation(posicionOriginalX-270, posicionOriginalY);
    }
    
    
    private void agregarOpcionesElegidas() {
        int posicionX = getVentanaOpciones().getX() + getVentanaOpciones().getWidth();
        ventanaComidas.setLocation(posicionX, posicionOriginalY);
        ventanaComidas.setVisible(true);
    }
    
    private void regresarVentana() {
        getVentanaOpciones().setLocation(posicionOriginalX, posicionOriginalY);
    }
    
    @Override
    protected void efectoBotonSalir() {
        ActionListener salir = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getVentanaOpciones().setVisible(false);
                ventanaComidas.setVisible(false);
                regresarVentana();
                getVentanaOpciones().getBotonSalir().removeActionListener(this);
            }
        };
        getVentanaOpciones().getBotonSalir().addActionListener(salir);
    }
    
    private void efectoBotonEliminar(PlantillaDeOpcionesAutomaticas plantilla, JButton boton, Planta planta) {
        ActionListener eliminar = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                alimentosAutomaticos.eliminarAlimento(planta);
                ventanaComidas.getFondoOpcionesAutomaticas().remove(plantilla);
                ventanaComidas.actualizarPanel();
            }
        };
        boton.addActionListener(eliminar);
    }
    
    private void efectoBotonEliminar(PlantillaDeOpcionesAutomaticas plantilla, JButton boton, ArticuloDeTienda articulo) {
        ActionListener eliminar = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                alimentosAutomaticos.eliminarAlimento(articulo);
                ventanaComidas.getFondoOpcionesAutomaticas().remove(plantilla);
                ventanaComidas.actualizarPanel();
            }
        };
        boton.addActionListener(eliminar);
    }
    
}
