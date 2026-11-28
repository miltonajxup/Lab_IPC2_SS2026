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
public class Distancia implements Serializable {
    
    private final String aeropuertoOrigen;
    private final String aeropuertoDestino;
    private final int cantidadMillas;

    public Distancia(String aeropuertoOrigen, String aeropuertoDestino, int cantidadMillas) {
        this.aeropuertoOrigen = aeropuertoOrigen;
        this.aeropuertoDestino = aeropuertoDestino;
        this.cantidadMillas = cantidadMillas;
    }

    public String getAeropuertoOrigen() {
        return aeropuertoOrigen;
    }

    public String getAeropuertoDestino() {
        return aeropuertoDestino;
    }

    public int getCantidadMillas() {
        return cantidadMillas;
    }
    
}
