
package CreacionesDelJugador;

import CreacionesDelJugador.Arbol.PlantaArbol;
import CreacionesDelJugador.Semillas.PlantaDeGrano;
import Exceptions.CreacionDelUsuarioException;
import RecursosDelFrontent.ColocarImagenEnBoton;
import ValidadoresDelFrontent.IngresaEspacioEnBlanco;
import VentanasDeDatosPartida.MenuParaCrear;
import javax.swing.JOptionPane;

public abstract class VerificacionParaCrearPlantas {
    
    private MenuParaCrear menuParaCrear;
    private DiseñadorDePlantas creador;
    private PlantaDeGrano[] semillas;
    private PlantaArbol[] arboles;
    private IngresaEspacioEnBlanco espacioBlanco;
    private ColocarImagenEnBoton imagenBoton;
    private String direccionImagenInicial;
    private String direccionImagenRecolectar;
    private String direccionImagenPodrida;
    private String direccionIconoDeAlimento;
    private int iteradorLibre;
    
    public VerificacionParaCrearPlantas(MenuParaCrear menuParaCrear, DiseñadorDePlantas creador, PlantaDeGrano[] semillas) {
        this.menuParaCrear = menuParaCrear;
        this.creador = creador;
        this.semillas = semillas;
        espacioBlanco = new IngresaEspacioEnBlanco();
        imagenBoton = new ColocarImagenEnBoton();
    }
    
    public VerificacionParaCrearPlantas(MenuParaCrear menuParaCrear, DiseñadorDePlantas creador, PlantaArbol[] arboles) {
        this.menuParaCrear = menuParaCrear;
        this.creador = creador;
        this.arboles = arboles;
        espacioBlanco = new IngresaEspacioEnBlanco();
        imagenBoton = new ColocarImagenEnBoton();
    }

    protected MenuParaCrear getMenuParaCrear() {
        return menuParaCrear;
    }

    protected DiseñadorDePlantas getCreador() {
        return creador;
    }
    
    protected PlantaDeGrano[] getSemillas() {
        return semillas;
    }

    protected PlantaArbol[] getArboles() {
        return arboles;
    }

    protected ColocarImagenEnBoton getImagenBoton() {
        return imagenBoton;
    }
    
    public void setDireccionImagenInicial(String direccionImagenInicial) {
        this.direccionImagenInicial = direccionImagenInicial;
    }

    public void setDireccionImagenRecolectar(String direccionImagenCrecida) {
        this.direccionImagenRecolectar = direccionImagenCrecida;
    }

    public void setDireccionImagenPodrida(String direccionImagenPodrida) {
        this.direccionImagenPodrida = direccionImagenPodrida;
    }

    public void setDireccionIconoDeAlimento(String direccionIconoDeAlimento) {
        this.direccionIconoDeAlimento = direccionIconoDeAlimento;
    }

    protected int getIteradorLibre() {
        return iteradorLibre;
    }
    
    public void setIteradorLibre(int iteradorLibre) {
        this.iteradorLibre = iteradorLibre;
    }
    
    public void validadorParaCrearPlanta() {
        try {
            calcularUltimoIteradorPlanta();
            revisarEspaciosEnBlanco();
            String nombre = revisarNombreDuplicado();
            int numeroPrecio = transformarSoloANumero(creador.getEspacioPrecio().getText());
            int numeroCantidadSemillasPlantar = transformarSoloANumero(creador.getEspacioCantidadPlantar().getText());
            int numeroTiempoCrecer = transformarANumero(creador.getEspacioTiempoCrecer().getText());
            int numeroTiempoDegradacion = transformarANumero(creador.getEspacioTiempoDegradarse().getText());
            int numeroValorRecuperacionVida = transformarSoloANumero(creador.getEspacioValorRecuperacionVida().getText());
            revisarDireccionDeImagen();
            crearPlanta(nombre, direccionImagenInicial, direccionImagenRecolectar, direccionImagenPodrida,
                    direccionIconoDeAlimento, numeroPrecio, numeroCantidadSemillasPlantar, numeroTiempoCrecer, numeroTiempoDegradacion, 
                    numeroValorRecuperacionVida);
            terminarProcesoDeCreacion();    
        } catch (CreacionDelUsuarioException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    protected abstract void crearPlanta(String nombreDeLaPlanta, String direccionImagenInicial, String direccionImagenCrecida, String direccionImagenPodrida,
            String direccionIconoDeAlimento, int costoPorSemilla, int cantidadNecesariaParaSembrar, int tiempoMaximoParaCrecer, int tiempoMaximoParaDegradarse,
            int valorRecuperacionVida);
    
    protected abstract void calcularUltimoIteradorPlanta() throws CreacionDelUsuarioException;
    
    public abstract void imagenesOpcion1();
    
    public abstract void imagenesOpcion2();
    
    public abstract void arreglarVentana();
    
    private void revisarEspaciosEnBlanco() throws CreacionDelUsuarioException {
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioNombre().getText());
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioPrecio().getText());
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioCantidadPlantar().getText());
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioTiempoCrecer().getText());
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioTiempoDegradarse().getText());
        espacioBlanco.revisarEspacioEnBlanco(creador.getEspacioValorRecuperacionVida().getText());
    }
    
    protected String revisarNombreDuplicado() throws CreacionDelUsuarioException {
        return null;
    }
    
    private void revisarDireccionDeImagen() throws CreacionDelUsuarioException {
        if (direccionImagenInicial == null) {
            throw new CreacionDelUsuarioException("No has escogido una imagen para representar a tu planta");
        }
    }
    
    private int transformarSoloANumero(String textoTextField) throws CreacionDelUsuarioException {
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
    
    private int transformarANumero(String textoTextField) throws CreacionDelUsuarioException {
        int numeroTransformado = transformarSoloANumero(textoTextField);
        if (numeroTransformado <= 10) {
            throw new CreacionDelUsuarioException("El tiempo "+numeroTransformado+" debe de ser mayor a 10 segundos");
        }
        return numeroTransformado;
    }
    
    public void limpiarTextField() {
        creador.getEspacioNombre().setText("");
        creador.getEspacioPrecio().setText("");
        creador.getEspacioCantidadPlantar().setText("");
        creador.getEspacioTiempoCrecer().setText("");
        creador.getEspacioTiempoDegradarse().setText("");
        creador.getEspacioValorRecuperacionVida().setText("");
    }
    
    protected void resetearImagenes() {
        direccionImagenInicial = null;
        direccionImagenRecolectar = null;
        direccionImagenPodrida = null;
        direccionIconoDeAlimento = null;
    }
    
    
    private void terminarProcesoDeCreacion() {
        limpiarTextField();
        getCreador().setVisible(false);
        getMenuParaCrear().setVisible(true);
    }
    
    
}
