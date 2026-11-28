
package CreacionesDelJugador.Arbol;

import CreacionesDelJugador.DiseñadorDePlantas;
import CreacionesDelJugador.VerificacionParaCrearPlantas;
import Exceptions.CreacionDelUsuarioException;
import VentanasDeDatosPartida.MenuParaCrear;

public class VerificacionParaCrearArbol extends VerificacionParaCrearPlantas {
    
    private String direccionImagenArbol;
    private String direccionImagenArbolPodrido;
    
    public VerificacionParaCrearArbol(MenuParaCrear menuCrear, DiseñadorDePlantas creador, PlantaArbol[] arboles) {
        super(menuCrear, creador, arboles);
    }
    
    @Override
    protected void crearPlanta(String nombreDeLaPlanta, String direccionImagenInicial, String direccionImagenCrecida, String direccionImagenPodrida,
            String direccionIconoDeAlimento, int costoPorSemilla, int cantidadNecesariaParaSembrar, int tiempoMaximoParaCrecer, int tiempoMaximoParaDegradarse,
            int valorRecuperacionVida) {
        getArboles()[getIteradorLibre()] = new PlantaArbol(nombreDeLaPlanta, direccionImagenInicial, direccionImagenCrecida, direccionImagenPodrida,
                direccionIconoDeAlimento, costoPorSemilla, cantidadNecesariaParaSembrar, tiempoMaximoParaCrecer, tiempoMaximoParaDegradarse, 
                valorRecuperacionVida, getArboles().length);
        getArboles()[getIteradorLibre()].setDireccionImagenArbol(direccionImagenArbol);
        getArboles()[getIteradorLibre()].setDireccionImagenArbolPodrido(direccionImagenArbolPodrido);
        resetearImagenes();
    }
    
    @Override
    protected void calcularUltimoIteradorPlanta() throws CreacionDelUsuarioException {
        for (int i = 0; i < getArboles().length; i++) {
            if (getArboles()[i] == null) {
                setIteradorLibre(i);
                return;
            }
        }
        throw new CreacionDelUsuarioException("Ya no existen mas espacios para la creacion de mas arboles");
    }
    
    @Override
    protected String revisarNombreDuplicado() throws CreacionDelUsuarioException {
        String nombrePropuesto = getCreador().getEspacioNombre().getText().toLowerCase(); 
        String nombrePlantaActual;
        for (int i = 0; i < getIteradorLibre(); i++) {
            nombrePlantaActual = getArboles()[i].getNombreDeLaPlanta().toLowerCase();
            if (nombrePropuesto.equals(nombrePlantaActual)) {
                throw new CreacionDelUsuarioException("El nombre de la Planta ya esta en uso");
            }
        }
        return nombrePropuesto;
    }
    
    @Override
    public void imagenesOpcion1() {
        String raizImagen = "/imagenes/granja/plantas/";
        setDireccionImagenInicial(raizImagen+"brote1.png");
        direccionImagenArbol = raizImagen+"arbol1.png";
        setDireccionImagenRecolectar(raizImagen+"arbolConFruto1.png");
        setDireccionImagenPodrida(raizImagen+"manzanaPodrida1.png");
        direccionImagenArbolPodrido = raizImagen+"arbolPodrido1.png";
        setDireccionIconoDeAlimento(raizImagen+"manzana1.png");
    }
    
    @Override
    public void imagenesOpcion2() {
        String raizImagen = "/imagenes/granja/plantas/";
        setDireccionImagenInicial(raizImagen+"brote2.png");
        direccionImagenArbol = raizImagen+"arbol2.png";
        setDireccionImagenRecolectar(raizImagen+"arbolConFruto2.png");
        setDireccionImagenPodrida(raizImagen+"manzanaPodrida2.png");
        direccionImagenArbolPodrido = raizImagen+"arbolPodrido2.png";
        setDireccionIconoDeAlimento(raizImagen+"manzana2.png");
    }
    
    @Override
    public void arreglarVentana() {
        getCreador().getTextoTitulo().setText("Diseña tu propio Arbol");
        String raizImagen = "/imagenes/granja/plantas/";
        String brote1 = raizImagen+"brote1.png";
        getImagenBoton().colocarImagenEnBoton(getCreador().getBotonOpcion1(), brote1);
        String brote2 = raizImagen+"brote2.png";
        getImagenBoton().colocarImagenEnBoton(getCreador().getBotonOpcion2(), brote2, 101, 88);
    }
    
    @Override
    protected void resetearImagenes() {
        setDireccionImagenInicial(null);
        direccionImagenArbol = null;
        setDireccionImagenRecolectar(null);
        setDireccionImagenPodrida(null);
        direccionImagenArbolPodrido = null;
        setDireccionIconoDeAlimento(null);
    }
    
}
