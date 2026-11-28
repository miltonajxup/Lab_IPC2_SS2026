
package ArreglosExtrasDeOpciones;

import CreacionesDelJugador.Arbol.PlantaArbol;
import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Semillas.PlantaDeGrano;
import CreacionesDelJugador.Vaca.AnimalVaca;
import MySpaceColony.Partida;

public class ArreglosDeOpciones {
    
    private Partida[] partidas;
    private PlantaDeGrano[] plantasDeGranos;
    private PlantaArbol[] plantasArbol;
    private AnimalGallina[] gallinas;
    private AnimalVaca[] vacas;
    private Abono[] tiposDeAbono;
    private ComidaParaPollo[] comidasParaPollo;
    private ComidaParaVaca[] comidasParaVaca;
    
    public ArreglosDeOpciones (Partida[] partidas, PlantaDeGrano[] plantasDeGranos, PlantaArbol[] plantasArbol, AnimalGallina[] gallinas, AnimalVaca[] vacas) {
        this.partidas = partidas;
        this.plantasDeGranos = plantasDeGranos;
        this.plantasArbol = plantasArbol;
        this.gallinas = gallinas;
        this.vacas = vacas;
        tiposDeAbono = new Abono[3];
        comidasParaPollo = new ComidaParaPollo[3];
        comidasParaVaca = new ComidaParaVaca[3];
    }
    
    public Partida[] getPartidas() {
        return partidas;
    }
    
    public PlantaDeGrano[] getPlantasDeGranos() {
        return plantasDeGranos;
    }

    public PlantaArbol[] getPlantasArbol() {
        return plantasArbol;
    }
    
    public AnimalGallina[] getGallinas() {
        return gallinas;
    }
    
    public AnimalVaca[] getVacas() {
        return vacas;
    }

    public Abono[] getTiposDeAbono() {
        return tiposDeAbono;
    }

    public ComidaParaPollo[] getComidasParaPollo() {
        return comidasParaPollo;
    }

    public ComidaParaVaca[] getComidasParaVaca() {
        return comidasParaVaca;
    }

    public void inicializarArreglos() {
        inicializarAbonos();
        inicializarComidasPollo();
        inicializarComidasVaca();
    }
    
    private void inicializarAbonos() {
        String abono1 = "/imagenes/tienda/abono1.png";
        String abono2 = "/imagenes/tienda/abono2.png";
        String abono3 = "/imagenes/tienda/abono3.png";
        tiposDeAbono[0] = new Abono("Generico (-15%)", abono1, 20, 15, 2);
        tiposDeAbono[1] = new Abono("Composta (-25%)", abono2, 40, 25, 3);
        tiposDeAbono[2] = new Abono("Quimico (-50%)", abono3, 70, 50, 4);
    }
    
    private void inicializarComidasPollo() {
        String comidaPollo1 = "/imagenes/tienda/comidaPollo1.png";
        String comidaPollo2 = "/imagenes/tienda/comidaPollo2.png";
        String comidaPollo3 = "/imagenes/tienda/comidaPollo3.png";
        comidasParaPollo[0] = new ComidaParaPollo("Vegetales", comidaPollo1, 5);
        comidasParaPollo[1] = new ComidaParaPollo("Maiz", comidaPollo2, 10);
        comidasParaPollo[2] = new ComidaParaPollo("Concentrado", comidaPollo3, 15);
    }
    
    private void inicializarComidasVaca() {
        String comidaVaca1 = "/imagenes/tienda/comidaVaca1.png";
        String comidaVaca2 = "/imagenes/tienda/comidaVaca2.png";
        String comidaVaca3 = "/imagenes/tienda/comidaVaca3.png";
        comidasParaVaca[0] = new ComidaParaVaca("Pasto", comidaVaca1, 10);
        comidasParaVaca[1] = new ComidaParaVaca("Granos", comidaVaca2, 18);
        comidasParaVaca[2] = new ComidaParaVaca("Combinacion", comidaVaca3, 25);
    }
    
}
