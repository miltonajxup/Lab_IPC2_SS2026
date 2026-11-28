
package CreacionesDelJugador.Semillas;

import CreacionesDelJugador.VerificacionParaCrearPlantas;
import CreacionesDelJugador.DiseñadorDePlantas;
import Exceptions.CreacionDelUsuarioException;
import VentanasDeDatosPartida.MenuParaCrear;

public class VerificacionSemilla extends VerificacionParaCrearPlantas {
    
    public VerificacionSemilla(MenuParaCrear menuParaCrear, DiseñadorDePlantas creador, PlantaDeGrano[] semillas) {
        super(menuParaCrear, creador, semillas);
    }
    
    @Override
    protected void crearPlanta(String nombreDeLaPlanta, String direccionImagenInicial, String direccionImagenCrecida, String direccionImagenPodrida,
            String direccionIconoDeAlimento, int costoPorSemilla, int cantidadNecesariaParaSembrar, int tiempoMaximoParaCrecer, int tiempoMaximoParaDegradarse,
            int valorRecuperacionVida) {
        getSemillas()[getIteradorLibre()] = new PlantaDeGrano(nombreDeLaPlanta, direccionImagenInicial, direccionImagenCrecida, direccionImagenPodrida,
                direccionIconoDeAlimento, costoPorSemilla, cantidadNecesariaParaSembrar, tiempoMaximoParaCrecer, tiempoMaximoParaDegradarse, 
                valorRecuperacionVida, getSemillas().length);
        resetearImagenes();
    }
    
    @Override
    protected void calcularUltimoIteradorPlanta() throws CreacionDelUsuarioException {
        for (int i = 0; i < getSemillas().length; i++) {
            if (getSemillas()[i] == null) {
                setIteradorLibre(i);
                return;
            }
        }
        throw new CreacionDelUsuarioException("Ya no existen mas espacios para la creacion de mas semillas");
    }
    
    @Override
    protected String revisarNombreDuplicado() throws CreacionDelUsuarioException {
        String nombrePropuesto = getCreador().getEspacioNombre().getText().toLowerCase(); 
        String nombrePlantaActual;
        for (int i = 0; i < getIteradorLibre(); i++) {
            nombrePlantaActual = getSemillas()[i].getNombreDeLaPlanta().toLowerCase();
            if (nombrePropuesto.equals(nombrePlantaActual)) {
                throw new CreacionDelUsuarioException("El nombre de la Planta ya esta en uso");
            }
        }
        return nombrePropuesto;
    }
    
    @Override
    public void imagenesOpcion1() {
        String raizImagen = "/imagenes/granja/plantas/";
        setDireccionImagenInicial(raizImagen+"semillaSinCrecer.png");
        setDireccionImagenRecolectar(raizImagen+"maizCrecido1.png");
        setDireccionImagenPodrida(raizImagen+"maizPodrido1.png");
        setDireccionIconoDeAlimento(raizImagen+"maiz1.png");
    }
    
    @Override
    public void imagenesOpcion2() {
        String raizImagen = "/imagenes/granja/plantas/";
        setDireccionImagenInicial(raizImagen+"semillaSinCrecer.png");
        setDireccionImagenRecolectar(raizImagen+"maizCrecido2.png");
        setDireccionImagenPodrida(raizImagen+"maizPodrido2.png");
        setDireccionIconoDeAlimento(raizImagen+"maiz2.png");
    }
    
    @Override
    public void arreglarVentana() {
        getCreador().getTextoTitulo().setText("Diseña tu propia Semilla");
        String raizImagen = "/imagenes/granja/plantas/";
        String maiz1 = raizImagen+"maiz1.png";
        getImagenBoton().colocarImagenEnBoton(getCreador().getBotonOpcion1(), maiz1);
        String maiz2 = raizImagen+"maiz2.png";
        getImagenBoton().colocarImagenEnBoton(getCreador().getBotonOpcion2(), maiz2, 101, 88);
    }
    
}
