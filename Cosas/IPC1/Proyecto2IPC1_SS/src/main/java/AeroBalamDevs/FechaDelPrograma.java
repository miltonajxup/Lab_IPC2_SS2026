/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AeroBalamDevs;

import Exceptions.CreacionDeElementoException;
import ExtrasFrontent.EsUnaFecha;

/**
 *
 * @author millin-115
 */
public class FechaDelPrograma {
    
    private int dia;
    private int mes;
    private int año;
    private final int indiceDia;
    private final int indiceMes;
    private final int indiceAño;
    private final EsUnaFecha esFecha;
    
    public FechaDelPrograma() {
        this.dia = 30;
        this.mes = 10;
        this.año = 2025;
        this.indiceDia = 0;
        this.indiceMes = 1;
        this.indiceAño = 2;
        this.esFecha = new EsUnaFecha();
    }
    
    public EsUnaFecha getEsFecha() {
        return esFecha;
    }
    
    public String getFecha() {
        return dia+"/"+mes+"/"+año;
    }
    
    public void modificarDia(int modificacion) {
        dia += modificacion;
        if (dia > 31) {
            dia = 1;
            mes++;
        }
        if (mes > 12) {
            mes = 1;
            año++;
        }
    }
    
    public int getDia() {
        return dia;
    }
    
    public void setDia(int dia) {
        this.dia = dia;
    }
    
    public int getMes() {
        return mes;
    }
    
    public void setMes(int mes) {
        this.mes = mes;
    }
    
    public int getAño() {
        return año;
    }
    
    public void setAño(int año) {
        this.año = año;
    }
    
    public boolean esFechaValida(String fecha) throws CreacionDeElementoException {
        int[] fechaAComparar = esFecha.revisar(fecha);
        if (fechaAComparar[indiceAño] > año) {
            return true;
        } else if (fechaAComparar[indiceAño] == año) {
            if (fechaAComparar[indiceMes] == mes) {
                return fechaAComparar[indiceDia] > dia;
            } else return fechaAComparar[indiceMes] > mes;
        }
        return false;
    }
    
    public boolean esIgual(String fecha) throws CreacionDeElementoException {
        int[] fechaAComparar = esFecha.revisar(fecha);
        return fechaAComparar[indiceAño] == año && fechaAComparar[indiceMes] == mes && fechaAComparar[indiceDia] == dia;
    }
    
    public boolean esFechaValida(int dia, int mes, int año) {
        if (año > this.año) {
            return true;
        } else if (año == this.año) {
            if (mes == this.mes) {
                return dia > this.dia;
            } else return mes > this.mes;
        }
        return false;
    }
    
    public boolean esIgual (int dia, int mes, int año) {
        return año == this.año && mes == this.mes && dia == this.dia;
    }
    
}
