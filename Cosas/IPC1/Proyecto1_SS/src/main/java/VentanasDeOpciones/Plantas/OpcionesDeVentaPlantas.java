
package VentanasDeOpciones.Plantas;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import CreacionesDelJugador.Planta;
import Exceptions.CantidadException;
import MySpaceColony.VentanaMyColony;
import VentanasDeOpciones.OpcionesDePlantas;
import VentanasDeOpciones.PlantillaOpcion;
import VentanasDeOpciones.VentanaDeOpciones;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class OpcionesDeVentaPlantas extends OpcionesDePlantas {
    
    private int ventaPorClick;
    private final int multiplicadorPorVender;

    public OpcionesDeVentaPlantas(VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones) {
        super(ventana, arreglos, ventanaOpciones);
        ventaPorClick = 1;
        multiplicadorPorVender = 3;
    }
    
    @Override
    public void agregarOpciones() {
        getVentanaOpciones().getEspacioParaOpciones().removeAll();
        getVentanaOpciones().mostrarBotones(true);
        botonesPlanta();
        efectoBotonSalir();
    }

    @Override
    protected void efectoBoton(PlantillaOpcion plantilla, JButton boton, Planta planta) {
        plantilla.modificarCantidad(planta.obtenerUnidadesParaConsumir(getNumPartidaActual()));
        colocarPrecio(plantilla, planta);
        ActionListener efectoVender = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int valorDeVenta = planta.getCostoPorSemilla()*planta.getCantidadNecesariaParaSembrar()*multiplicadorPorVender;
                    getVentana().getValidarRecurso().puedeConsumirse(planta.obtenerUnidadesParaConsumir(getNumPartidaActual()), ventaPorClick, planta.getNombreDeLaPlanta());
                    getRecursosPartida().actualizarValoresPlantaConsumo(-ventaPorClick, planta);
                    getRecursosPartida().aumentarCreditos(valorDeVenta);
                    getVentana().actualizarCreditos(getRecursosPartida().getCreditos());
                    getVentana().getReportes().actualizarCreditosGenerados(valorDeVenta);
                    plantilla.modificarCantidad(planta.obtenerUnidadesParaConsumir(getNumPartidaActual()));
                } catch (CantidadException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        boton.addActionListener(efectoVender);
    }

    @Override
    protected void colocarPrecio(PlantillaOpcion plantilla, Planta planta) {
        plantilla.getBoton().setLayout(null);
        JLabel precio = new JLabel();
        precio.setBounds(0, 0, 250, 50);
        precio.setFont(new Font("Arial", Font.BOLD, 20));
        precio.setForeground(Color.RED);
        precio.setText("Valor : "+planta.getCostoPorSemilla()*planta.getCantidadNecesariaParaSembrar()*multiplicadorPorVender+" creditos");
        plantilla.getBoton().add(precio);
    }

    @Override
    protected void efectoReducir() {
        try {
            verificarCantidad();
            ventaPorClick--;
        } catch (CantidadException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }

    @Override
    protected void efectoAumentar() {
        ventaPorClick++;
    }
    
    private void verificarCantidad() throws CantidadException {
        if (ventaPorClick <= 1) {
            throw new CantidadException("No puedes vender menos de una unidad");
        }
    }
    
}
