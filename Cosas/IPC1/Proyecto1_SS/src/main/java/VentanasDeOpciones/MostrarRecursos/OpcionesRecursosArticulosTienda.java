
package VentanasDeOpciones.MostrarRecursos;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import MySpaceColony.VentanaMyColony;
import VentanasDeOpciones.OpcionesDePlantas;
import VentanasDeOpciones.VentanaDeOpciones;

public class OpcionesRecursosArticulosTienda extends OpcionesDePlantas {

    public OpcionesRecursosArticulosTienda(VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones) {
        super(ventana, arreglos, ventanaOpciones);
    }

    @Override
    public void agregarOpciones() {
        getVentanaOpciones().getEspacioParaOpciones().removeAll();
        efectoBotonSalir();
        botonesAbonos();
        botonesComidaAnimales();
    }
    
}
