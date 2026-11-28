/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Archivos.ObjetosCargados;

import Archivos.GuardadoEnBinarios;
import java.io.Serializable;

/**
 *
 * @author millin-115
 */
public class Pasaporte implements Serializable {
    
    private final String noPasaporte;
    private String contraseña;
    private final String fechaNacimiento;
    private final String nacionalidad;
    private String estadoCivil;
    private final String nombre;
    private final String apellidos;
    private final String sexo;
    private  String fechaVencimiento;
    private final String fechaEmision;
    private String paisActual;
    private int millasRecorridas;
    private int boletosComprados;
    private double gastosTarjeta;
    
    public Pasaporte(String noPasaporte, String contraseña, String fechaNacimiento,
            String nacionalidad, String estadoCivil, String nombre, String apellidos, 
            String sexo, String fechaVencimiento, String fechaEmision,
            String paisActual, int millasRecorridas) {
        this.noPasaporte = noPasaporte;
        this.contraseña = contraseña;
        this.fechaNacimiento = fechaNacimiento;
        this.nacionalidad = nacionalidad;
        this.estadoCivil = estadoCivil;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.sexo = sexo;
        this.fechaVencimiento = fechaVencimiento;
        this.fechaEmision = fechaEmision;
        this.paisActual = paisActual;
        this.millasRecorridas = millasRecorridas;
    }

    public String getNoPasaporte() {
        return noPasaporte;
    }

    public String getContraseña() {
        return contraseña;
    }
    
    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }
    
    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getSexo() {
        return sexo;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }
    
    public void setFechaVencimiento(String nuevaFecha) {
        this.fechaVencimiento = nuevaFecha;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public String getPaisActual() {
        return paisActual;
    }
    
    public void setPaisActual(String paisActual) {
        this.paisActual = paisActual;
    }

    public int getMillasRecorridas() {
        return millasRecorridas;
    }
    
    public void actualizarMillasRecorridas(int millasExtra) {
        this.millasRecorridas += millasExtra;
    }
    
    public int getBoletosComprados() {
        return boletosComprados;
    }
    
    public void setBoletosComprados(int boletoExtra) {
        this.boletosComprados += boletoExtra;
    }
    
    public double getGastosTarjeta() {
        return gastosTarjeta;
    }
    
    public void setGastosTarjeta(double modificacion) {
        this.gastosTarjeta += modificacion;
    }

}
