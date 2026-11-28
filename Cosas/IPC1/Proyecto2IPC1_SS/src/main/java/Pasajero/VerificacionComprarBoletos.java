/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pasajero;

import AeroBalamDevs.FechaDelPrograma;
import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Aerolinea;
import Archivos.ObjetosCargados.Aeropuerto;
import Archivos.ObjetosCargados.Avion;
import Archivos.ObjetosCargados.Pasaporte;
import Archivos.ObjetosCargados.Reservacion;
import Archivos.ObjetosCargados.Vuelo;
import DisposicionesDelAvion.LugarDelAvion;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import ServiciosSistema.ServiciosAerolineas;
import ServiciosSistema.ServiciosAeropuerto;
import ServiciosSistema.ServiciosAviones;
import ServiciosSistema.ServiciosPasaporte;
import ServiciosSistema.ServiciosVuelo;

/**
 *
 * @author millin-115
 */
public class VerificacionComprarBoletos {
    
    private ComprarBoletos comprarBoletos;
    private final ServiciosAeropuerto servAeropuerto;
    private final ServiciosAerolineas servAerolinea;
    private final ServiciosVuelo servVuelo;
    private final ServiciosPasaporte servPasaporte;
    private final ServiciosAviones servAviones;
    private final FechaDelPrograma fechaPrograma;
    private Aeropuerto aeropuertoOrigen;
    private Aeropuerto aeropuertoDestino;
    private Aerolinea aerolineaElegida;
    private Vuelo vueloElegido;
    private Avion avionElegido;
    private final ListaGenerica<Pasaporte> pasaportesViajeros;
    private final ListaGenerica<LugarDelAvion> asientosElegidos;
    private int boletosSeleccionados;
    
    public VerificacionComprarBoletos(GestorDelSistema gestorSistema) {
        this.servAeropuerto = gestorSistema.getServAeropuerto();
        this.servAerolinea = gestorSistema.getServAerolineas();
        this.servVuelo = gestorSistema.getServVuelos();
        this.servPasaporte = gestorSistema.getServPasaportes();
        this.servAviones = gestorSistema.getServAviones();
        this.fechaPrograma = gestorSistema.getFechaPrograma();
        this.pasaportesViajeros = new ListaGenerica<>();
        this.asientosElegidos = new ListaGenerica<>();
        this.boletosSeleccionados = 1;
    }
    
    public void setComprarBoletos(ComprarBoletos comprarBoletos) {
        this.comprarBoletos = comprarBoletos;
    }
    
    public Aeropuerto getAeropuertoOrigen() {
        return aeropuertoOrigen;
    }
    
    public void setCiudadAeropuertoOrigen(String ciudadOrigen) throws BusquedaIncorrectaException, ListaException {
        this.aeropuertoOrigen = servAeropuerto.busquedaPorCiudad(ciudadOrigen);
    }
    
    public void cancelarCiudadOrigen() {
        this.aeropuertoOrigen = null;
    }
    
    public Aeropuerto getAeropuertoDestino() {
        return aeropuertoDestino;
    }
    
    public void setCiudadAeropuertoDestino(String ciudadDestino) throws BusquedaIncorrectaException, ListaException {
        this.aeropuertoDestino = servAeropuerto.busquedaPorCiudad(ciudadDestino);
    }
    
    public void cancelarCiudadDestino() {
        this.aeropuertoDestino = null;
    }
    
    public Aerolinea getAerolineaElegida() {
        return aerolineaElegida;
    }
    
    public void setAerolinea(String aerolinea) throws BusquedaIncorrectaException, ListaException {
        this.aerolineaElegida = servAerolinea.buscarPorNombre(aerolinea);
    }
    
    public void cancelarAerolinea() {
        this.aerolineaElegida = null;
    }
    
    public Vuelo getVueloElegido() {
        return vueloElegido;
    }
    
    public void setVuelo(String codigoVuelo) throws BusquedaIncorrectaException, ListaException {
        this.vueloElegido = servVuelo.buscarPorCodigo(codigoVuelo);
        this.avionElegido = servAviones.buscarPorCodigo(vueloElegido.getCodigoAvion());
    }
    
    public void cancelarVuelo() {
        this.vueloElegido = null;
        this.avionElegido = null;
    }
    
    public Avion getAvionElegido() {
        return avionElegido;
    }
    
    public ListaGenerica<Pasaporte> getPasaportesViajeros() {
        return pasaportesViajeros;
    }
    
    public void agregarPasaporte(String numeroPasaporte) throws BusquedaIncorrectaException, ListaException {
        this.pasaportesViajeros.agregarElemento(servPasaporte.buscarPasaporte(numeroPasaporte));
    }
    
    public void eliminarPasaporte(String numeroPasaporte) throws BusquedaIncorrectaException, ListaException {
        servPasaporte.eliminarPasaporte(pasaportesViajeros, numeroPasaporte);
    }
    
    public void vaciarPasaportes() {
        int pasaportes = pasaportesViajeros.getTamaño();
        for (int i = 0; i < pasaportes; i++) {
            try {
                pasaportesViajeros.eliminarNodo(0);
                asientosElegidos.getContenido(0).seleccionarLugar(false);
                asientosElegidos.eliminarNodo(0);
            } catch (ListaException e) {
            }
        }
    }
    
    public ListaGenerica<LugarDelAvion> getAsientosElegidos() {
        return asientosElegidos;
    }
    
    public int getBoletosSeleccionados() {
        return boletosSeleccionados;
    }
    
    public void validarVuelo() throws CreacionDeElementoException {
        if (aeropuertoOrigen == null) {
            throw new CreacionDeElementoException("No has selecionado una ciudad de Salida");
        }
        if (aeropuertoDestino == null) {
            throw new CreacionDeElementoException("No has selecionado una ciudad de Destino");
        }
        if (aerolineaElegida == null) {
            throw new CreacionDeElementoException("No has selecionado una Aerolinea");
        }
    }
    
    public void modificarCantidad(int modificacion) throws CreacionDeElementoException {
        boletosSeleccionados += modificacion;
        if (boletosSeleccionados > servPasaporte.getPasaportes().getTamaño()) {
            boletosSeleccionados -= modificacion;
            throw new CreacionDeElementoException("No puedes comprar mas boletos que los Pasaportes existentes ("+servPasaporte.getPasaportes().getTamaño()+")");
        }
        if (boletosSeleccionados <= 1) {
            boletosSeleccionados = 1;
        }
        comprarBoletos.modificarCantidad(boletosSeleccionados);
    }
    
    public void sePuedeComprar() throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        if (vueloElegido == null) {
            throw new CreacionDeElementoException("Aun no has seleccionado el vuelo");
        }
        
        int espaciosLibres = avionElegido.getEspaciosLibres();
        if (boletosSeleccionados > espaciosLibres) {
            throw new CreacionDeElementoException("El avion "+avionElegido.getCodigoDeAvion()+" tiene solo "+espaciosLibres+" lugares disponibles");
        }
        
        if (boletosSeleccionados < pasaportesViajeros.getTamaño()) {
            throw new CreacionDeElementoException("No se puede comprar menos boletos que pasaportes elegidos");
        }
        if (boletosSeleccionados > pasaportesViajeros.getTamaño()) {
            throw new CreacionDeElementoException("Aun no has seleccionado los pasaportes para todos los boletos");
        }
        Pasaporte pasaporteActual;
        boolean pasaporteValido;
        for (int i = 0; i < pasaportesViajeros.getTamaño(); i++) {
            pasaporteActual = pasaportesViajeros.getContenido(i);
            pasaporteValido = fechaPrograma.esFechaValida(pasaporteActual.getFechaVencimiento());
            if (!pasaporteValido) {
                aerolineaElegida.getControlReportes().añadirRechazado(pasaporteActual.getNoPasaporte());
                throw new CreacionDeElementoException("No se puede continuar porque el pasaporte de "+pasaporteActual.getNombre()+" se encuentra vencido");
            }
            if (!fechaPrograma.getEsFecha().compararFechas(vueloElegido.getFechaSalida(), pasaporteActual.getFechaVencimiento())) {
                aerolineaElegida.getControlReportes().añadirRechazado(pasaporteActual.getNoPasaporte());
                throw new CreacionDeElementoException("No se puede comprar un boleto para "+pasaporteActual.getNombre()+"\nPorque el pasaporte vence antes de la fecha de vuelo");
            }
            if (!aeropuertoOrigen.getPais().equals(pasaporteActual.getPaisActual())) {
                aerolineaElegida.getControlReportes().añadirRechazado(pasaporteActual.getNoPasaporte());
                throw new CreacionDeElementoException("No se puede comprar un boleto para "+pasaporteActual.getNombre()+"\nPorque no se encuentra en el pais de salida ");
            }
            boletoComprado(pasaporteActual.getNoPasaporte());
        }
    }
    
    private void boletoComprado(String numeroPasaporte) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        Reservacion reservacionActual;
        Pasaporte pasaporteActual;
        for (int i = 0; i < avionElegido.getPasajeros().getTamaño(); i++) {
            reservacionActual = avionElegido.getPasajeros().getContenido(i);
            pasaporteActual = servPasaporte.buscarPasaporte(reservacionActual.getNoPasaporte());
            if (reservacionActual.getNoPasaporte().equals(numeroPasaporte)) {
                aerolineaElegida.getControlReportes().añadirRechazado(pasaporteActual.getNoPasaporte());
                throw new CreacionDeElementoException("El pasajero "+pasaporteActual.getNombre()+" ya tiene un boleto comprado para este vuelo");
            }
        }
    }
    
    public void limpiarValoresBoleto() {
        cancelarCiudadOrigen();
        cancelarCiudadDestino();
        cancelarAerolinea();
        cancelarVuelo();
        vaciarPasaportes();
        boletosSeleccionados = 1;
        comprarBoletos.modificarCantidad(boletosSeleccionados);
    }
    
}
