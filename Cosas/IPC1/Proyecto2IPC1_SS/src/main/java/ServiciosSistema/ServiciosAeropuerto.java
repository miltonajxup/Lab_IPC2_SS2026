/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ServiciosSistema;

import Archivos.GuardadoEnBinarios;
import Archivos.ObjetosCargados.Aeropuerto;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class ServiciosAeropuerto {
    
    private final ListaGenerica<Aeropuerto> aeropuertos;
    private final GuardadoEnBinarios binarios;
    private final String nombreCarpeta;
    private final String nombreArchivo;
    
    public ServiciosAeropuerto(GuardadoEnBinarios binarios) {
        this.aeropuertos = new ListaGenerica<>();
        this.binarios = binarios;
        this.nombreCarpeta = "Aeropuertos";
        this.nombreArchivo = "aeropuerto";
    }
    
    public ListaGenerica<Aeropuerto> getAeropuertos() {
        return aeropuertos;
    }
    
    public String getNombreCarpeta() {
        return nombreCarpeta;
    }
    
    public String getNombreArchivo() {
        return nombreArchivo;
    }
    
    public Aeropuerto busquedaAeropuertoNombre (String nombreAeropuerto) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < aeropuertos.getTamaño(); i++) {
            if (compararTextos(nombreAeropuerto, aeropuertos.getContenido(i).getNombreAeropuerto())) {
                return aeropuertos.getContenido(i);
            }
        }
        throw new BusquedaIncorrectaException("El aeropuerto "+nombreAeropuerto+" no existe");
    }
    
    public Aeropuerto busquedaPorCiudad (String ciudad) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < aeropuertos.getTamaño(); i++) {
            if (compararTextos(ciudad, aeropuertos.getContenido(i).getCiudad())) {
                return aeropuertos.getContenido(i);
            }
        }
        throw new BusquedaIncorrectaException("En la ciudad "+ciudad+" no existe o no tiene un aeropuerto");
    }
    
    public Aeropuerto busquedaPorPais(String pais) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < aeropuertos.getTamaño(); i++) {
            if (compararTextos(pais, aeropuertos.getContenido(i).getPais())) {
                return aeropuertos.getContenido(i);
            }
        }
        throw new BusquedaIncorrectaException("El pais "+pais+" no se encuentra registrado en la base de datos");
    }
    
    public void agregarAeropuerto (Aeropuerto nuevo) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        String paisActual;
        String ciudadActual;
        String aeropuertoActual;
        
        for (int i = 0; i < aeropuertos.getTamaño(); i++) {
            paisActual = aeropuertos.getContenido(i).getPais();
            ciudadActual = aeropuertos.getContenido(i).getCiudad();
            aeropuertoActual = aeropuertos.getContenido(i).getNombreAeropuerto();
            
            if (compararTextos(nuevo.getNombreAeropuerto(), aeropuertoActual)) {
                throw new CreacionDeElementoException("El nombre "+nuevo.getNombreAeropuerto()+" ya se encuentra en uso");
            }
            if (compararTextos(nuevo.getPais(), paisActual)) {
                if (compararTextos(nuevo.getCiudad(), ciudadActual)) {
                    throw new CreacionDeElementoException("No pueden haber dos aeropuertos en la misma ciudad");
                }
            }
        }
        
        aeropuertos.agregarElemento(nuevo);
        binarios.guardarEnBinario(nuevo, nombreCarpeta, nombreArchivo, aeropuertos.getTamaño());
    }
    
    private boolean compararTextos(String palabra1, String palabra2) {
        return palabra1.toLowerCase().equals(palabra2.toLowerCase());
    }
    
}
