/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ServiciosSistema;

import Archivos.GuardadoEnBinarios;
import Archivos.ObjetosCargados.Aerolinea;
import Archivos.ObjetosCargados.Avion;
import Archivos.ObjetosCargados.Vuelo;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class ServiciosVuelo {
    
    private final ServiciosAeropuerto servAeropuerto;
    private final ServiciosAerolineas servAerolineas;
    private final ServiciosAviones servAviones;
    private final ServiciosDistancia servDistancias;
    private final ListaGenerica<Vuelo> vuelos;
    private final GuardadoEnBinarios binarios;
    private final String nombreCarpeta;
    private final String nombreArchivo;

    public ServiciosVuelo(ServiciosAeropuerto servAeropuerto, ServiciosAerolineas servAerolineas, ServiciosAviones servAviones, ServiciosDistancia servDistancias, GuardadoEnBinarios binarios) {
        this.servAeropuerto = servAeropuerto;
        this.servAerolineas = servAerolineas;
        this.servAviones = servAviones;
        this.servDistancias = servDistancias;
        this.vuelos = new ListaGenerica<>();
        this.binarios = binarios;
        this.nombreCarpeta = "Vuelos";
        this.nombreArchivo = "vuelo";
    }

    public ListaGenerica<Vuelo> getVuelos() {
        return vuelos;
    }
    
    public String getNombreCarpeta() {
        return nombreCarpeta;
    }
    
    public String getNombreArchivo() {
        return nombreArchivo;
    }
    
    public Vuelo buscarPorCodigo(String codigo) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < vuelos.getTamaño(); i++) {
            if (compararTextos(codigo, vuelos.getContenido(i).getCodigoVuelo())) {
                return vuelos.getContenido(i);
            }
        }
        throw new BusquedaIncorrectaException("El codigo de vuelo '"+codigo+"' no existe");
    }
    
    public void agregarVuelo(Vuelo nuevo) throws BusquedaIncorrectaException, ListaException {
        revisarCodigoDeVuelo(nuevo.getCodigoVuelo());
        Avion avion = servAviones.buscarPorCodigo(nuevo.getCodigoAvion());
        servAeropuerto.busquedaAeropuertoNombre(nuevo.getAeropuertoOrigen());
        servAeropuerto.busquedaAeropuertoNombre(nuevo.getAeropuertoDestino());
        
        existenAerolineas(avion, nuevo);
        
        existeDistancia(nuevo);
        
        vuelos.agregarElemento(nuevo);
        binarios.guardarEnBinario(nuevo, nombreCarpeta, nombreArchivo, vuelos.getTamaño());
    }
    
    private void existenAerolineas(Avion avion, Vuelo vuelo) throws BusquedaIncorrectaException, ListaException {
        Aerolinea aerolinea = servAerolineas.buscarPorNombre(avion.getNombreAerolinea());
        aerolinea.existeEnAeropuerto(vuelo.getAeropuertoOrigen());
        aerolinea.existeEnAeropuerto(vuelo.getAeropuertoDestino());
    }
    
    private void existeDistancia(Vuelo vuelo) throws BusquedaIncorrectaException, ListaException {
        servDistancias.viajarDistancia(vuelo.getAeropuertoOrigen(), vuelo.getAeropuertoDestino());
    }
    
    private void revisarCodigoDeVuelo(String codigoDeVuelo) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < vuelos.getTamaño(); i++) {
            if (compararTextos(codigoDeVuelo, vuelos.getContenido(i).getCodigoVuelo())) {
                throw new BusquedaIncorrectaException("El codigo de vuelo '"+codigoDeVuelo+"' ya existe");
            }
        }
    }
    
    private boolean compararTextos(String palabra1, String palabra2) {
        return palabra1.toLowerCase().equals(palabra2.toLowerCase());
    }
    
    
}
