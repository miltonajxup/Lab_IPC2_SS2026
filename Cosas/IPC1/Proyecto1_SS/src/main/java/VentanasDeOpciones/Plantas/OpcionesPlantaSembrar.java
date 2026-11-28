
package VentanasDeOpciones.Plantas;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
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

public class OpcionesPlantaSembrar extends OpcionesDePlantas {
    
    public OpcionesPlantaSembrar(VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones) {
        super(ventana, arreglos, ventanaOpciones);
    }

    @Override
    protected void efectoBoton(PlantillaOpcion plantilla, JButton boton, Planta planta) {
        plantilla.modificarCantidad(planta.obtenerCantidadDeSemillas(getNumPartidaActual()));
        ActionListener listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sembrarPlantaGrano(planta);
            }
        };
        boton.addActionListener(listener);
    }
    
    public void sembrarPlantaGrano(Planta planta) {
        try {
            int semillasDisponibles = planta.obtenerCantidadDeSemillas(getNumPartidaActual());

            getVentana().getValidarRecurso().puedeConsumirse(semillasDisponibles, planta.getCantidadNecesariaParaSembrar(), planta.getNombreDeLaPlanta());
            getListenerFertil().setHabilitarCelda(true);
            getListenerFertil().setPlanta(planta); 
            getVentanaOpciones().setVisible(false);
        } catch (CantidadException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }
    
}
