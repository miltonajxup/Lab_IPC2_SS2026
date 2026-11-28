
package VentanasDeOpciones.Animales;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import ArreglosExtrasDeOpciones.ArticuloDeTienda;
import CreacionesDelJugador.Planta;
import Exceptions.CantidadException;
import MySpaceColony.VentanaMyColony;
import VentanasDeOpciones.OpcionesDePlantas;
import VentanasDeOpciones.PlantillaOpcion;
import VentanasDeOpciones.VentanaDeOpciones;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class OpcionesAlimentarAnimales extends OpcionesDePlantas {
    
    public OpcionesAlimentarAnimales(VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones) {
        super(ventana, arreglos, ventanaOpciones);
    }

    @Override
    public void agregarOpciones() {
        getVentanaOpciones().getEspacioParaOpciones().removeAll();
        efectoBotonSalir();
        botonesPlanta();
        botonesComidaAnimales();
    }

    @Override
    protected void efectoBoton(PlantillaOpcion plantilla, JButton boton, Planta planta) {
        plantilla.modificarCantidad(planta.obtenerUnidadesParaConsumir(getNumPartidaActual()));
        ActionListener listenerAlimentar = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    getVentana().getValidarRecurso().puedeConsumirse(planta.obtenerUnidadesParaConsumir(getNumPartidaActual()));
                    getListenerFertil().activarAlimentar(true, planta);
                    getVentanaOpciones().setVisible(false);
                } catch (CantidadException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        boton.addActionListener(listenerAlimentar);
    }

    @Override
    protected void efectoBoton(PlantillaOpcion plantilla, JButton boton, ArticuloDeTienda articulo) {
        ActionListener listenerAlimentar = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    getVentana().getValidarRecurso().puedeConsumirse(articulo.getUnidadesExistentes());
                    getListenerFertil().activarAlimentar(true, articulo);
                    getVentanaOpciones().setVisible(false);
                } catch (CantidadException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        boton.addActionListener(listenerAlimentar);
    }
    
}
