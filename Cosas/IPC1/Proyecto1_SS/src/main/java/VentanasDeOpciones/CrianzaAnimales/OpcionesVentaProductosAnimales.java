
package VentanasDeOpciones.CrianzaAnimales;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoDeAnimal;
import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoDestazado;
import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoSinDestazar;
import CreacionesDelJugador.Animal;
import Exceptions.CantidadException;
import MySpaceColony.VentanaMyColony;
import VentanasDeOpciones.OpcionesDeAnimales;
import VentanasDeOpciones.PlantillaOpcion;
import VentanasDeOpciones.VentanaDeOpciones;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class OpcionesVentaProductosAnimales extends OpcionesDeAnimales {

    private int ventaPorClick;
    
    public OpcionesVentaProductosAnimales(VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones) {
        super(ventana, arreglos, ventanaOpciones);
        ventaPorClick = 15;
    }

    @Override
    public void agregarOpciones() {
        getVentanaOpciones().getEspacioParaOpciones().removeAll();
        getVentanaOpciones().mostrarBotones(true);
        efectoBotonSalir();
        botonesAnimales();
    }
    
    @Override
    protected void botonesAnimales() {
        for (int i = 0; i < getGallinas().length; i++) {
            if (getGallinas()[i] == null) {
                break;
            }
            opcionesDeTodosLosProductos(getGallinas()[i]);
        }
        
        for(int i = 0; i < getVacas().length; i++) {
            if (getVacas()[i] == null) {
                break;
            }
            opcionesDeTodosLosProductos(getVacas()[i]);
        }
        
    }
    
    private void opcionesDeTodosLosProductos(Animal animal) {
        for (int j = 0; j < animal.getProductosSinDestazar().length; j++) {
            ProductoSinDestazar productoSinDestazar = animal.getProductosSinDestazar()[j][getNumPartidaActual()];

            PlantillaOpcion plantilla = crearPlantilla(animal.getNombre(), productoSinDestazar.getImagenIcono());
            plantilla.modificarCantidad(productoSinDestazar.getCantidadDisponible());
            efectoBoton(plantilla, plantilla.getBoton(), animal, productoSinDestazar);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla);
            actualizarColumna();
        }

        for (int j = 0; j < animal.getProductosDestazados().length; j++) {
            ProductoDestazado productoDestazado = animal.getProductosDestazados()[j][getNumPartidaActual()];

            PlantillaOpcion plantilla2 = crearPlantilla(animal.getNombre(), productoDestazado.getImagenIcono());
            plantilla2.modificarCantidad(productoDestazado.getCantidadDisponible());
            efectoBoton(plantilla2, plantilla2.getBoton(), animal, productoDestazado);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla2);
            actualizarColumna();
        }
    }

    @Override
    protected void efectoBoton(PlantillaOpcion plantilla, JButton boton, Animal animal, ProductoDeAnimal producto) {
        colocarPrecio(plantilla, animal);
        ActionListener venderProductos = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    getVentana().getValidarRecurso().puedeConsumirse(producto.getCantidadDisponible(), ventaPorClick, producto.getNombre());
                    producto.modificarCantidad(-ventaPorClick);
                    getRecursosPartida().aumentarCreditos(ventaPorClick);
                    getVentana().actualizarCreditos(getRecursosPartida().getCreditos());
                    getVentana().getReportes().actualizarCreditosGenerados(ventaPorClick);
                    plantilla.modificarCantidad(producto.getCantidadDisponible());
                } catch (CantidadException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        boton.addActionListener(venderProductos);
    }

    @Override
    protected void colocarPrecio(PlantillaOpcion plantilla, Animal animal) {
        plantilla.getBoton().setLayout(null);
        JLabel precio = new JLabel();
        precio.setBounds(0, 0, 250, 50);
        precio.setFont(new Font("Arial", Font.BOLD, 16));
        precio.setForeground(Color.RED);
        precio.setText("Valor : 1 credito cada unidad");
        plantilla.getBoton().add(precio);
    }

    @Override
    protected void efectoReducir() {
        try {
            verificarCantidad();
            ventaPorClick--;
        } catch (CantidadException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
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
