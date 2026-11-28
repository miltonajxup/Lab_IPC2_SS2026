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
public class Reservacion implements Serializable {
    
    private final String noPasaporte;
    private final String codigoVuelo;
    private final String noTarjeta;
    private int noAsiento;

    public Reservacion(String noPasaporte, String codigoVuelo, String noTarjeta, int noAsiento) {
        this.noPasaporte = noPasaporte;
        this.codigoVuelo = codigoVuelo;
        this.noTarjeta = noTarjeta;
        this.noAsiento = noAsiento;
    }

    public String getNoPasaporte() {
        return noPasaporte;
    }

    public String getCodigoVuelo() {
        return codigoVuelo;
    }

    public String getNoTarjeta() {
        return noTarjeta;
    }

    public int getNoAsiento() {
        return noAsiento;
    }

    public void setNoAsiento(int nuevoAsiento) {
        this.noAsiento = nuevoAsiento;
    }

}
