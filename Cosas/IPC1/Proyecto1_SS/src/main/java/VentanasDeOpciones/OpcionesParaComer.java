
package VentanasDeOpciones;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoDeAnimal;
import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoDestazado;
import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoSinDestazar;
import CreacionesDelJugador.Animal;
import CreacionesDelJugador.Planta;
import Exceptions.CantidadException;
import MySpaceColony.VentanaMyColony;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class OpcionesParaComer extends OpcionesDePlantas {
    
    private int consumoPorClick;
    
    public OpcionesParaComer(VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones) {
        super(ventana, arreglos, ventanaOpciones);
        consumoPorClick = -1;
    }
    
    @Override
    public void agregarOpciones() {
        getVentanaOpciones().getEspacioParaOpciones().removeAll();
        botonesPlanta();
        botonesComidaAnimal();
        efectoBotonSalir();
    }

    @Override
    protected void efectoBoton(PlantillaOpcion plantilla, JButton boton, Planta planta) {
        plantilla.modificarCantidad(planta.obtenerUnidadesParaConsumir(getNumPartidaActual()));
        ActionListener comerPlanta = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    getVentana().getValidarRecurso().puedeConsumirse(planta.obtenerUnidadesParaConsumir(getNumPartidaActual()));
                    getRecursosPartida().actualizarValoresPlantaConsumo(consumoPorClick, planta);
                    getRecursosPartida().actualizarVida(planta.getValorRecuperacionVida());
                    getVentana().actualizarVida();
                    getVentana().getReportes().actualizarAlimentosConsumido();
                    plantilla.modificarCantidad(planta.obtenerUnidadesParaConsumir(getNumPartidaActual()));
                } catch (CantidadException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        boton.addActionListener(comerPlanta);
    }
    
    protected void efectoBoton(PlantillaOpcion plantilla, JButton boton, ProductoDeAnimal producto) {
        ActionListener comerAnimal = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    getVentana().getValidarRecurso().puedeConsumirse(producto.getCantidadDisponible());
                    producto.modificarCantidad(consumoPorClick);
                    getRecursosPartida().actualizarVida(producto.getValorRecuperacionVida());
                    getVentana().actualizarVida();
                    getVentana().getReportes().actualizarAlimentosConsumido();
                    plantilla.modificarCantidad(producto.getCantidadDisponible());
                } catch (CantidadException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        boton.addActionListener(comerAnimal);
    }
    
    private void botonesComidaAnimal() {
        for (int i = 0; i < getGallinas().length; i++) {
            if (getGallinas()[i] == null) {
                break;
            }
            
            ProductoSinDestazar productoSinDestazar = getGallinas()[i].getProductosSinDestazar()[0][getNumPartidaActual()];
            ProductoDestazado productoDestazado = getGallinas()[i].getProductosDestazados()[0][getNumPartidaActual()];
            
            PlantillaOpcion plantilla = crearPlantilla(getGallinas()[i].getNombre(), productoSinDestazar.getImagenIcono());
            plantilla.modificarCantidad(productoSinDestazar.getCantidadDisponible());
            efectoBoton(plantilla, plantilla.getBoton(), productoSinDestazar);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla);
            actualizarColumna();
            
            PlantillaOpcion plantilla2 = crearPlantilla(getGallinas()[i].getNombre(), productoDestazado.getImagenIcono());
            plantilla2.modificarCantidad(productoDestazado.getCantidadDisponible());
            efectoBoton(plantilla2, plantilla2.getBoton(), productoDestazado);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla2);
            actualizarColumna();
        }
        
        for (int i = 0; i < getVacas().length; i++) {
            if (getVacas()[i] == null) {
                break;
            }
            ProductoSinDestazar productoSinDestazar = getVacas()[i].getProductosSinDestazar()[0][getNumPartidaActual()];
            ProductoDestazado productoDestazado = getVacas()[i].getProductosDestazados()[0][getNumPartidaActual()];
            
            PlantillaOpcion plantilla = crearPlantilla(getVacas()[i].getNombre(), productoSinDestazar.getImagenIcono());
            plantilla.modificarCantidad(productoSinDestazar.getCantidadDisponible());
            efectoBoton(plantilla, plantilla.getBoton(), productoSinDestazar);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla);
            actualizarColumna();
            
            PlantillaOpcion plantilla2 = crearPlantilla(getVacas()[i].getNombre(), productoDestazado.getImagenIcono());
            plantilla2.modificarCantidad(productoDestazado.getCantidadDisponible());
            efectoBoton(plantilla2, plantilla2.getBoton(), productoDestazado);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla2);
            actualizarColumna();
        }
    }
    
    
}
