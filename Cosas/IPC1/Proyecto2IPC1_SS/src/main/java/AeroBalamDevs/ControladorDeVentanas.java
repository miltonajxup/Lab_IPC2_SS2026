/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AeroBalamDevs;

import Archivos.CargaDeArchivos;
import Archivos.ControlDeArchivosDeTexto;
import ManejoDelAeropuerto.Reportes.EscrituraDeReportes;
import Archivos.GuardadoManual;
import EleccionesDeUsuarios.MenuEleccionDeUsuario;
import EleccionesDeUsuarios.OpcionesDeAeropuerto;
import ManejoDelAeropuerto.Administrador.EdicionDeAviones;
import ManejoDelAeropuerto.Administrador.ManejoDeErrores;
import ManejoDelAeropuerto.Administrador.OpcionesDeEdicion;
import ManejoDelAeropuerto.Administrador.OpcionesParaCrear;
import ManejoDelAeropuerto.Administrador.PlantillaParaCrear;
import ManejoDelAeropuerto.Administrador.VentanaCargarArchivos;
import ManejoDelAeropuerto.Administrador.VentanaEditarAvion;
import ManejoDelAeropuerto.VerificacionAlCrear.Verificadores;
import ManejoDelAeropuerto.ControlDeUsuarioAeropuerto;
import ManejoDelAeropuerto.ControlDelOperador.VentanaControlVuelo;
import ManejoDelAeropuerto.ControlDelOperador.VisualizarAsientos;
import ManejoDelAeropuerto.EfectosDeOpciones.ControladorCambiarFecha;
import ManejoDelAeropuerto.EfectosDeOpciones.ControladorVisualizadorAviones;
import ManejoDelAeropuerto.EfectosDeOpciones.ControladorDeVuelo;
import ManejoDelAeropuerto.EfectosDeOpciones.OpcionesControlVuelo;
import ManejoDelAeropuerto.Gerente.DecicionReportes;
import ManejoDelAeropuerto.Gerente.OpcionesPorAerolinea;
import ManejoDelAeropuerto.Gerente.VentanaReportesAdministrador;
import ManejoDelAeropuerto.Gerente.VentanaReportesAerolinea;
import ManejoDelAeropuerto.GestorAeropuerto;
import ManejoDelAeropuerto.OpcionesUsuarioAeropuerto;
import ManejoDelAeropuerto.RegistrarUsuarioAeropuerto;
import ManejoDelAeropuerto.Reportes.ColocarListados;
import ManejoDelAeropuerto.Reportes.OpcionesReportes;
import ManejoDelAeropuerto.Reportes.VentanaTodasLasListas;
import ManejoDelAeropuerto.Secundarios.CambiarFecha;
import ManejoDelAeropuerto.Secundarios.VentanaAgregarAeropuerto;
import ManejoDelAeropuerto.Secundarios.VentanaModificarFecha;
import ManejoDelAeropuerto.Secundarios.VentanaRenovarPasaporte;
import ManejoDelAeropuerto.VentanaDeOpciones;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificadoresPersonalAeropuerto;
import Ordenamiento.OrdenamientoDeListas;
import Pasajero.VerificacionComprarBoletos;
import Pasajero.ControladorEleccionDeAsiento;
import Pasajero.EleccionDeAvion;
import Pasajero.ComprarBoletos;
import Pasajero.EleccionDeAsiento;
import Pasajero.OpcionesDePasajero;
import Pasajero.Registro.ControlRegistroPasajero;
import Pasajero.Registro.RegistrarPasajero;
import Pasajero.Registro.RegistrosVentana;

/**
 *
 * @author millin-115
 */
public class ControladorDeVentanas {
    
    private final GestorDelSistema gestorSistema;
    private final GestorAeropuerto gestorAeropuerto;
    private OpcionesUsuarioAeropuerto opcionesUsuario;
    private ControlDeUsuarioAeropuerto controlAeropuerto;
    private VentanaDeOpciones ventanaOpciones;
    private final MenuEleccionDeUsuario menuEleccion;
    private final Verificadores verificacionCrear;

    public ControladorDeVentanas(GestorDelSistema gestorSistema,  GestorAeropuerto gestorAeropuerto) {
        this.gestorSistema = gestorSistema;
        this.gestorAeropuerto = gestorAeropuerto;
        this.verificacionCrear = new Verificadores(gestorSistema);
        this.menuEleccion = new MenuEleccionDeUsuario(gestorSistema.getGuardadoManual());
    }
    
    public void crearVentanas() {
        
        iniciarVentanasPasajero();
        
        
        iniciarVentanasAeropuerto();
    
        menuEleccion.setLocationRelativeTo(null);
        menuEleccion.setVisible(true);
    }
    
    private void iniciarVentanasPasajero() {
        OpcionesDePasajero opPasajero = new OpcionesDePasajero(menuEleccion);
        
        VerificacionComprarBoletos accionBoletos = new VerificacionComprarBoletos(gestorSistema);
        ComprarBoletos comprarBoletos = new ComprarBoletos(gestorSistema, accionBoletos, opPasajero);
        comprarBoletos.iniciarComponentes();
        
        EleccionDeAsiento eleccionAsiento = new EleccionDeAsiento(opPasajero);
        comprarBoletos.setEleccionDeAsiento(eleccionAsiento);
        accionBoletos.setComprarBoletos(comprarBoletos);
        
        EleccionDeAvion eleccionAvion = new EleccionDeAvion(gestorSistema, comprarBoletos, accionBoletos);
        comprarBoletos.setEleccionAvion(eleccionAvion);
        
        ControladorEleccionDeAsiento controladorAsientos = new ControladorEleccionDeAsiento(gestorSistema, eleccionAsiento, accionBoletos);
        comprarBoletos.setControladorAsiento(controladorAsientos);
        eleccionAsiento.setControladorAsientos(controladorAsientos);
        
        RegistrarPasajero registrarPasajero = new RegistrarPasajero(opPasajero);
        RegistrosVentana registrosVentana = new RegistrosVentana(registrarPasajero);
        ControlRegistroPasajero controlRegistro = new ControlRegistroPasajero(gestorSistema, registrarPasajero, registrosVentana);
        registrarPasajero.setRegistrosVentana(registrosVentana);
        registrarPasajero.setControlRegistro(controlRegistro);
        
        opPasajero.setComprarBoletos(comprarBoletos);
        opPasajero.setRegistrarPasajero(registrarPasajero);
        menuEleccion.setOpPasajero(opPasajero);
    }
    
    private void iniciarVentanasAeropuerto() {
        OpcionesDeAeropuerto opAeropuerto = new OpcionesDeAeropuerto(menuEleccion, gestorSistema.getFechaPrograma());
        menuEleccion.setOpAeropuerto(opAeropuerto);
        
        RegistrarUsuarioAeropuerto usuarioAeropuerto = new RegistrarUsuarioAeropuerto(opAeropuerto);
        opAeropuerto.setRegistrarUsuario(usuarioAeropuerto);
        opcionesUsuario = new OpcionesUsuarioAeropuerto(opAeropuerto, gestorSistema.getFechaPrograma());
        controlAeropuerto = new ControlDeUsuarioAeropuerto(gestorAeropuerto, opcionesUsuario);
        opAeropuerto.setOpcionesUsuario(opcionesUsuario);
        opAeropuerto.setControlUsuario(controlAeropuerto);
        usuarioAeropuerto.setControlUsuario(controlAeropuerto);
        usuarioAeropuerto.setOpcionesUsuario(opcionesUsuario);
        
        
        ventanaOpciones = new VentanaDeOpciones(opcionesUsuario);
        opcionesUsuario.setVentanaOpciones(ventanaOpciones);
        
        modificacionDeFecha(opAeropuerto);
        
        agregarAeropuerto();
        
        opcionesRenovarPasaporte();
        
        soporteReportes();
        
        opcionesDeCreacion();
        
        editarAviones();
        
        opcionesOperarVuelo();
        
        opcionesVisualizarAvion();
        
    }
    
    private void modificacionDeFecha(OpcionesDeAeropuerto opcionesAeropuerto) {
        CambiarFecha cambiarFecha = new CambiarFecha(gestorSistema.getFechaPrograma(), opcionesAeropuerto, opcionesUsuario);
        VentanaModificarFecha ventanaModificarFecha = new VentanaModificarFecha(opcionesUsuario, cambiarFecha);
        opcionesUsuario.setModificarFecha(ventanaModificarFecha);
    }
    
    private void agregarAeropuerto() {
        VentanaAgregarAeropuerto agregarAeropuerto = new VentanaAgregarAeropuerto(opcionesUsuario, verificacionCrear.getVerificarAerolinea());
        opcionesUsuario.setAgregarAeropuerto(agregarAeropuerto);
    }
    
    private void opcionesRenovarPasaporte() {
        VentanaRenovarPasaporte renovarPasaporte = new VentanaRenovarPasaporte(opcionesUsuario, verificacionCrear.getRenovarPasaporte());
        opcionesUsuario.setRenovarPasaporte(renovarPasaporte);
    }
    
    private void soporteReportes() {
        
        EscrituraDeReportes escrituraReportes = new EscrituraDeReportes(gestorSistema);
        
        VentanaReportesAerolinea ventanaReportesAerolinea =  new VentanaReportesAerolinea(opcionesUsuario, escrituraReportes);
        OpcionesPorAerolinea opcionesAerolineas = new OpcionesPorAerolinea(gestorSistema, ventanaOpciones, ventanaReportesAerolinea);
        
        OrdenamientoDeListas ordenamientos = new OrdenamientoDeListas(gestorSistema);
        ordenamientos.crearOrdenamientos();
        
        VentanaTodasLasListas ventanaListas = new VentanaTodasLasListas(opcionesUsuario, ordenamientos);
        ColocarListados colocarListados = new ColocarListados(gestorSistema, ventanaListas);
        ventanaListas.setColocarListados(colocarListados);
        VentanaReportesAdministrador ventanaAdministrador = new VentanaReportesAdministrador(opcionesUsuario);
        
        OpcionesReportes opcionesReportes = new OpcionesReportes(opcionesUsuario, ventanaListas, ventanaOpciones, opcionesAerolineas, colocarListados, ventanaAdministrador);
        
        DecicionReportes decicionReportes = new DecicionReportes(opcionesReportes, opcionesAerolineas);
        opcionesUsuario.setDecicionReportes(decicionReportes);
    }
    
    private void opcionesDeCreacion() {
        VerificadoresPersonalAeropuerto verificadoresPersonal = new VerificadoresPersonalAeropuerto(gestorAeropuerto, gestorSistema);
        OpcionesParaCrear opcionesCrear = new OpcionesParaCrear(opcionesUsuario);
        opcionesUsuario.setOpcionesCrear(opcionesCrear);
        PlantillaParaCrear plantillaCrear = new PlantillaParaCrear(opcionesUsuario, verificacionCrear, verificadoresPersonal);
        opcionesCrear.setPlantillaCrear(plantillaCrear);
        opcionesUsuario.setPlantillaCrear(plantillaCrear);
        
        CargaDeArchivos cargaArchivos = new CargaDeArchivos(verificacionCrear);
        ControlDeArchivosDeTexto controlArchivosTexto = new ControlDeArchivosDeTexto(cargaArchivos);
        VentanaCargarArchivos ventanaCargarAchivos = new VentanaCargarArchivos(opcionesUsuario, controlArchivosTexto);
        
        ManejoDeErrores manejoErrores = new ManejoDeErrores(ventanaCargarAchivos);
        ventanaCargarAchivos.setManejoErrores(manejoErrores);
        cargaArchivos.controlesDeErrores(manejoErrores);
        
        opcionesUsuario.setVentanaArchivos(ventanaCargarAchivos);
    }
    
    private void editarAviones() {
        EdicionDeAviones edicionAviones = new EdicionDeAviones();
        VentanaEditarAvion ventanaEditar = new VentanaEditarAvion(opcionesUsuario, edicionAviones);
        OpcionesDeEdicion opcionesAviones = new OpcionesDeEdicion(gestorSistema, ventanaEditar, ventanaOpciones, edicionAviones);
        opcionesUsuario.setOpcionesEdicion(opcionesAviones);
    }
    
    private void opcionesOperarVuelo() {
        ControladorDeVuelo controladorVuelo = new ControladorDeVuelo(gestorSistema);
        ControladorCambiarFecha controladorFecha = new ControladorCambiarFecha(gestorSistema);
        VentanaControlVuelo ventanaControlVuelo = new VentanaControlVuelo(opcionesUsuario, controladorVuelo, controladorFecha);
        OpcionesControlVuelo controlDeVuelo = new OpcionesControlVuelo(gestorSistema, controlAeropuerto, ventanaOpciones, ventanaControlVuelo);
        opcionesUsuario.setControlDeVuelo(controlDeVuelo);
    }
    
    private void opcionesVisualizarAvion() {
        VisualizarAsientos ventanaAsientos = new VisualizarAsientos(opcionesUsuario);
        ControladorVisualizadorAviones controlVentanaAsientos = new ControladorVisualizadorAviones(gestorSistema, controlAeropuerto, ventanaOpciones, ventanaAsientos);
        opcionesUsuario.setControlVentanaAsientos(controlVentanaAsientos);
    }
    
}
