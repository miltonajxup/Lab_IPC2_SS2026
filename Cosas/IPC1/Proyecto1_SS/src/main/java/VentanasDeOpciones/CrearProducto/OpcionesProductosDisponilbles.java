/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VentanasDeOpciones.CrearProducto;

import CreacionesDelJugador.Animal;
import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Productos.VerificacionParaCrearProducto;
import CreacionesDelJugador.Vaca.AnimalVaca;
import VentanasDeOpciones.OpcionesDeAnimales;
import VentanasDeOpciones.PlantillaOpcion;
import VentanasDeOpciones.VentanaDeOpciones;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

/**
 *
 * @author millin-115
 */
public class OpcionesProductosDisponilbles extends OpcionesDeAnimales {
    
    private VerificacionParaCrearProducto verificador;
    
    public OpcionesProductosDisponilbles(VentanaDeOpciones ventanaOpciones, AnimalGallina[] gallinas, AnimalVaca[] vacas, VerificacionParaCrearProducto verificador) {
        super(ventanaOpciones, gallinas, vacas);
        this.verificador = verificador;
    }

    @Override
    public void efectoBoton(PlantillaOpcion plantilla, JButton boton, Animal animal) {
        plantilla.limpiarCantidad();
        ActionListener escogerAnimal = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                verificador.setAnimal(animal);
                verificador.colocarProductosActuales(animal);
                getVentanaOpciones().setVisible(false);
            }
        };
        boton.addActionListener(escogerAnimal);
    }
    
}
