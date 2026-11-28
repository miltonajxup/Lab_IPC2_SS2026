
package MySpaceColony;

import CreacionesDelJugador.Arbol.PlantaArbol;
import CreacionesDelJugador.Arbol.VerificacionParaCrearArbol;
import CreacionesDelJugador.DiseñadorDeAnimales;
import CreacionesDelJugador.DiseñadorDePlantas;
import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Gallina.VerificacionParaCrearGallina;
import CreacionesDelJugador.Productos.DiseñadorDeProducto;
import CreacionesDelJugador.Productos.ProductosDisponibles;
import CreacionesDelJugador.Productos.VerificacionParaCrearProducto;
import CreacionesDelJugador.Productos.VerificacionProductoSinDestazar;
import CreacionesDelJugador.Productos.VerificacionProductoDestazado;
import CreacionesDelJugador.Semillas.PlantaDeGrano;
import CreacionesDelJugador.VerificacionParaCrearPlantas;
import CreacionesDelJugador.Semillas.VerificacionSemilla;
import CreacionesDelJugador.Vaca.AnimalVaca;
import CreacionesDelJugador.Vaca.VerificacionParaCrearVaca;
import CreacionesDelJugador.VerificacionParaCrearAnimales;
import MySpaceColony.DatosPredefinidos.AnimalesPredefinidos;
import MySpaceColony.DatosPredefinidos.PlantasPredefinidas;
import VentanasDeDatosPartida.RevisionDePartida;
import VentanasDeDatosPartida.AgregarBotonesJugadores;
import VentanasDeDatosPartida.MenuPrincipal;
import VentanasDeDatosPartida.CrearUsuario;
import VentanasDeDatosPartida.JugadoresDisponibles;
import VentanasDeDatosPartida.MenuParaCrear;

/**
 *
 * @author millin-115
 */
public class MySpaceColony {
    
    private Partida[] partidas;
    private PlantaDeGrano[] plantasDeGranos;
    private PlantaArbol[] plantasArbol;
    private AnimalGallina[] gallinas;
    private AnimalVaca[] vacas;
    private VerificacionParaCrearAnimales verificadorGallinas;
    private VerificacionParaCrearAnimales verificadorVacas;
    private MenuPrincipal menuPrincipal;
    
    public void inicializador() {
        
        //Creacion de los arreglos para el juego
        partidas = new Partida[15];
        plantasDeGranos = new PlantaDeGrano[15];
        plantasArbol = new PlantaArbol[15];
        gallinas = new AnimalGallina[15];
        vacas = new AnimalVaca[15];
        
        //Ventana para el menu principal
        menuPrincipal = new MenuPrincipal();
        menuPrincipal.setLocationRelativeTo(null);
        
        inicializarOpcionesDeCreacionDeUsuario();
        
        inicializarOpcionesParaCrear();
        
        inicializarValorePredifinidos();
        
    }
    
    private void inicializarOpcionesDeCreacionDeUsuario() {
        //Ventana para crear mas Usuarios
        CrearUsuario crearUsuario = new CrearUsuario(menuPrincipal);
        crearUsuario.mostrarBoton(false);
        crearUsuario.setVisible(true); //Cambiar a true
        crearUsuario.setLocationRelativeTo(null);
        
        //Filtra que un usuario sea valido para usarse
        RevisionDePartida revisionDePartida = new RevisionDePartida(plantasDeGranos, plantasArbol, gallinas, vacas, menuPrincipal, partidas, crearUsuario);
        crearUsuario.setRevisionPartida(revisionDePartida);
        
        //Ventana desplegable para los distintos perfiles de usuarios
        AgregarBotonesJugadores botones = new AgregarBotonesJugadores(partidas);
        JugadoresDisponibles jugadoresDisponibles = new JugadoresDisponibles(botones);
        jugadoresDisponibles.setLocationRelativeTo(null);
        botones.setJugadoresDisponibles(jugadoresDisponibles);
        
        menuPrincipal.setCrearUsuario(crearUsuario);
        menuPrincipal.setJugadoresDisponibles(jugadoresDisponibles);
        
    }
    
    private void inicializarOpcionesParaCrear() {
        //Ventana para creaciones del usuario
        MenuParaCrear menuCrear = new MenuParaCrear(menuPrincipal);
        menuCrear.setLocationRelativeTo(null);
        
        //Ventana para el diseño de semillas
        DiseñadorDePlantas diseñadorPlantas = new DiseñadorDePlantas(menuCrear);
        diseñadorPlantas.setLocationRelativeTo(null);
        DiseñadorDeAnimales diseñadorAnimales = new DiseñadorDeAnimales(menuCrear);
        diseñadorAnimales.setLocationRelativeTo(null);
        DiseñadorDeProducto diseñadorProductos = new DiseñadorDeProducto(menuCrear);
        diseñadorProductos.setLocationRelativeTo(null);
        diseñadorProductos.setGallinas(gallinas);
        diseñadorProductos.setVacas(vacas);
        diseñadorProductos.colocarImagenes();
        
        VerificacionParaCrearPlantas verificadorSemillas = new VerificacionSemilla(menuCrear, diseñadorPlantas, plantasDeGranos);
        VerificacionParaCrearPlantas verificadorArboles = new VerificacionParaCrearArbol(menuCrear, diseñadorPlantas, plantasArbol);
        verificadorGallinas = new VerificacionParaCrearGallina(menuCrear, diseñadorAnimales, gallinas);
        verificadorVacas = new VerificacionParaCrearVaca(menuCrear, diseñadorAnimales, vacas);
        VerificacionParaCrearProducto verificadorProductoSinDestazar = new VerificacionProductoSinDestazar(menuCrear, diseñadorProductos);
        VerificacionParaCrearProducto verificadorProductoDestazado = new VerificacionProductoDestazado(menuCrear, diseñadorProductos);
        
        menuCrear.setDiseñadorPlantas(diseñadorPlantas);
        menuCrear.setVerificadorSemillas(verificadorSemillas);
        menuCrear.setVerificadorArboles(verificadorArboles);
        menuCrear.setDiseñadorAnimales(diseñadorAnimales);
        menuCrear.setVerificacorGallinas(verificadorGallinas);
        menuCrear.setVerificacorVacas(verificadorVacas);
        menuCrear.setDiseñadorProductos(diseñadorProductos);
        menuCrear.setVerificadorProductoSinDestazar(verificadorProductoSinDestazar);
        menuCrear.setVerificadorProductoDestazado(verificadorProductoDestazado);
        
        menuPrincipal.setMenuParaCrear(menuCrear);
        
//        partidas[0] = new Partida(partidas, plantasDeGranos, plantasArbol, gallinas, vacas, menuPrincipal, "Milton", "E");
//        partidas[0].setNumeroDePartida(0);
//        partidas[0].iniciarPartida();
//        partidas[0].getVentana().setVisible(false);
        //menuCrear.setVisible(true);
        
    }
    
    private void inicializarValorePredifinidos() {
        PlantasPredefinidas plantasPredefinidas = new PlantasPredefinidas(plantasDeGranos, plantasArbol, partidas.length);
        plantasPredefinidas.inicializarPlantasIniciales();
        
        AnimalesPredefinidos animalesPredefinidos = new AnimalesPredefinidos(gallinas, vacas, partidas.length);
        animalesPredefinidos.inicializarAnimalesPredefinidos();
        
        ProductosDisponibles productosDisponiblesGallina = new ProductosDisponibles(gallinas, partidas.length);
        productosDisponiblesGallina.inicializarGallinas();
        animalesPredefinidos.iniciarProductosGallina(productosDisponiblesGallina);
        
        ProductosDisponibles productosDisponiblesVaca = new ProductosDisponibles(vacas, partidas.length);
        productosDisponiblesVaca.inicializarVacas();
        animalesPredefinidos.iniciarProductosVacas(productosDisponiblesVaca);
    }
    
}

