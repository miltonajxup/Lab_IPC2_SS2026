
package VentanasDeOpciones.CrianzaAnimales;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import CreacionesDelJugador.Animal;
import Exceptions.CantidadException;
import Exceptions.CreditosException;
import MySpaceColony.VentanaMyColony;
import VentanasDeOpciones.OpcionesDeAnimales;
import VentanasDeOpciones.PlantillaOpcion;
import VentanasDeOpciones.VentanaDeOpciones;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class OpcionesComprarAnimales extends OpcionesDeAnimales {

    private int compraPorClick;
    
    public OpcionesComprarAnimales(VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones) {
        super(ventana, arreglos, ventanaOpciones);
        compraPorClick = 1;
    }

    @Override
    public void agregarOpciones() {
        getVentanaOpciones().getEspacioParaOpciones().removeAll();
        getVentanaOpciones().mostrarBotones(true);
        efectoBotonSalir();
        botonesAnimales();
    }
    
    @Override
    protected void efectoBoton(PlantillaOpcion plantilla, JButton boton, Animal animal) {
        colocarPrecio(plantilla, animal);
        ActionListener comprarCrias = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    getRecursosPartida().gastarCreditos(compraPorClick*animal.getPrecioCria());
                    getVentana().actualizarCreditos(getRecursosPartida().getCreditos());
                    getRecursosPartida().modificacionDeValoreCrias(compraPorClick, animal);
                    plantilla.modificarCantidad(animal.obtenerCantidadCrias(getNumPartidaActual()));
                    actualizarReportes(animal);
                } catch (CreditosException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        boton.addActionListener(comprarCrias);
    }
    
    private void actualizarReportes(Animal animal) {
        animal.actualizarCriasAdquiridas();
        getVentana().getReportes().calcularCriasTotales();
    }

    @Override
    protected void efectoReducir() {
        try {
            verificarCantidad();
            compraPorClick--;
        } catch (CantidadException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }

    @Override
    protected void efectoAumentar() {
        compraPorClick++;
    }
    
    protected void verificarCantidad() throws CantidadException {
        if (compraPorClick <= 1) {
            throw new CantidadException("No puedes vender menos de una unidad");
        }
    }

    
}
