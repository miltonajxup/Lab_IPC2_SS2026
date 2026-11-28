
package VentanasDeOpciones.Plantas;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import ArreglosExtrasDeOpciones.ArticuloDeTienda;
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

public class OpcionesComprarArticuloTienda extends OpcionesDePlantas {
    
    private boolean abonos;
    private boolean comidasAnimales;
    private int compraPorClick;
    
    public OpcionesComprarArticuloTienda(VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones,
            boolean abonos, boolean comidasAnimales) {
        super(ventana, arreglos, ventanaOpciones);
        this.abonos = abonos;
        this.comidasAnimales = comidasAnimales;
        compraPorClick = 1;
    }

    @Override
    public void agregarOpciones() {
        getVentanaOpciones().actualizarPanel();
        getVentanaOpciones().mostrarBotones(true);
        efectoBotonSalir();
        if (abonos) {
            botonesAbonos();
        } else if (comidasAnimales) {
            botonesComidaAnimales();
        }
    }

    @Override
    protected void efectoBoton(PlantillaOpcion plantilla, JButton boton, ArticuloDeTienda articulo) {
        colocarPrecio(plantilla, articulo);
        ActionListener comprarAbono = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    getRecursosPartida().gastarCreditos(compraPorClick*articulo.getCosto());
                    getVentana().actualizarCreditos(getRecursosPartida().getCreditos());
                    articulo.modificarUnidadesExistentes(compraPorClick);
                    plantilla.modificarCantidad(articulo.getUnidadesExistentes());
                } catch (CreditosException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        boton.addActionListener(comprarAbono);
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
