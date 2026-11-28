/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Archivos.ObjetosCargados;

import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import ManejoDelAeropuerto.ReportesAerolineas.ControlReportesAerolinea;
import java.io.Serializable;

/**
 *
 * @author millin-115
 */
public class Aerolinea implements Serializable {
    
    private final ListaGenerica<String> nombresAeropuertos;
    private final String nombreAerolinea;
    private ControlReportesAerolinea controlReportes;
    
    public Aerolinea(String nombreAeropuerto, String nombreAerolinea) {
        this.nombresAeropuertos = new ListaGenerica<>();
        this.nombresAeropuertos.agregarElemento(nombreAeropuerto);
        this.nombreAerolinea = nombreAerolinea;
    }

    public ListaGenerica<String> getNombresAeropuertos() {
        return nombresAeropuertos;
    }
    
    public String getNombreAeropuerto (int indice) throws ListaException {
        return nombresAeropuertos.getContenido(indice);
    }
    
    public void existeEnAeropuerto(String aeropuerto) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < nombresAeropuertos.getTamaño(); i++) {
            if (aeropuerto.equals(nombresAeropuertos.getContenido(i))) {
                return;
            }
        }
        throw new BusquedaIncorrectaException("La aerolinea "+nombreAerolinea+" no se encuentra en el aeropuerto "+aeropuerto);
    }

    public void agregarAeropuerto(String aeropuertoExtra) throws CreacionDeElementoException, ListaException {
        for (int i = 0; i < nombresAeropuertos.getTamaño(); i++) {
            if (aeropuertoExtra.toLowerCase().equals(nombresAeropuertos.getContenido(i).toLowerCase())) {
                throw new CreacionDeElementoException("La aerolinea "+nombreAerolinea+" ya existe en el Aeropuerto "+aeropuertoExtra);
            }
        }
        nombresAeropuertos.agregarElemento(aeropuertoExtra);
    }

    public String getNombreAerolinea() {
        return nombreAerolinea;
    }

    public ControlReportesAerolinea getControlReportes() {
        return controlReportes;
    }

    public void setControlReportes(ControlReportesAerolinea controlReportes) {
        this.controlReportes = controlReportes;
    }
    
}
