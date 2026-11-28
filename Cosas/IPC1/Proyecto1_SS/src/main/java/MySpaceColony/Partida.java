
package MySpaceColony;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import CreacionesDelJugador.Arbol.PlantaArbol;
import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Semillas.PlantaDeGrano;
import CreacionesDelJugador.Vaca.AnimalVaca;
import Reportes.PlantillaReportesGlobales;
import VentanasDeDatosPartida.MenuPrincipal;
import TiempoPartida.TiempoDePartida;
import TiempoPartida.TiempoDeVida;

public class Partida {
    
    private ArreglosDeOpciones arreglos;
    private MenuPrincipal menuCargarPartida;
    private VentanaMyColony ventana;
    private TiempoDePartida tiempoPartida;
    private TiempoDeVida tiempoDeVida;
    private String nombre;
    private String nickname;
    private int numeroDePartida;
    private PlantillaReportesGlobales plantillaReportes;
    private int celdasSembradas;
    
    public Partida(Partida[] partidas, PlantaDeGrano[] plantasDeGrano, PlantaArbol[] plantasArbol, AnimalGallina[] gallinas, AnimalVaca[] vacas,
            MenuPrincipal menuCargarPartida, String nombre, String nickname) {
        arreglos = new ArreglosDeOpciones(partidas, plantasDeGrano, plantasArbol, gallinas, vacas);
        this.menuCargarPartida = menuCargarPartida;
        this.nombre = nombre;
        this.nickname = nickname;
        plantillaReportes = new PlantillaReportesGlobales();
        plantillaReportes.escribirNombre(nombre);
    }
    
    public PlantillaReportesGlobales getPlantillaReportes() {
        return plantillaReportes;
    }
    
    public int getCeldasSembredas() {
        return celdasSembradas;
    }
    
    public void actualizarCeldasSembradas() {
        celdasSembradas++;
        plantillaReportes.escribirCantidadSemillas(celdasSembradas);
    }
    
    public ArreglosDeOpciones getArreglos() {
        return arreglos;
    }
    
    public VentanaMyColony getVentana() {
        return ventana;
    }
    
    public TiempoDePartida getTiempoPartida() {
        return tiempoPartida;
    }
    
    public TiempoDeVida getTiempoDeVida() {
        return tiempoDeVida;
    }
    
    public String getNombre() {
        return nombre;
    }

    public String getNickname() {
        return nickname;
    }

    public int getNumeroDePartida() {
        return numeroDePartida;
    }

    public void setNumeroDePartida(int numeroDePartida) {
        this.numeroDePartida = numeroDePartida;
    }
    
    public void iniciarPartida() {
        arreglos.inicializarArreglos();
        ventana = new VentanaMyColony(this, arreglos, menuCargarPartida);
        ventana.setVisible(true);
        ventana.setLocationRelativeTo(null);
        ventana.iniciarComponentesExtras();
        tiempoPartida = new TiempoDePartida(ventana);
        tiempoPartida.start();
        tiempoDeVida = new TiempoDeVida(ventana, tiempoPartida);
        tiempoDeVida.start();
        ventana.colocarNombre(nombre);
        ventana.colocarNickname(nickname);
    }
    
    public void cargarPartida() {
        ventana.setVisible(true);
    }
    
    
    
}
