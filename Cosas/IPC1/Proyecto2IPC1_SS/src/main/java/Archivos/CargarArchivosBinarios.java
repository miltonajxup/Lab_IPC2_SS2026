/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Archivos;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Aerolinea;
import Archivos.ObjetosCargados.Aeropuerto;
import Archivos.ObjetosCargados.Avion;
import Archivos.ObjetosCargados.Distancia;
import Archivos.ObjetosCargados.Pasaporte;
import Archivos.ObjetosCargados.Reservacion;
import Archivos.ObjetosCargados.Tarjeta;
import Archivos.ObjetosCargados.Vuelo;
import DisposicionesDelAvion.ListenersDeLugares;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import ServiciosSistema.ServiciosAerolineas;
import ServiciosSistema.ServiciosAeropuerto;
import ServiciosSistema.ServiciosAviones;
import ServiciosSistema.ServiciosDistancia;
import ServiciosSistema.ServiciosPasaporte;
import ServiciosSistema.ServiciosReservacion;
import ServiciosSistema.ServiciosTarjeta;
import ServiciosSistema.ServiciosVuelo;
import java.io.IOException;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class CargarArchivosBinarios {
    
    private final ServiciosAeropuerto servAeropuerto;
    private final ListaGenerica<Aeropuerto> aeropuertos;
    private final ServiciosAerolineas servAerolineas;
    private final ListaGenerica<Aerolinea> aerolineas;
    private final ServiciosAviones servAviones;
    private final ListaGenerica<Avion> aviones;
    private final ServiciosDistancia servDistancias;
    private final ListaGenerica<Distancia> distancias;
    private final ServiciosVuelo servVuelos;
    private final ListaGenerica<Vuelo> vuelos;
    private final ServiciosPasaporte servPasaportes;
    private final ListaGenerica<Pasaporte> pasaportes;
    private final ServiciosTarjeta servTarjetas;
    private final ListaGenerica<Tarjeta> tarjetas;
    private final ServiciosReservacion servReservaciones;
    private final ListaGenerica<Reservacion> reservaciones;
    private final GuardadoEnBinarios binarios;

    public CargarArchivosBinarios(GestorDelSistema gestorSistema, GuardadoEnBinarios binarios) {
        this.servAeropuerto = gestorSistema.getServAeropuerto();
        this.aeropuertos = servAeropuerto.getAeropuertos();
        this.servAerolineas = gestorSistema.getServAerolineas();
        this.aerolineas = servAerolineas.getAerolineas();
        this.servAviones = gestorSistema.getServAviones();
        this.aviones = servAviones.getAviones();
        this.servDistancias = gestorSistema.getServDistancias();
        this.distancias = servDistancias.getDistancias();
        this.servVuelos = gestorSistema.getServVuelos();
        this.vuelos = servVuelos.getVuelos();
        this.servPasaportes = gestorSistema.getServPasaportes();
        this.pasaportes = servPasaportes.getPasaportes();
        this.servTarjetas = gestorSistema.getServTarjetas();
        this.tarjetas = servTarjetas.getTarjetas();
        this.servReservaciones = gestorSistema.getServReservaciones();
        this.reservaciones = servReservaciones.getReservaciones();
        this.binarios = binarios;
    }
    
    public void cargarArchivos() {
        cargarAeropueros();
        cargarAerolineas();
        cargarAviones();
        cargarDistancias();
        cargarVuelos();
        cargarPasaporte();
        cargarTarjetas();
        cargarReservacion();
    }
    
    private void cargarAeropueros() {
        int i = 1;
        try {
            while (true) {
                Aeropuerto aeropuertoBinario = (Aeropuerto) binarios.leerEnBinario(servAeropuerto.getNombreCarpeta(), servAeropuerto.getNombreArchivo(), i);
                aeropuertos.agregarElemento(aeropuertoBinario);
                i++;
            }
        } catch (IOException | ClassNotFoundException e) {
        }
    }
    
    private void cargarAerolineas() {
        int i = 1;
        try {
            while (true) {
                Aerolinea aerolineaBinario = (Aerolinea) binarios.leerEnBinario(servAerolineas.getNombreCarpeta(), servAerolineas.getNombreArchivo(), i);
                aerolineas.agregarElemento(aerolineaBinario);
                i++;
            }
        } catch (IOException | ClassNotFoundException e) {
        }
    }
    
    private void cargarAviones() {
        int i = 1;
        try {
            while (true) {
                Avion avionBinario = (Avion) binarios.leerEnBinario(servAviones.getNombreCarpeta(), servAviones.getNombreArchivo(), i);
                aviones.agregarElemento(avionBinario);
                ListenersDeLugares listener = new ListenersDeLugares();
                avionBinario.terminarCreacion(listener);
                avionBinario.reservarLugares();
                i++;
            }
        } catch (IOException | ClassNotFoundException e) {
        }
    }
    
    private void cargarDistancias() {
        int i = 1;
        try {
            while (true) {
                Distancia distanciaBinario = (Distancia) binarios.leerEnBinario(servDistancias.getNombreCarpeta(), servDistancias.getNombreArchivo(), i);
                distancias.agregarElemento(distanciaBinario);
                i++;
            }
        } catch (IOException | ClassNotFoundException e) {
        }
    }
    
    private void cargarVuelos() {
        int i = 1;
        try {
            while (true) {
                Vuelo vueloBinario = (Vuelo) binarios.leerEnBinario(servVuelos.getNombreCarpeta(), servVuelos.getNombreArchivo(), i);
                vuelos.agregarElemento(vueloBinario);
                i++;
            }
        } catch (IOException | ClassNotFoundException e) {
        }
    }
    
    private void cargarPasaporte() {
        int i = 1;
        try {
            while (true) {
                Pasaporte pasaporteBinario = (Pasaporte) binarios.leerEnBinario(servPasaportes.getNombreCarpeta(), servPasaportes.getNombreArchivo(), i);
                pasaportes.agregarElemento(pasaporteBinario);
                i++;
            }
        } catch (IOException | ClassNotFoundException e) {
        }
    }
    
    private void cargarTarjetas() {
        int i = 1;
        try {
            while (true) {
                Tarjeta tarjetaBinario = (Tarjeta) binarios.leerEnBinario(servTarjetas.getNombreCarpeta(), servTarjetas.getNombreArchivo(), i);
                tarjetas.agregarElemento(tarjetaBinario);
                i++;
            }
        } catch (IOException | ClassNotFoundException e) {
        }
    }
    
    private void cargarReservacion() {
        int i = 1;
        try {
            while (true) {
                Reservacion reservacionBinario = (Reservacion) binarios.leerEnBinario(servReservaciones.getNombreCarpeta(), servReservaciones.getNombreArchivo(), i);
                reservaciones.agregarElemento(reservacionBinario);
                agregarPasajero(reservacionBinario);
                i++;
            }
        }catch (BusquedaIncorrectaException | ListaException | IOException | ClassNotFoundException e) {
        }
    }
    
    private void agregarPasajero(Reservacion reservacion) throws BusquedaIncorrectaException, ListaException {
        Vuelo vuelo = servVuelos.buscarPorCodigo(reservacion.getCodigoVuelo());
        Avion avion = servAviones.buscarPorCodigo(vuelo.getCodigoAvion());
        avion.agregarPasajero(reservacion);
        avion.reservarLugares();
    }
    
    
    
    /*
        private void cargarAerolineas() {
        int i = 1;
        while (true) {
            try {
                Aerolinea aerolineaBinario = (Aerolinea) binarios.leerEnBinario(servAerolineas.getNombreCarpeta(), servAerolineas.getNombreArchivo(), i);
                aerolineas.agregarElemento(aerolineaBinario);
                i++;
            } catch (FileNotFoundException e) {
                break;
            } catch (IOException | ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }
    }
    
    private void cargarAviones() {
        int i = 1;
        while (true) {
            try {
                Avion avionBinario = (Avion) binarios.leerEnBinario(servAviones.getNombreCarpeta(), servAviones.getNombreArchivo(), i);
                aviones.agregarElemento(avionBinario);
                i++;
            } catch (FileNotFoundException e) {
                break;
            } catch (IOException | ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }
    }
    
    private void cargarDistancias() {
        int i = 1;
        while (true) {
            try {
                Distancia distanciaBinario = (Distancia) binarios.leerEnBinario(servDistancias.getNombreCarpeta(), servDistancias.getNombreArchivo(), i);
                distancias.agregarElemento(distanciaBinario);
                i++;
            } catch (FileNotFoundException e) {
                break;
            } catch (IOException | ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }
    }
    
    private void cargarVuelos() {
        int i = 1;
        while (true) {
            try {
                Vuelo vueloBinario = (Vuelo) binarios.leerEnBinario(servVuelos.getNombreCarpeta(), servVuelos.getNombreArchivo(), i);
                vuelos.agregarElemento(vueloBinario);
                i++;
            } catch (FileNotFoundException e) {
                break;
            } catch (IOException | ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }
    }
    
    private void cargarPasaporte() {
        int i = 1;
        while (true) {
            try {
                Pasaporte pasaporteBinario = (Pasaporte) binarios.leerEnBinario(servPasaportes.getNombreCarpeta(), servPasaportes.getNombreArchivo(), i);
                pasaportes.agregarElemento(pasaporteBinario);
                i++;
            } catch (FileNotFoundException e) {
                break;
            } catch (IOException | ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }
    }
    
    private void cargarTarjetas() {
        int i = 1;
        while (true) {
            try {
                Tarjeta tarjetaBinario = (Tarjeta) binarios.leerEnBinario(servTarjetas.getNombreCarpeta(), servTarjetas.getNombreArchivo(), i);
                tarjetas.agregarElemento(tarjetaBinario);
                i++;
            } catch (FileNotFoundException e) {
                break;
            } catch (IOException | ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }
    }
    
    private void cargarReservacion() {
        int i = 1;
        while (true) {
            try {
                Reservacion reservacionBinario = (Reservacion) binarios.leerEnBinario(servReservaciones.getNombreCarpeta(), servReservaciones.getNombreArchivo(), i);
                reservaciones.agregarElemento(reservacionBinario);
                i++;
            } catch (FileNotFoundException e) {
                break;
            } catch (IOException | ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }
    }
    
    */
    
}
