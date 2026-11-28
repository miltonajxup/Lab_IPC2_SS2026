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
public class ReporteSucursal implements Serializable {
    
    private final String sucursal;
    private int vuelosRealizados;

    public ReporteSucursal(String sucursal) {
        this.sucursal = sucursal;
        this.vuelosRealizados = 1;
    }

    public String getSucursal() {
        return sucursal;
    }

    public int getVuelosRealizados() {
        return vuelosRealizados;
    }
    
    public void aumentarVueloRealizado(int modificacion) {
        this.vuelosRealizados += modificacion;
    }
    
}
