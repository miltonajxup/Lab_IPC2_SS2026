
package VentanasDeOpciones.CrianzaAnimales;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import CreacionesDelJugador.Animal;
import Exceptions.CantidadException;
import MySpaceColony.VentanaMyColony;
import VentanasDeOpciones.OpcionesDeAnimales;
import VentanasDeOpciones.PlantillaOpcion;
import VentanasDeOpciones.VentanaDeOpciones;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class OpcionesCriarAnimales extends OpcionesDeAnimales {

    public OpcionesCriarAnimales(VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones) {
        super(ventana, arreglos, ventanaOpciones);
    }

    @Override
    protected void efectoBoton(PlantillaOpcion plantilla, JButton boton, Animal animal) {
        ActionListener criarAnimal = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    getVentana().getValidarRecurso().puedeConsumirse(animal.obtenerCantidadCrias(getNumPartidaActual()));
                    getListenerFertil().setHabilitarCelda(true);
                    getListenerFertil().setAnimal(animal);
                    getVentanaOpciones().setVisible(false);
                } catch (CantidadException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        boton.addActionListener(criarAnimal);
    }
    
}
