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
public class Aeropuerto implements Serializable {
    
    private final String nombreAeropuerto;
    private final String ciudad;
    private final String Pais;
    private int cantidadDeAviones;

    public Aeropuerto(String nombreAeropuerto, String ciudad, String Pais) {
        this.nombreAeropuerto = nombreAeropuerto;
        this.ciudad = ciudad;
        this.Pais = Pais;
        this.cantidadDeAviones = 0;
    }

    public String getNombreAeropuerto() {
        return nombreAeropuerto;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getPais() {
        return Pais;
    }

    public int getCantidadDeAviones() {
        return cantidadDeAviones;
    }

    public void setCantidadDeAviones(int modificacion) {
        this.cantidadDeAviones += modificacion;
    }
    
}
