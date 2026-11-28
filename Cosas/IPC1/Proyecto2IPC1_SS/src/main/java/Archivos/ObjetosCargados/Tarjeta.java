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
public class Tarjeta implements Serializable {
    
    private final String numeroTarjeta;
    private final String numeroPasaporte;
    private double dineroActual;
    private final int codigoCVC;

    public Tarjeta(String numeroTarjeta, String numeroPasaporte, double dineroActual, int codigoCVC) {
        this.numeroTarjeta = numeroTarjeta;
        this.numeroPasaporte = numeroPasaporte;
        this.dineroActual = dineroActual;
        this.codigoCVC = codigoCVC;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public String getNumeroPasaporte() {
        return numeroPasaporte;
    }

    public double getDineroActual() {
        return dineroActual;
    }
    
    public void setDineroActual(double modificacion) {
        this.dineroActual += modificacion;
    }

    public int getCodigoCVC() {
        return codigoCVC;
    }
    
}
