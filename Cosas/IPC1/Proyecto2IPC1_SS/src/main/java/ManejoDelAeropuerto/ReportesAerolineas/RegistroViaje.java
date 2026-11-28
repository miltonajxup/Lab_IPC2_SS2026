/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.ReportesAerolineas;

import java.io.Serializable;

/**
 *
 * @author millin-115
 */
public class RegistroViaje implements Serializable {
    
    private final String codigoAvion;
    private final int cantidadPasajeros;

    public RegistroViaje(String codigoAvion, int cantidadPasajeros) {
        this.codigoAvion = codigoAvion;
        this.cantidadPasajeros = cantidadPasajeros;
    }

    public String getCodigoAvion() {
        return codigoAvion;
    }

    public int getCantidadPasajeros() {
        return cantidadPasajeros;
    }
    
}
