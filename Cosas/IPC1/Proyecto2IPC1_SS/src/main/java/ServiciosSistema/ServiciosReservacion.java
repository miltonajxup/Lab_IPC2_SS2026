/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ServiciosSistema;

import Archivos.GuardadoEnBinarios;
import Archivos.ObjetosCargados.Avion;
import Archivos.ObjetosCargados.Reservacion;
import Archivos.ObjetosCargados.Vuelo;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class ServiciosReservacion {
    
    private final ServiciosPasaporte servPasaporte;
    private final ServiciosVuelo servVuelo;
    private final ServiciosTarjeta servTarjeta;
    private final ServiciosAviones servAviones;
    private final ListaGenerica<Reservacion> reservaciones;
    private final GuardadoEnBinarios binarios;
    private final String nombreCarpeta;
    private final String nombreArchivo;

    public ServiciosReservacion(ServiciosPasaporte servPasaporte, ServiciosVuelo servVuelo, ServiciosTarjeta servTarjeta, ServiciosAviones servAviones, GuardadoEnBinarios binarios) {
        this.servPasaporte = servPasaporte;
        this.servVuelo = servVuelo;
        this.servTarjeta = servTarjeta;
        this.servAviones = servAviones;
        this.reservaciones = new ListaGenerica<>();
        this.binarios = binarios;
        this.nombreCarpeta = "Reservaciones";
        this.nombreArchivo = "reservacion";
    }

    public ListaGenerica<Reservacion> getReservaciones() {
        return reservaciones;
    }
    
    public String getNombreCarpeta() {
        return nombreCarpeta;
    }
    
    public String getNombreArchivo() {
        return nombreArchivo;
    }
    
    public Reservacion buscarReservacion (String numeroPasaporte, String codigoVuelo) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < reservaciones.getTamaño(); i++) {
            if (compararTexto(numeroPasaporte, reservaciones.getContenido(i).getNoPasaporte()) &&
                    compararTexto(codigoVuelo, reservaciones.getContenido(i).getCodigoVuelo())) {
                return reservaciones.getContenido(i);
            }
        }
        throw new BusquedaIncorrectaException("No existe una reservacion para el pasaporte "+numeroPasaporte+" para el vuelo "+codigoVuelo);
    }
    
    public void agregarReservacion(Reservacion nuevo) throws BusquedaIncorrectaException, ListaException {
        servPasaporte.buscarPasaporte(nuevo.getNoPasaporte());
        Vuelo vuelo = servVuelo.buscarPorCodigo(nuevo.getCodigoVuelo());
        servTarjeta.buscarPorCodigo(nuevo.getNoTarjeta());
        
        revisarAsiento(nuevo);
        
        reservaciones.agregarElemento(nuevo);
        terminarCreacion(vuelo, nuevo);
        binarios.guardarEnBinario(nuevo, nombreCarpeta, nombreArchivo, reservaciones.getTamaño());
    }
    
    private void terminarCreacion(Vuelo vuelo, Reservacion reservacion) throws BusquedaIncorrectaException, ListaException {
        Avion avion = servAviones.buscarPorCodigo(vuelo.getCodigoAvion());
        avion.agregarPasajero(reservacion);
        avion.reservarLugares();
    }
    
    private void revisarAsiento(Reservacion reservacion) throws BusquedaIncorrectaException, ListaException {
        Reservacion actual;
        for (int i = 0; i < reservaciones.getTamaño(); i++) {
            actual = reservaciones.getContenido(i);
            if (reservacion.getCodigoVuelo().equals(actual.getCodigoVuelo()) && 
                    reservacion.getNoAsiento() == actual.getNoAsiento()) {
                throw new BusquedaIncorrectaException("No se puede tener el mismo asiento para el mismo vuelo");
            }
        }
    }
    
    private boolean compararTexto(String palabra1, String palabra2) {
        return palabra1.toLowerCase().equals(palabra2.toLowerCase());
    }
    
}
