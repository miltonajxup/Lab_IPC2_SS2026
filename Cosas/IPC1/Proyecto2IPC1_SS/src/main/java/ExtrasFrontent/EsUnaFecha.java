/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExtrasFrontent;

import Exceptions.CreacionDeElementoException;

/**
 *
 * @author millin-115
 */
public class EsUnaFecha {
    
    public int[] revisar(String fechaTexto) throws CreacionDeElementoException {
        String[] fechaPropuesta = fechaTexto.split("/");
        if (fechaPropuesta.length != 3) {
            throw new CreacionDeElementoException("Error al cargar la fecha, el formato debe de ser dia/mes/año");
        }
        int[] fecha = new int[fechaPropuesta.length];
        for (int i = 0; i < fechaPropuesta.length; i++) {
            try {
                fecha[i] = Integer.parseInt(fechaPropuesta[i]);
            } catch (NumberFormatException e) {
                throw new CreacionDeElementoException("Las fechas deben ser ingresadas en numeros");
            }
        }
        
        //El dia esta guardado en el indice 0
        //El mes esta guardado en el indice 1
        //El año esta guardado en el indice 2
        int indiceDia = 0;
        int indiceMes = 1;
        int indiceAño = 2;
        if (fecha[indiceDia] < 1 || fecha[indiceMes] < 1 || fecha[indiceAño] < 1900) {
            throw new CreacionDeElementoException("Error de carga de fecha por valores menores a 1 o antes del 1900");
        }
        if (fecha[indiceDia] > 31) {
            throw new CreacionDeElementoException("El dia no puede ser mayor a 31");
        }
        if (fecha[indiceMes] > 12) {
            throw new CreacionDeElementoException("El mes no puede ser mayor a 12");
        }
        return fecha;
        
    }
    
    public boolean compararFechas(String fechaTextoAnterior, String fechaTextoPosterior) throws CreacionDeElementoException {
        int[] fechaAnterior = revisar(fechaTextoAnterior);
        int[] fechaPosterior = revisar(fechaTextoPosterior);
        int indiceDia = 0;
        int indiceMes = 1;
        int indiceAño = 2;
        if (fechaAnterior[indiceAño] == fechaPosterior[indiceAño]) {
            if (fechaAnterior[indiceMes] == fechaPosterior[indiceMes]) {
                return fechaAnterior[indiceDia] <= fechaPosterior[indiceDia];
            }
            return fechaAnterior[indiceMes] < fechaPosterior[indiceMes];
        }
        return fechaAnterior[indiceAño] < fechaPosterior[indiceAño];
    }
}
