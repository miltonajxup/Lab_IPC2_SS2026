
package CreacionesDelJugador;

import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoDestazado;
import ArreglosExtrasDeOpciones.ProductosAnimal.ProductoSinDestazar;
import CreacionesDelJugador.Productos.ProductosDisponibles;
import Reportes.PlantillaReportesGlobales;

/**
 *
 * @author millin-115
 */
public class Animal {
    
    private final PlantillaReportesGlobales plantillaReportesCrias;
    private final PlantillaReportesGlobales plantillaReportesDestazados;
    private int criasAdquiridas;
    private int unidadesDestazadas;
    private final String nombreAnimal;
    private final int precioCria;
    private final int tiempoMaximoComer;
    private final int tiempoMaximoDeVida;
    private final int produccionInicialSinDestazar;
    private final int aumentoSinDestasar;
    private final int valorRecuperacionSinDestazar;
    private final int produccionInicialDestazado;
    private final int aumentoDestazado;
    private final int valorRecuperacionDestazado;
    private final int[] criasDisponibles;
    private ProductoSinDestazar[][] productosSinDestazar;
    private ProductoDestazado[][] productosDestazasos;

    public Animal(int tamaño, String nombreAnimal, int precioCria, int tiempoMaximoComer, int tiempoMaximoDeVida, int produccionInicialSinDestazar, 
            int aumentoSinDestasar, int valorRecuperacionSinDestazar, int produccionInicialDestazado, int aumentoDestazado, int valorRecuperacionDestazado) {
        plantillaReportesCrias = new PlantillaReportesGlobales();
        plantillaReportesCrias.escribirNombre(nombreAnimal);
        plantillaReportesDestazados = new PlantillaReportesGlobales();
        plantillaReportesDestazados.escribirNombre(nombreAnimal);
        this.nombreAnimal = nombreAnimal;
        this.precioCria = precioCria;
        this.tiempoMaximoComer = tiempoMaximoComer;
        this.tiempoMaximoDeVida = tiempoMaximoDeVida;
        this.produccionInicialSinDestazar = produccionInicialSinDestazar;
        this.aumentoSinDestasar = aumentoSinDestasar;
        this.valorRecuperacionSinDestazar = valorRecuperacionSinDestazar;
        this.produccionInicialDestazado = produccionInicialDestazado;
        this.aumentoDestazado = aumentoDestazado;
        this.valorRecuperacionDestazado = valorRecuperacionDestazado;
        criasDisponibles = new int[tamaño];
    }
    
    public PlantillaReportesGlobales getPlantillaCrias() {
        return plantillaReportesCrias;
    }
    
    public int getCriasAdquiridas() {
        return criasAdquiridas;
    }
    
    public void actualizarCriasAdquiridas() {
        criasAdquiridas++;
        plantillaReportesCrias.escribirCantidadSemillas(criasAdquiridas);
    }
    
    public PlantillaReportesGlobales getPlantillaDestazados() {
        return plantillaReportesDestazados;
    }
    
    public int getUnidadesDestazadas() {
        return unidadesDestazadas;
    }
    
    public void actualizarUnidadesDestazadas() {
        unidadesDestazadas++;
        plantillaReportesDestazados.escribirCantidadSemillas(unidadesDestazadas);
    }
  
    public String getNombre() {
        return nombreAnimal;
    }

    public int getPrecioCria() {
        return precioCria;
    }

    public int getTiempoMaximoComer() {
        return tiempoMaximoComer;
    }

    public int getTiempoMaximoDeVida() {
        return tiempoMaximoDeVida;
    }

    public int getProduccionInicialSinDestazar() {
        return produccionInicialSinDestazar;
    }

    public int getAumentoSinDestasar() {
        return aumentoSinDestasar;
    }

    public int getValorRecuperacionSinDestazar() {
        return valorRecuperacionSinDestazar;
    }

    public int getProduccionInicialDestazado() {
        return produccionInicialDestazado;
    }

    public int getAumentoDestazado() {
        return aumentoDestazado;
    }

    public int getValorRecuperacionDestazado() {
        return valorRecuperacionDestazado;
    }
    
    public int obtenerCantidadCrias(int indice) {
        return criasDisponibles[indice];
    }
    
    public void modificarCantidadCrias(int indice, int modificacion) {
        criasDisponibles[indice] += modificacion;
    }
    
    public void setProductosSinDestazar (ProductoSinDestazar[][] productosSinDestazar) {
        this.productosSinDestazar = productosSinDestazar;
    }
    
    public ProductoSinDestazar[][] getProductosSinDestazar() {
        return productosSinDestazar;
    }
    
    public void setProductosDestazados(ProductoDestazado[][] productosDestazados) {
        this.productosDestazasos = productosDestazados;
    }
    
    public ProductoDestazado[][] getProductosDestazados() {
        return productosDestazasos;
    }
    
}
