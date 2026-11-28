
package VentanasDeOpciones;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import CreacionDeListeners.Fertil.ListenersDeFertil;
import CreacionesDelJugador.Arbol.PlantaArbol;
import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Semillas.PlantaDeGrano;
import CreacionesDelJugador.Vaca.AnimalVaca;
import MySpaceColony.GestorDeRecursos;
import MySpaceColony.VentanaMyColony;
import RecursosDelFrontent.ColocarImagenEnBoton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class OpcionesDeVentana {
    
    private VentanaMyColony ventana;
    private GestorDeRecursos recursosPartida;
    private ListenersDeFertil listenerFertil;
    private int numeroPartidaActual;
    private PlantaDeGrano[] plantasDeGranos;
    private PlantaArbol[] plantasArbol;
    private AnimalGallina[] gallinas;
    private AnimalVaca[] vacas;
    private VentanaDeOpciones ventanaOpciones;
    private ColocarImagenEnBoton imagenBoton;
    private int fila;
    private int columna;
    private int whidth;
    private int height;
    private int whidthImagenBoton;
    private int heightImagenBoton;
    
    public OpcionesDeVentana (VentanaMyColony ventana, ArreglosDeOpciones arreglos, VentanaDeOpciones ventanaOpciones) {
        this.ventana = ventana;
        recursosPartida = ventana.getGestorDeRecursos();
        listenerFertil = ((ListenersDeFertil)ventana.getListenerFertil());
        numeroPartidaActual = ventana.getNumeroPartidaActual();
        plantasDeGranos = arreglos.getPlantasDeGranos();
        plantasArbol = arreglos.getPlantasArbol();
        gallinas = arreglos.getGallinas();
        vacas = arreglos.getVacas();
        this.ventanaOpciones = ventanaOpciones;
        imagenBoton = new ColocarImagenEnBoton();
        fila = 0;
        columna = 0;
        whidth = 200;
        height = 250;
        whidthImagenBoton = 170;
        heightImagenBoton = 194;
    }
    
    public OpcionesDeVentana (VentanaDeOpciones ventanaOpciones, AnimalGallina[] gallinas, AnimalVaca[] vacas) {
        this.ventanaOpciones = ventanaOpciones;
        this.gallinas = gallinas;
        this.vacas = vacas;
        imagenBoton = new ColocarImagenEnBoton();
        fila = 0;
        columna = 0;
        whidth = 200;
        height = 250;
        whidthImagenBoton = 170;
        heightImagenBoton = 194;
    }
    
    protected VentanaMyColony getVentana() {
        return ventana;
    }
    
    protected GestorDeRecursos getRecursosPartida() {
        return recursosPartida;
    }
    
    protected ListenersDeFertil getListenerFertil() {
        return listenerFertil;
    }
    
    protected int getNumPartidaActual() {
        return numeroPartidaActual;
    }
    
    protected PlantaDeGrano[] getPlantasDeGranos() {
        return plantasDeGranos;
    }
    
    protected PlantaArbol[] getPlantasArbol() {
        return plantasArbol;
    }
    
    protected AnimalGallina[] getGallinas() {
        return gallinas;
    }
    
    protected AnimalVaca[] getVacas() {
        return vacas;
    }
    
    protected VentanaDeOpciones getVentanaOpciones() {
        return ventanaOpciones;
    }
    
    protected ColocarImagenEnBoton getImagenBoton() {
        return imagenBoton;
    }
    
    //Se sobre escribe, pero no en todas las clases hijas
    public void agregarOpciones() {
        
    }
    
    protected void efectoBotonSalir() {
        ActionListener salir = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getVentanaOpciones().setVisible(false);
                getVentanaOpciones().mostrarBotones(false);
                getVentanaOpciones().getBotonSalir().removeActionListener(this);
            }
        };
        getVentanaOpciones().getBotonSalir().addActionListener(salir);
    }
    
    protected PlantillaOpcion crearPlantilla(String nombre, String direccionImagen) {
        PlantillaOpcion plantilla = new PlantillaOpcion();
        plantilla.colocarNombre(nombre);
        plantilla.setBounds(columna*whidth, fila*height, whidth, height);
        imagenBoton.colocarImagenEnBoton(plantilla.getBoton(), direccionImagen, whidthImagenBoton, heightImagenBoton);
        return plantilla;
    }
    
    protected void actualizarColumna() {
        columna++;
        if (columna > 3) {
            columna = 0;
            fila++;
        }
    }
    
    protected void efectoReducir() {
        
    }
    
    protected void efectoAumentar() {
        
    }
    
}
