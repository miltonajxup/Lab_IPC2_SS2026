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

/**
 *
 * @author millin-115
 */
public class GuardadoManual {
    
    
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
    
    public GuardadoManual(GestorDelSistema gestorSistema, GuardadoEnBinarios binarios) {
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
    
    public void guardarArchivos() {
        for (int i = 0; i < aeropuertos.getTamaño(); i++) {
            try {
                binarios.guardarEnBinario(aeropuertos.getContenido(i), servAeropuerto.getNombreCarpeta(), servAeropuerto.getNombreArchivo(), (i+1));
            } catch (ListaException e) {
            }
        }
        for (int i = 0; i < aerolineas.getTamaño(); i++) {
            try {
                binarios.guardarEnBinario(aerolineas.getContenido(i), servAerolineas.getNombreCarpeta(), servAerolineas.getNombreArchivo(), (i+1));
            } catch (ListaException e) {
            }
        }
        for (int i = 0; i < aviones.getTamaño(); i++) {
            try {
                binarios.guardarEnBinario(aviones.getContenido(i), servAviones.getNombreCarpeta(), servAviones.getNombreArchivo(), (i+1));
            } catch (ListaException e) {
            }
        }
        for (int i = 0; i < distancias.getTamaño(); i++) {
            try {
                binarios.guardarEnBinario(distancias.getContenido(i), servDistancias.getNombreCarpeta(), servDistancias.getNombreArchivo(), (i+1));
            } catch (ListaException e) {
            }
        }
        for (int i = 0; i < vuelos.getTamaño(); i++) {
            try {
                binarios.guardarEnBinario(vuelos.getContenido(i), servVuelos.getNombreCarpeta(), servVuelos.getNombreArchivo(), (i+1));
            } catch (ListaException e) {
            }
        }
        for (int i = 0; i < pasaportes.getTamaño(); i++) {
            try {
                binarios.guardarEnBinario(pasaportes.getContenido(i), servPasaportes.getNombreCarpeta(), servPasaportes.getNombreArchivo(), (i+1));
            } catch (ListaException e) {
            }
        }
        for (int i = 0; i < tarjetas.getTamaño(); i++) {
            try {
                binarios.guardarEnBinario(tarjetas.getContenido(i), servTarjetas.getNombreCarpeta(), servTarjetas.getNombreArchivo(), (i+1));
            } catch (ListaException e) {
            }
        }
        for (int i = 0; i < reservaciones.getTamaño(); i++) {
            try {
                binarios.guardarEnBinario(reservaciones.getContenido(i), servReservaciones.getNombreCarpeta(), servReservaciones.getNombreArchivo(), (i+1));
            } catch (ListaException e) {
            }
        }
    }
    
}
