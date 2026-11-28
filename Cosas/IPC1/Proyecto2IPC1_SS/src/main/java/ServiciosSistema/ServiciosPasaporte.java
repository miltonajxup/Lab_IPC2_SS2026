/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ServiciosSistema;

import Archivos.GuardadoEnBinarios;
import Archivos.ObjetosCargados.Pasaporte;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class ServiciosPasaporte {
    
    private final ListaGenerica<Pasaporte> pasaportes;
    private final ServiciosAeropuerto servAeropuerto;
    private final GuardadoEnBinarios binarios;
    private final String nombreCarpeta;
    private final String nombreArchivo;
    
    public ServiciosPasaporte(ServiciosAeropuerto servAeropuerto, GuardadoEnBinarios binarios) {
        this.pasaportes = new ListaGenerica<>();
        this.servAeropuerto = servAeropuerto;
        this.binarios = binarios;
        this.nombreCarpeta = "Pasaportes";
        this.nombreArchivo = "pasaporte";
    }

    public ListaGenerica<Pasaporte> getPasaportes() {
        return pasaportes;
    }
    
    public String getNombreCarpeta() {
        return nombreCarpeta;
    }
    
    public String getNombreArchivo() {
        return nombreArchivo;
    }
    
    public Pasaporte buscarPasaporte(String numeroPasaporte) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < pasaportes.getTamaño(); i++) {
            if (compararTextos(numeroPasaporte, pasaportes.getContenido(i).getNoPasaporte())) {
                return pasaportes.getContenido(i);
            }
        }
        throw new BusquedaIncorrectaException("El pasaporte "+numeroPasaporte+" no existe");
    }
    
    public int getIndicePasaporte (ListaGenerica<Pasaporte> lista, String numeroPasaporte) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < lista.getTamaño(); i++) {
            if (compararTextos(numeroPasaporte, lista.getContenido(i).getNoPasaporte())) {
                return i;
            }
        }
        throw new BusquedaIncorrectaException("El pasaporte "+numeroPasaporte+" no existe");
    }  
    
    private void existePasaporte(String numeroPasaporte) throws CreacionDeElementoException, ListaException {
        for (int i = 0; i < pasaportes.getTamaño(); i++) {
            if (numeroPasaporte.equals(pasaportes.getContenido(i).getNoPasaporte())) {
                throw new CreacionDeElementoException("No se puede agregar el pasaporte porque ya existe un pasaporte con el numero "+numeroPasaporte);
            }
        }
    }
    
    public void eliminarPasaporte (ListaGenerica<Pasaporte> lista, String numeroPasaporte) throws BusquedaIncorrectaException, ListaException {
        lista.eliminarNodo(getIndicePasaporte(lista, numeroPasaporte));
    }
    
    public void agregarPasaporte(Pasaporte nuevo) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        existePasaporte(nuevo.getNoPasaporte());
        servAeropuerto.busquedaPorPais(nuevo.getPaisActual());
        pasaportes.agregarElemento(nuevo);
        binarios.guardarEnBinario(nuevo, nombreCarpeta, nombreArchivo, pasaportes.getTamaño());
        
    }
    
    private boolean compararTextos(String palabra1, String palabra2) {
        return palabra1.toLowerCase().equals(palabra2.toLowerCase());
    }
    
}
