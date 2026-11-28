/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ServiciosSistema;

import Archivos.GuardadoEnBinarios;
import Archivos.ObjetosCargados.Aeropuerto;
import Archivos.ObjetosCargados.Avion;
import DisposicionesDelAvion.ListenersDeLugares;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class ServiciosAviones {
    
    private final ServiciosAeropuerto servAeropuerto;
    private final ServiciosAerolineas servAerolineas;
    private final ListaGenerica<Avion> aviones;
    private final GuardadoEnBinarios binarios;
    private final String nombreCarpeta;
    private final String nombreArchivo;
    
    public ServiciosAviones(ServiciosAeropuerto servAeropuerto, ServiciosAerolineas servAerolineas, GuardadoEnBinarios binarios) {
        this.servAeropuerto = servAeropuerto;
        this.servAerolineas = servAerolineas;
        this.aviones = new ListaGenerica<>();
        this.binarios = binarios;
        this.nombreCarpeta = "Aviones";
        this.nombreArchivo = "avion";
    }

    public ListaGenerica<Avion> getAviones() {
        return aviones;
    }
    
    public String getNombreCarpeta() {
        return nombreCarpeta;
    }
    
    public String getNombreArchivo() {
        return nombreArchivo;
    }
    
    public Avion buscarPorCodigo(String codigo) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < aviones.getTamaño(); i++) {
            if (compararTextos(codigo, aviones.getContenido(i).getCodigoDeAvion())) {
                return aviones.getContenido(i);
            }
        }
        throw new BusquedaIncorrectaException("El codigo "+codigo+" de Avion no existe");
    }
    
    public int getIndiceAvion(String codigo) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < aviones.getTamaño(); i++) {
            if (compararTextos(codigo, aviones.getContenido(i).getCodigoDeAvion())) {
                return i;
            }
        }
        throw new BusquedaIncorrectaException("El codigo "+codigo+" de Avion no existe");
    }
    
    public void agregarAvion (Avion nuevo) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        //Revisa si la aerolinea existe
        servAerolineas.buscarPorNombre(nuevo.getNombreAerolinea());
        //Revias si la aerolinea esta en el aeropuerto
        Aeropuerto aeropuerto = servAeropuerto.busquedaAeropuertoNombre(nuevo.getAeropuertoActual());
        //Revisa si la aerolinea esta en el aeropuerto
        servAerolineas.existeEnAeropuerto(nuevo.getNombreAerolinea(), aeropuerto.getNombreAeropuerto());
        //Revisa si ya existe un avion con el mismo codigo
        revisarCodigo(nuevo.getCodigoDeAvion());
        aviones.agregarElemento(nuevo);
        aeropuerto.setCantidadDeAviones(1);
        terminarCreacion(nuevo);
        binarios.guardarEnBinario(nuevo, nombreCarpeta, nombreArchivo, aviones.getTamaño());
    }
    
    private void terminarCreacion(Avion avion) {
        ListenersDeLugares listener = new ListenersDeLugares();
        avion.terminarCreacion(listener);
        avion.reservarLugares();
    }
    
    private void revisarCodigo(String codigoAvion) throws CreacionDeElementoException, ListaException {
        for (int i = 0; i < aviones.getTamaño(); i++) {
            if (compararTextos(codigoAvion, aviones.getContenido(i).getCodigoDeAvion())) {
                throw new CreacionDeElementoException("Ya existe un avion con el codigo "+codigoAvion);
            }
        }
    }
    
    private boolean compararTextos(String palabra1, String palabra2) {
        return palabra1.toLowerCase().equals(palabra2.toLowerCase());
    }
    
}
