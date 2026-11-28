
package VentanasDeOpciones.Plantas;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import CreacionesDelJugador.Planta;
import Exceptions.CantidadException;
import Exceptions.CreditosException;
import MySpaceColony.VentanaMyColony;
import VentanasDeOpciones.OpcionesDePlantas;
import VentanasDeOpciones.PlantillaOpcion;
import VentanasDeOpciones.VentanaDeOpciones;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class OpcionesDeCompraPlantas extends OpcionesDePlantas {
    
    private int compraPorClick;
    
    public OpcionesDeCompraPlantas(VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones) {
        super(ventana, arreglos, ventanaOpciones);
        compraPorClick = 1;
    }
    
    @Override
    public void agregarOpciones() {
        getVentanaOpciones().actualizarPanel();
        getVentanaOpciones().mostrarBotones(true);
        botonesPlanta();
        efectoBotonSalir();
    }
    
    @Override
    protected void efectoBoton(PlantillaOpcion plantilla, JButton boton, Planta planta) {
        plantilla.modificarCantidad(planta.obtenerCantidadDeSemillas(getNumPartidaActual()));
        colocarPrecio(plantilla, planta);
        ActionListener listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    getRecursosPartida().gastarCreditos(planta.getCostoPorSemilla()*compraPorClick);
                    getRecursosPartida().modificacionDeValoresSemilla(compraPorClick, planta);
                    getVentana().actualizarCreditos(getRecursosPartida().getCreditos());
                    plantilla.modificarCantidad(planta.obtenerCantidadDeSemillas(getNumPartidaActual()));
                    actualizarReportes(planta);
                } catch (CreditosException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        boton.addActionListener(listener);
    }
    
    private void actualizarReportes(Planta planta) {
        planta.modificarSemillasSemillasAdquiridas(compraPorClick);
        getVentana().getReportes().calcularSemillasTotales();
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
    
    private void verificarCantidad() throws CantidadException {
        if (compraPorClick <= 1) {
            throw new CantidadException("No puedes comprar menos de una unidad");
        }
    }
    
}
