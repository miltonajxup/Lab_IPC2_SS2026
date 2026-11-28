/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ServiciosSistema;

import Archivos.GuardadoEnBinarios;
import Archivos.ObjetosCargados.Aerolinea;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import ManejoDelAeropuerto.ReportesAerolineas.ControlReportesAerolinea;

/**
 *
 * @author millin-115
 */
public class ServiciosAerolineas {
    
    private final ServiciosAeropuerto servAeropuerto;
    private final ListaGenerica<Aerolinea> aerolineas;
    private final GuardadoEnBinarios binarios;
    private final String nombreCarpeta;
    private final String nombreArchivo;
    
    public ServiciosAerolineas(ServiciosAeropuerto servAeropuerto, GuardadoEnBinarios binarios) {
        this.servAeropuerto = servAeropuerto;
        this.aerolineas = new ListaGenerica<>();
        this.binarios = binarios;
        this.nombreCarpeta = "Aerolineas";
        this.nombreArchivo = "aerolinea";
    }

    public ListaGenerica<Aerolinea> getAerolineas() {
        return aerolineas;
    }
    
    public String getNombreCarpeta() {
        return nombreCarpeta;
    }
    
    public String getNombreArchivo() {
        return nombreArchivo;
    }
    
    public Aerolinea buscarPorNombre (String nombreAerolinea) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < aerolineas.getTamaño(); i++) {
            if (compararTextos(nombreAerolinea, aerolineas.getContenido(i).getNombreAerolinea())) {
                return aerolineas.getContenido(i);
            }
        }
        throw new BusquedaIncorrectaException("La aerolinea "+nombreAerolinea+" no existe");
    }
    
    public void agregarAerolinea (Aerolinea nuevo) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        //Verifica si existe el aeropuerto
        servAeropuerto.busquedaAeropuertoNombre(nuevo.getNombreAeropuerto(0));
        
        for (int i = 0; i < aerolineas.getTamaño(); i++) {
            if (compararTextos(nuevo.getNombreAerolinea(), aerolineas.getContenido(i).getNombreAerolinea())) {
                aerolineas.getContenido(i).agregarAeropuerto(nuevo.getNombreAeropuerto(0));
                return;
            }
        }
        
        aerolineas.agregarElemento(nuevo);
        terminarDeCrear(nuevo);
        binarios.guardarEnBinario(nuevo, nombreCarpeta, nombreArchivo, aerolineas.getTamaño());
    }
    
    private void terminarDeCrear(Aerolinea aerolinea) {
        ControlReportesAerolinea controlReportes = new ControlReportesAerolinea();
        aerolinea.setControlReportes(controlReportes);
    }
    
    public void existeEnAeropuerto (String aerolinea, String aeropuerto) throws BusquedaIncorrectaException, ListaException {
        Aerolinea aerolineaBuscar = buscarPorNombre(aerolinea);
        for (int i = 0; i < aerolineaBuscar.getNombresAeropuertos().getTamaño(); i++) {
            if (compararTextos(aerolineaBuscar.getNombreAeropuerto(i), aeropuerto)) {
                return;
            }
        }
        throw new BusquedaIncorrectaException("La aerolinea "+aerolinea+" no existe en este Aeropuerto");
    }
    
    private boolean compararTextos(String palabra1, String palabra2) {
        return palabra1.toLowerCase().equals(palabra2.toLowerCase());
    }
    
}
