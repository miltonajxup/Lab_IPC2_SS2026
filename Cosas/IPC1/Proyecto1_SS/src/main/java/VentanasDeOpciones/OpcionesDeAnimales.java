
package VentanasDeOpciones;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoDeAnimal;
import CreacionesDelJugador.Animal;
import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Vaca.AnimalVaca;
import MySpaceColony.VentanaMyColony;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;

public class OpcionesDeAnimales extends OpcionesDeVentana {
    
    public OpcionesDeAnimales(VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones) {
        super(ventana, arreglos, ventanaOpciones);
    }

    public OpcionesDeAnimales(VentanaDeOpciones ventanaOpciones, AnimalGallina[] gallinas, AnimalVaca[] vacas) {
        super(ventanaOpciones, gallinas, vacas);
    }
    
    @Override
    public void agregarOpciones() {
        getVentanaOpciones().actualizarPanel();
        efectoBotonSalir();
        botonesAnimales();
    }
    
    protected void efectoBoton (PlantillaOpcion plantilla, JButton boton, Animal animal) {
        
    }
    
    protected void efectoBoton (PlantillaOpcion plantilla, JButton boton, Animal animal, ProductoDeAnimal producto) {
        
    }
    
    protected void botonesAnimales() {
        for (int i = 0; i < getGallinas().length; i++) {
            if (getGallinas()[i] == null) {
                break;
            }
            PlantillaOpcion plantilla = crearPlantilla(getGallinas()[i].getNombre(), getGallinas()[i].getPolluelo());
            plantilla.modificarCantidad(getGallinas()[i].obtenerCantidadCrias(getNumPartidaActual()));
            efectoBoton(plantilla, plantilla.getBoton(), getGallinas()[i]);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla);
            actualizarColumna();
        }
        for (int i = 0; i < getVacas().length; i++) {
            if (getVacas()[i] == null) {
                break;
            }
            PlantillaOpcion plantilla = crearPlantilla(getVacas()[i].getNombre(), getVacas()[i].getVacaIcono());
            plantilla.modificarCantidad(getVacas()[i].obtenerCantidadCrias(getNumPartidaActual()));
            efectoBoton(plantilla, plantilla.getBoton(), getVacas()[i]);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla);
            actualizarColumna();
        }
    }
    
    protected void colocarPrecio(PlantillaOpcion plantilla, Animal animal) {
        plantilla.getBoton().setLayout(null);
        JLabel precio = new JLabel();
        precio.setBounds(0, 0, 250, 50);
        precio.setFont(new Font("Arial", Font.BOLD, 20));
        precio.setForeground(Color.RED);
        precio.setText("Costo "+animal.getPrecioCria()+" creditos");
        plantilla.getBoton().add(precio);
    }
    
}
