
package VentanasDeOpciones;

import ArreglosExtrasDeOpciones.Abono;
import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import ArreglosExtrasDeOpciones.ArticuloDeTienda;
import ArreglosExtrasDeOpciones.ComidaParaPollo;
import ArreglosExtrasDeOpciones.ComidaParaVaca;
import CreacionesDelJugador.Planta;
import MySpaceColony.VentanaMyColony;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;

public class OpcionesDePlantas extends OpcionesDeVentana {
    
    private Abono[] tiposDeAbono;
    private ComidaParaPollo[] comidasPollo;
    private ComidaParaVaca[] comidasVaca;
    
    public OpcionesDePlantas (VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones) {
        super(ventana, arreglos, ventanaOpciones);
        tiposDeAbono = arreglos.getTiposDeAbono();
        comidasPollo = arreglos.getComidasParaPollo();
        comidasVaca = arreglos.getComidasParaVaca();
    }
    
    @Override
    public void agregarOpciones() {
        getVentanaOpciones().actualizarPanel();
        botonesPlanta();
        efectoBotonSalir();
    }
    
    protected void efectoBoton (PlantillaOpcion plantilla, JButton boton, Planta planta) {
        
    }
    
    protected void efectoBoton (PlantillaOpcion plantilla, JButton boton, ArticuloDeTienda articulo) {
        
    }
    
    protected void botonesPlanta() {
        for (int i = 0; i < getPlantasDeGranos().length; i++) {
            if (getPlantasDeGranos()[i] == null) {
                break;
            }
            PlantillaOpcion plantilla = crearPlantilla(getPlantasDeGranos()[i].getNombreDeLaPlanta(), getPlantasDeGranos()[i].getDireccionIconoDeAlimento());
            efectoBoton(plantilla, plantilla.getBoton(), getPlantasDeGranos()[i]);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla);
            actualizarColumna();
        }
        
        for (int i = 0; i < getPlantasArbol().length; i++) {
            if(getPlantasArbol()[i] == null) {
                break;
            }
            PlantillaOpcion plantilla = crearPlantilla(getPlantasArbol()[i].getNombreDeLaPlanta(), getPlantasArbol()[i].getDireccionIconoDeAlimento());
            efectoBoton(plantilla, plantilla.getBoton(), getPlantasArbol()[i]);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla);
            actualizarColumna();
        }
    }
    
    protected void botonesAbonos() {
        for (int i = 0; i < tiposDeAbono.length; i++) {
            PlantillaOpcion plantilla = crearPlantilla(tiposDeAbono[i].getNombre(), tiposDeAbono[i].getDireccionImagen());
            plantilla.getEspacioNombre().setFont(new Font("Arial", Font.PLAIN, 15));
            plantilla.modificarCantidad(tiposDeAbono[i].getUnidadesExistentes());
            efectoBoton(plantilla, plantilla.getBoton(), tiposDeAbono[i]);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla);
            actualizarColumna();
        }
    }
    
    protected void botonesComidaAnimales() {
        for (int i = 0; i < comidasPollo.length; i++) {
            PlantillaOpcion plantilla = crearPlantilla(comidasPollo[i].getNombre(), comidasPollo[i].getDireccionImagen());
            plantilla.modificarCantidad(comidasPollo[i].getUnidadesExistentes());
            efectoBoton(plantilla, plantilla.getBoton(), comidasPollo[i]);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla);
            actualizarColumna();
        }
        for (int i = 0; i < comidasVaca.length; i++) {
            PlantillaOpcion plantilla = crearPlantilla(comidasVaca[i].getNombre(), comidasVaca[i].getDireccionImagen());
            plantilla.modificarCantidad(comidasVaca[i].getUnidadesExistentes());
            efectoBoton(plantilla, plantilla.getBoton(), comidasVaca[i]);
            getVentanaOpciones().getEspacioParaOpciones().add(plantilla);
            actualizarColumna();
        }
    }
    
    protected void colocarPrecio(PlantillaOpcion plantilla, ArticuloDeTienda articulo) {
        plantilla.getBoton().setLayout(null);
        JLabel precio = new JLabel();
        precio.setBounds(0, 0, 250, 50);
        precio.setFont(new Font("Arial", Font.BOLD, 20));
        precio.setForeground(Color.RED);
        precio.setText("Costo : "+articulo.getCosto()+" creditos");
        plantilla.getBoton().add(precio);
    }
    
    protected void colocarPrecio(PlantillaOpcion plantilla, Planta planta) {
        plantilla.getBoton().setLayout(null);
        JLabel precio = new JLabel();
        precio.setBounds(0, 0, 250, 50);
        precio.setFont(new Font("Arial", Font.BOLD, 20));
        precio.setForeground(Color.RED);
        precio.setText("Costo "+planta.getCostoPorSemilla()+" creditos");
        plantilla.getBoton().add(precio);
    }
    
    
    
}
