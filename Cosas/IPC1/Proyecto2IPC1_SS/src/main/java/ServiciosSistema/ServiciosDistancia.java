/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ServiciosSistema;

import Archivos.GuardadoEnBinarios;
import Archivos.ObjetosCargados.Distancia;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class ServiciosDistancia {
    
    private final ServiciosAeropuerto servAeropuertos;
    private final ListaGenerica<Distancia> distancias;
    private final GuardadoEnBinarios binarios;
    private final String nombreCarpeta;
    private final String nombreArchivo;

    public ServiciosDistancia(ServiciosAeropuerto servAeropuertos, GuardadoEnBinarios binarios) {
        this.servAeropuertos = servAeropuertos;
        this.distancias = new ListaGenerica<>();
        this.binarios = binarios;
        this.nombreCarpeta = "Distancias";
        this.nombreArchivo = "distancia";
    }
    
    public ListaGenerica<Distancia> getDistancias() {
        return distancias;
    }
    
    public String getNombreCarpeta() {
        return nombreCarpeta;
    }
    
    public String getNombreArchivo() {
        return nombreArchivo;
    }
    
    public Distancia buscarPorOrigen(String aeropuertoOrigen, String aeropuertoDestino) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < distancias.getTamaño(); i++) {
            if (compararTextos(aeropuertoOrigen, distancias.getContenido(i).getAeropuertoOrigen()) && 
                    compararTextos(aeropuertoDestino, distancias.getContenido(i).getAeropuertoDestino())) {
                return distancias.getContenido(i);
            }
        }
        throw new BusquedaIncorrectaException("La distancia de el aeropuerto "+aeropuertoOrigen+" hacia "+aeropuertoDestino+" no esta registrada");
    }
    
    public void agregarDistancia(Distancia nuevo) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        if (nuevo.getCantidadMillas() <= 0) {
            throw new CreacionDeElementoException("La distancia es invalida");
        }
        //Busca si existen los aeropuertos
        servAeropuertos.busquedaAeropuertoNombre(nuevo.getAeropuertoOrigen());
        servAeropuertos.busquedaAeropuertoNombre(nuevo.getAeropuertoDestino());
        
        verificarDistancia(nuevo);
        
        distancias.agregarElemento(nuevo);
        binarios.guardarEnBinario(nuevo, nombreCarpeta, nombreArchivo, distancias.getTamaño());
    }
    
    public Distancia viajarDistancia (String aeropuertoOrigen, String aeropuertoDestino) throws BusquedaIncorrectaException, ListaException {
        servAeropuertos.busquedaAeropuertoNombre(aeropuertoOrigen);
        servAeropuertos.busquedaAeropuertoNombre(aeropuertoDestino);
        for (int i = 0; i < distancias.getTamaño(); i++) {
            Distancia distanciaActual = distancias.getContenido(i);
            if (compararTextos(aeropuertoOrigen, distanciaActual.getAeropuertoOrigen()) &&
                    compararTextos(aeropuertoDestino, distanciaActual.getAeropuertoDestino())) {
                return distancias.getContenido(i);
            }
        }
        throw new BusquedaIncorrectaException("La distancia de el aeropuerto "+aeropuertoOrigen+" hacia "+aeropuertoDestino+" no esta registrada");
    }
    
    private void verificarDistancia(Distancia distancia) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < distancias.getTamaño(); i++) {
            if (compararTextos(distancia.getAeropuertoOrigen(), distancias.getContenido(i).getAeropuertoOrigen()) &&
                    compararTextos(distancia.getAeropuertoDestino(), distancias.getContenido(i).getAeropuertoDestino())) {
                throw new CreacionDeElementoException("La distancia de "+distancia.getAeropuertoOrigen()+" hacia "+distancia.getAeropuertoDestino()+" ya esta registrada");
            }
        }
    }
    
    private boolean compararTextos(String palabra1, String palabra2) {
        return palabra1.toLowerCase().equals(palabra2.toLowerCase());
    }
    
}
