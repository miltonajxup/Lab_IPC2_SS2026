
package CreacionesDelJugador;

import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Productos.ProductosDisponibles;
import CreacionesDelJugador.Vaca.AnimalVaca;
import Exceptions.CreacionDelUsuarioException;
import ValidadoresDelFrontent.IngresaEspacioEnBlanco;
import VentanasDeDatosPartida.MenuParaCrear;
import javax.swing.JOptionPane;

public abstract class VerificacionParaCrearAnimales {
    
    private MenuParaCrear menuParaCrear;
    private DiseñadorDeAnimales creador;
    private AnimalVaca[] vacas;
    private AnimalGallina[] gallinas;
    private ProductosDisponibles productosDisponibles;
    private IngresaEspacioEnBlanco espacioBlanco;
    private int iteradorLibre;
    
    public VerificacionParaCrearAnimales(MenuParaCrear menuParaCrear, DiseñadorDeAnimales creador, AnimalGallina[] gallinas) {
        this.menuParaCrear = menuParaCrear;
        this.creador = creador;
        this.gallinas = gallinas;
        espacioBlanco = new IngresaEspacioEnBlanco();
    }
    
    public VerificacionParaCrearAnimales(MenuParaCrear menuParaCrear, DiseñadorDeAnimales creador, AnimalVaca[] vacas) {
        this.menuParaCrear = menuParaCrear;
        this.creador = creador;
        this.vacas = vacas;
        espacioBlanco = new IngresaEspacioEnBlanco();
    }
    
    protected MenuParaCrear getMenuParaCrear() {
        return menuParaCrear;
    }

    protected DiseñadorDeAnimales getCreador() {
        return creador;
    }
    
    protected AnimalGallina[] getGallinas() {
        return gallinas;
    }
    
    protected AnimalVaca[] getVacas() {
        return vacas;
    }
    
    protected ProductosDisponibles getProductosDisponibles() {
        return productosDisponibles;
    }
    
    protected int getIteradorLibre() {
        return iteradorLibre;
    }
    
    public void setIteradorLibre(int iteradorLibre) {
        this.iteradorLibre = iteradorLibre;
    }
    
    public void validadorParaCrearAnimal() {
        try {
            calcularUltimoIteradorAnimal();
            revisarEspaciosEnBlanco();
            String nombre = revisarNombreDuplicado();
            int precio = transformarANumero(creador.getEspacioPrecio().getText());
            int tiempoMaximoComer = transformarANumero(creador.getEspacioTiempoMaximoSinComer().getText());
            int tiempoMaximoDeVida = transformarANumero(creador.getEspacioTiempoMaximoDeVida().getText(), tiempoMaximoComer);
            int produccionInicialSinDestazar = transformarANumero(creador.getEspacioProduccionSinDestazar().getText());
            int aumentoSinDestazar = transformarANumero(creador.getEspacioAumentoSinDestazar().getText());
            int valorRecuperacionDeVidaSinDestazar = transformarANumero(creador.getEspacioValorRecuperacionVidaSinDestazar().getText());
            int produccionInicialDestazado = transformarANumero(creador.getEspacioProduccionDestazado1().getText());
            int aumentoDestazado = transformarANumero(creador.getEspacioAumentoDestazado().getText());
            int valorRecuperacionDeVidaDestazado = transformarANumero(creador.getEspacioValorRecuperacionVidaDestazado().getText());
            crearAnimal(nombre, precio, tiempoMaximoComer, tiempoMaximoDeVida, produccionInicialSinDestazar, 
                    aumentoSinDestazar, valorRecuperacionDeVidaSinDestazar, produccionInicialDestazado, aumentoDestazado, valorRecuperacionDeVidaDestazado);
            terminarProcesoDeCreacion();
        } catch (CreacionDelUsuarioException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    protected abstract void crearAnimal(String nombre, int precio, int tiempoMaximoComer, int tiempoMaximoDeVida, int produccionInicialSinDestazar, 
                        int aumentoSinDestazar, int valorRecuperacionDeVidaSinDestazar, int produccionInicialDestazado, int aumentoDestazado, 
                        int valorRecuperacionDeVidaDestazado);
    
    protected abstract void calcularUltimoIteradorAnimal() throws CreacionDelUsuarioException;
    
    protected abstract String revisarNombreDuplicado() throws CreacionDelUsuarioException;
    
    public abstract void arreglarVentana();
    
    private void revisarEspaciosEnBlanco() throws CreacionDelUsuarioException {
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioNombre().getText());
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioPrecio().getText());
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioTiempoMaximoSinComer().getText());
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioTiempoMaximoDeVida().getText());
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioProduccionSinDestazar().getText());
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioAumentoSinDestazar().getText());
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioValorRecuperacionVidaSinDestazar().getText());
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioProduccionDestazado1().getText());
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioAumentoDestazado().getText());
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioValorRecuperacionVidaDestazado().getText());
    }
    
    protected int transformarANumero(String textoTextField) throws CreacionDelUsuarioException {
        int numeroTransformado;
        try {
            numeroTransformado = Integer.parseInt(textoTextField);
            if (numeroTransformado <= 0) {
                throw new CreacionDelUsuarioException("El numero "+numeroTransformado+" tiene que ser mayor a cero");
            }
        } catch (NumberFormatException e) {
            throw new CreacionDelUsuarioException(textoTextField+" no es un numero");
        }
        return numeroTransformado;
    }
    
    private int transformarANumero(String textoTextField, int limiteInferior) throws CreacionDelUsuarioException {
        int numeroTransformado = transformarANumero(textoTextField);
        if (numeroTransformado <= limiteInferior) {
            throw new CreacionDelUsuarioException("El tiempo "+numeroTransformado+" debe de ser mayor a "+limiteInferior+" segundos");
        }
        return numeroTransformado;
    }
    
    public void limpiarTextField() {
        creador.getEspacioNombre().setText("");
        creador.getEspacioPrecio().setText("");
        creador.getEspacioTiempoMaximoSinComer().setText("");
        creador.getEspacioTiempoMaximoDeVida().setText("");
        creador.getEspacioProduccionSinDestazar().setText("");
        creador.getEspacioAumentoSinDestazar().setText("");
        creador.getEspacioValorRecuperacionVidaSinDestazar().setText("");
        creador.getEspacioProduccionDestazado1().setText("");
        creador.getEspacioAumentoDestazado().setText("");
        creador.getEspacioValorRecuperacionVidaDestazado().setText("");
    }
    
    protected void terminarProcesoDeCreacion() {
        limpiarTextField();
        getCreador().setVisible(false);
        getMenuParaCrear().setVisible(true);
    }
    
}
