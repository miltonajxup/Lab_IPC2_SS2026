/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ServiciosSistema;

import Archivos.GuardadoEnBinarios;
import Archivos.ObjetosCargados.Tarjeta;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class ServiciosTarjeta {
    
    private final ServiciosPasaporte servPasaporte;
    private final ListaGenerica<Tarjeta> tarjetas;
    private final GuardadoEnBinarios binarios;
    private final String nombreCarpeta;
    private final String nombreArchivo;
    
    public ServiciosTarjeta(ServiciosPasaporte servPasaporte, GuardadoEnBinarios binarios) {
        this.servPasaporte = servPasaporte;
        this.tarjetas = new ListaGenerica<>();
        this.binarios = binarios;
        this.nombreCarpeta = "Tarjetas";
        this.nombreArchivo = "tarjeta";
    }

    public ListaGenerica<Tarjeta> getTarjetas() {
        return tarjetas;
    }
    
    public String getNombreCarpeta() {
        return nombreCarpeta;
    }
    
    public String getNombreArchivo() {
        return nombreArchivo;
    }
    
    public Tarjeta buscarPorCodigo(String numeroTarjeta) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < tarjetas.getTamaño(); i++) {
            if (numeroTarjeta.equals(tarjetas.getContenido(i).getNumeroTarjeta())) {
                return tarjetas.getContenido(i);
            }
        }
        throw new BusquedaIncorrectaException("No existe una tarjeta con el numero "+numeroTarjeta);
    }
    
    public Tarjeta buscarPorPasaporte(String numeroPasaporte) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < tarjetas.getTamaño(); i++) {
            if (numeroPasaporte.equals(tarjetas.getContenido(i).getNumeroPasaporte())) {
                return tarjetas.getContenido(i);
            }
        }
        throw new BusquedaIncorrectaException("No existe una tarjeta con el numero "+numeroPasaporte);
    }
    
    public Tarjeta obtenerSiExiste(String numeroPasaporte) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < tarjetas.getTamaño(); i++) {
            if (numeroPasaporte.equals(tarjetas.getContenido(i).getNumeroPasaporte())) {
                return tarjetas.getContenido(i);
            }
        }
        return null;
    }
    
    public void agregarTarjeta(Tarjeta nuevo) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < tarjetas.getTamaño(); i++) {
            if (nuevo.getNumeroTarjeta().equals(tarjetas.getContenido(i).getNumeroTarjeta())) {
                throw new CreacionDeElementoException("En el sistema ya existe la tarjeta con el numero "+nuevo.getNumeroTarjeta());
            }
        }
        servPasaporte.buscarPasaporte(nuevo.getNumeroPasaporte());
        tarjetas.agregarElemento(nuevo);
        binarios.guardarEnBinario(nuevo, nombreCarpeta, nombreArchivo, tarjetas.getTamaño());
    }
    
}
