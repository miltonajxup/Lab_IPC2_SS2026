
package VentanasDeOpciones.Plantas;

import ArreglosExtrasDeOpciones.Abono;
import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import ArreglosExtrasDeOpciones.ArticuloDeTienda;
import Exceptions.CantidadException;
import MySpaceColony.VentanaMyColony;
import VentanasDeOpciones.OpcionesDePlantas;
import VentanasDeOpciones.PlantillaOpcion;
import VentanasDeOpciones.VentanaDeOpciones;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class OpcionesGastarAbono extends OpcionesDePlantas {
    
    public OpcionesGastarAbono (VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones) {
        super(ventana, arreglos, ventanaOpciones);
    }

    @Override
    public void agregarOpciones() {
        getVentanaOpciones().getEspacioParaOpciones().removeAll();
        efectoBotonSalir();
        botonesAbonos();
    }

    @Override
    protected void efectoBoton(PlantillaOpcion plantilla, JButton boton, ArticuloDeTienda articulo) {
        ActionListener gastarAbono = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    getVentana().getValidarRecurso().puedeConsumirse(articulo.getUnidadesExistentes());
                    getListenerFertil().setHabilitarParcela(true);
                    getListenerFertil().setHabilitarAbono(true);
                    getListenerFertil().setAbono(((Abono)articulo));
                    getVentanaOpciones().setVisible(false);
                } catch (CantidadException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        boton.addActionListener(gastarAbono);
    }
    
}
