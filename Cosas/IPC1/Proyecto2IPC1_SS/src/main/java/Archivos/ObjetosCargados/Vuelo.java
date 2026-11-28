/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Archivos.ObjetosCargados;

import java.io.Serializable;

/**
 *
 * @author millin-115
 */
public class Vuelo implements Serializable {
    
    private final String codigoVuelo;
    private final String codigoAvion;
    private final String aeropuertoOrigen;
    private final String aeropuertoDestino;
    private final double precioBoleto;
    private String fechaSalida;
    private String estadoVuelo;

    public Vuelo(String codigoVuelo, String codigoAvion, String aeropuertoOrigen, String aeropuertoDestino, double precioBoleto, String fechaSalida) {
        this.codigoVuelo = codigoVuelo;
        this.codigoAvion = codigoAvion;
        this.aeropuertoOrigen = aeropuertoOrigen;
        this.aeropuertoDestino = aeropuertoDestino;
        this.precioBoleto = precioBoleto;
        this.fechaSalida = fechaSalida;
        this.estadoVuelo = "enEspera";
    }

    public String getCodigoVuelo() {
        return codigoVuelo;
    }

    public String getCodigoAvion() {
        return codigoAvion;
    }

    public String getAeropuertoOrigen() {
        return aeropuertoOrigen;
    }

    public String getAeropuertoDestino() {
        return aeropuertoDestino;
    }

    public double getPrecioBoleto() {
        return precioBoleto;
    }

    public String getFechaSalida() {
        return fechaSalida;
    }
    
    public void setFechaSalida(String nuevaFecha) {
        this.fechaSalida = nuevaFecha;
    }
    
    public String getEstadoVuelo() {
        return estadoVuelo;
    }
    
    public void setVueloCancelado() {
        estadoVuelo = "cancelado";
    }
    
    public void setVueloCompletado() {
        estadoVuelo = "completado";
    }
    
    public void setVueloRetrasado() {
        estadoVuelo = "retrasado";
    }
    
}
