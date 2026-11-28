
package CreacionesDelJugador;

import Reportes.PlantillaReportesGlobales;

public class Planta {
    
    private final PlantillaReportesGlobales plantillaReportes;
    private int semillasAdquiridas;
    private final String nombreDeLaPlanta;
    private final String direccionImagenInicial;
    private final String direccionImagenCrecida;
    private final String direccionImagenPodrida;
    private final String direccionIconoDeAlimento;
    private final int costoPorSemilla;
    private final int cantidadNecesariaParaSembrar;
    private final int tiempoMaximoParaCrecer;
    private final int tiempoMaximoParaDegradarse;
    private final int valorRecuperacionVida;
    private final int[] semillasDisponiblesParaSembrar;
    private final int[] unidadesDisponiblesParaConsumir;
    
    public Planta (String nombreDeLaPlanta, String direccionImagenInicial, String direccionImagenCrecida, String direccionImagenPodrida,
            String direccionIconoDeAlimento, int costoPorSemilla, int cantidadNecesariaParaSembrar, int tiempoMaximoParaCrecer, int tiempoMaximoParaDegradarse,
            int valorRecuperacionVida, int tamaño) {
        plantillaReportes = new PlantillaReportesGlobales();
        plantillaReportes.escribirNombre(nombreDeLaPlanta);
        this.nombreDeLaPlanta = nombreDeLaPlanta;
        this.direccionImagenInicial = direccionImagenInicial;
        this.direccionImagenCrecida = direccionImagenCrecida;
        this.direccionImagenPodrida = direccionImagenPodrida;
        this.direccionIconoDeAlimento = direccionIconoDeAlimento;
        this.costoPorSemilla = costoPorSemilla;
        this.cantidadNecesariaParaSembrar = cantidadNecesariaParaSembrar;
        this.tiempoMaximoParaCrecer = tiempoMaximoParaCrecer;
        this.tiempoMaximoParaDegradarse = tiempoMaximoParaDegradarse;
        this.valorRecuperacionVida = valorRecuperacionVida;
        semillasDisponiblesParaSembrar = new int[tamaño];
        unidadesDisponiblesParaConsumir = new int[tamaño];
    }
    
    public int getSemillasAdquiridas() {
        return semillasAdquiridas;
    }
    
    public PlantillaReportesGlobales getPlantillaReportes() {
        return plantillaReportes;
    }
    
    public void modificarSemillasSemillasAdquiridas(int modificacion) {
        semillasAdquiridas += modificacion;
        plantillaReportes.escribirCantidadSemillas(semillasAdquiridas);
    }

    public String getNombreDeLaPlanta() {
        return nombreDeLaPlanta;
    }

    public String getDireccionImagenInicial() {
        return direccionImagenInicial;
    }
    
    public String getDireccionImagenArbol() {
        return null;
    }

    public String getDireccionImagenRecolectar() {
        return direccionImagenCrecida;
    }

    public String getDireccionImagenPodrida() {
        return direccionImagenPodrida;
    }
    
    public String getDireccionImagenArbolPodrido(){
        return null;
    }

    public String getDireccionIconoDeAlimento() {
        return direccionIconoDeAlimento;
    }

    public int getCostoPorSemilla() {
        return costoPorSemilla;
    }

    public int getCantidadNecesariaParaSembrar() {
        return cantidadNecesariaParaSembrar;
    }

    public int getTiempoMaximoParaCrecer() {
        return tiempoMaximoParaCrecer;
    }

    public int getTiempoMaximoParaDegradarse() {
        return tiempoMaximoParaDegradarse;
    }

    public int getValorRecuperacionVida() {
        return valorRecuperacionVida;
    }


    public int obtenerCantidadDeSemillas(int indice) {
        return semillasDisponiblesParaSembrar[indice];
    }
    
    public void actualizarUnidadesSemilla(int indice, int modificacion) {
        semillasDisponiblesParaSembrar[indice] += modificacion;
    }
    
    public int obtenerUnidadesParaConsumir(int indice) {
        return unidadesDisponiblesParaConsumir[indice];
    }
    
    public void agregarUnidadesParaConsumir(int indice, int modificacion) {
        unidadesDisponiblesParaConsumir[indice] += modificacion;
    }
    
}
