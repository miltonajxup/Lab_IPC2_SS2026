/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AeroBalamDevs;

import Archivos.CargarArchivosBinarios;
import Archivos.GuardadoEnBinarios;
import Archivos.GuardadoManual;
import Archivos.ObjetosCargados.Aerolinea;
import Archivos.ObjetosCargados.Aeropuerto;
import Archivos.ObjetosCargados.Avion;
import Archivos.ObjetosCargados.Distancia;
import Archivos.ObjetosCargados.Reservacion;
import Archivos.ObjetosCargados.Tarjeta;
import Archivos.ObjetosCargados.Vuelo;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.ListaException;
import Archivos.ObjetosCargados.Pasaporte;
import Exceptions.CreacionDeElementoException;
import Ordenamiento.OrdenamientoDeListas;
import ServiciosSistema.ServiciosDistancia;
import ServiciosSistema.ServiciosAerolineas;
import ServiciosSistema.ServiciosAeropuerto;
import ServiciosSistema.ServiciosAviones;
import ServiciosSistema.ServiciosPasaporte;
import ServiciosSistema.ServiciosReservacion;
import ServiciosSistema.ServiciosTarjeta;
import ServiciosSistema.ServiciosVuelo;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class GestorDelSistema {
    
    private final GuardadoEnBinarios binarios;
    private final FechaDelPrograma fechaPrograma;
    private final ServiciosAeropuerto servAeropuerto;
    private final ServiciosAerolineas servAerolineas;
    private final ServiciosAviones servAviones;
    private final ServiciosDistancia servDistancias;
    private final ServiciosVuelo servVuelos;
    private final ServiciosPasaporte servPasaportes;
    private final ServiciosTarjeta servTarjetas;
    private final ServiciosReservacion servReservaciones;
    private GuardadoManual guardadoManual;
    
    public GestorDelSistema() {
        this.binarios = new GuardadoEnBinarios();
        this.fechaPrograma = new FechaDelPrograma();
        this.servAeropuerto = new ServiciosAeropuerto(binarios);
        this.servAerolineas = new ServiciosAerolineas(servAeropuerto, binarios);
        this.servAviones = new ServiciosAviones(servAeropuerto, servAerolineas, binarios);
        this.servDistancias = new ServiciosDistancia(servAeropuerto, binarios);
        this.servVuelos = new ServiciosVuelo(servAeropuerto, servAerolineas, servAviones, servDistancias, binarios);
        this.servPasaportes = new ServiciosPasaporte(servAeropuerto, binarios);
        this.servTarjetas = new ServiciosTarjeta(servPasaportes, binarios);
        this.servReservaciones = new ServiciosReservacion(servPasaportes, servVuelos, servTarjetas, servAviones, binarios);
    }
    
    public FechaDelPrograma getFechaPrograma() {
        return fechaPrograma;
    }
    
    public ServiciosAeropuerto getServAeropuerto() {
        return servAeropuerto;
    }

    public ServiciosAerolineas getServAerolineas() {
        return servAerolineas;
    }

    public ServiciosAviones getServAviones() {
        return servAviones;
    }

    public ServiciosDistancia getServDistancias() {
        return servDistancias;
    }

    public ServiciosVuelo getServVuelos() {
        return servVuelos;
    }

    public ServiciosPasaporte getServPasaportes() {
        return servPasaportes;
    }

    public ServiciosTarjeta getServTarjetas() {
        return servTarjetas;
    }

    public ServiciosReservacion getServReservaciones() {
        return servReservaciones;
    }
    
    public GuardadoManual getGuardadoManual() {
        return guardadoManual;
    }

    public void inicializarSistema() {
        
        cargarArchivos();
        
        guardadoManual = new GuardadoManual(this, binarios);
        
        Aeropuerto aeropuerto1 = new Aeropuerto("Heathrow", "Londres", "ReinoUnido");
        Aeropuerto aeropuerto2 = new Aeropuerto("Haneda", "Tokio", "Japon");
        
        Aerolinea aerolinea1 = new Aerolinea(aeropuerto1.getNombreAeropuerto(), "Boing111");
        Aerolinea aerolinea2 = new Aerolinea(aeropuerto1.getNombreAeropuerto(), "Boing222");
        try {
            aerolinea1.agregarAeropuerto(aeropuerto2.getNombreAeropuerto());
        } catch (CreacionDeElementoException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
        Avion avion1 = new Avion(aerolinea1.getNombreAerolinea(), aeropuerto1.getNombreAeropuerto(), String.valueOf("Av12000678"), 20000, 5);
        
        Distancia distancia12 = new Distancia(aeropuerto1.getNombreAeropuerto(), aeropuerto2.getNombreAeropuerto(), 2100);
        Distancia distancia21 = new Distancia(aeropuerto2.getNombreAeropuerto(), aeropuerto1.getNombreAeropuerto(), 2100);
        
        Vuelo vuelo1 = new Vuelo("Vu10000678", avion1.getCodigoDeAvion(), aeropuerto1.getNombreAeropuerto(), aeropuerto2.getNombreAeropuerto(), 100, "30/10/2025");
        
        Pasaporte pasaporte1 = new Pasaporte("10203040", "Co10203040", "12/10/2004", "guatemalteco", "Soltero", "Milton", "Ajxup", "Masculino", "20/9/2025", "12/10/2004", aeropuerto1.getPais(), 0);
        Pasaporte pasaporte2 = new Pasaporte("10203055", "Co10203055", "3/08/20208", "guatemalteco", "Soltero", "Kevin", "Ramos", "Masculino", "18/11/2025", "12/10/2008", aeropuerto1.getPais(), 0);
        
        Tarjeta tarjeta1 = new Tarjeta("tarjeta1", pasaporte1.getNoPasaporte(), 10000, 123);
        
        Reservacion reservacion1 = new Reservacion(pasaporte1.getNoPasaporte(), vuelo1.getCodigoVuelo(), tarjeta1.getNumeroTarjeta(), 5);
        
        try {
            servAeropuerto.agregarAeropuerto(aeropuerto1);
            
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
        }
        try {
            servAeropuerto.agregarAeropuerto(aeropuerto2);
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
        }
        try {
            servAerolineas.agregarAerolinea(aerolinea1);
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
        }
        try {
            servAerolineas.agregarAerolinea(aerolinea2);
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
        }
        try {
            servAviones.agregarAvion(avion1);
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
        }
        try {
            servDistancias.agregarDistancia(distancia12);
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
        }
        try {
            servDistancias.agregarDistancia(distancia21);
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
        }
        try {
            servVuelos.agregarVuelo(vuelo1);
        } catch (BusquedaIncorrectaException | ListaException e) {
        }
        try {
            servPasaportes.agregarPasaporte(pasaporte1);
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
        }
        try {
            servPasaportes.agregarPasaporte(pasaporte2);
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
        }
        try {
            servTarjetas.agregarTarjeta(tarjeta1);
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
        }
//        try {
//            servReservaciones.agregarReservacion(reservacion1);
//        } catch (BusquedaIncorrectaException | ListaException e) {
//        }
    }
    
    private void cargarArchivos() {
        CargarArchivosBinarios cargarArchivosBinarios = new CargarArchivosBinarios(this, binarios);
        cargarArchivosBinarios.cargarArchivos();
    }
    
}
