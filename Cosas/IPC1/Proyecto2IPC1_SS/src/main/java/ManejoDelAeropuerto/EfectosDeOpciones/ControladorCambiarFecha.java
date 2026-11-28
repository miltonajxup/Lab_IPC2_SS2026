/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.EfectosDeOpciones;

import AeroBalamDevs.FechaDelPrograma;
import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Vuelo;
import Exceptions.ControlAeropuertoException;
import Exceptions.CreacionDeElementoException;
import ExtrasFrontent.EsUnaFecha;
import ManejoDelAeropuerto.Animacion.VentanaAnimacionVuelo;

/**
 *
 * @author millin-115
 */
public class ControladorCambiarFecha {
    
    private final FechaDelPrograma fechaPrograma;
    private final VentanaAnimacionVuelo ventanaAnimacion;
    private final EsUnaFecha esFecha;
    private Vuelo vueloElegido;

    public ControladorCambiarFecha(GestorDelSistema gestorSistema) {
        this.fechaPrograma = gestorSistema.getFechaPrograma();
        this.ventanaAnimacion = new VentanaAnimacionVuelo();
        this.esFecha = new EsUnaFecha();
    }
    
    public void setVueloElegido(Vuelo vuelo) {
        this.vueloElegido = vuelo;
    }
    
    public void revisarFechaValida(String diaTexto, String mesTexto, String añoTexto) throws ControlAeropuertoException, CreacionDeElementoException {
        if ("cancelado".equals(vueloElegido.getEstadoVuelo())) {
            throw new ControlAeropuertoException("El vuelo no se puede posponer porque se encuentra "+vueloElegido.getEstadoVuelo());
        }
        if ("completado".equals(vueloElegido.getEstadoVuelo())) {
            throw new ControlAeropuertoException("El vuelo no se puede posponer porque se encuentra "+vueloElegido.getEstadoVuelo());
        }
        estaEnBlanco(diaTexto);
        estaEnBlanco(mesTexto);
        estaEnBlanco(añoTexto);
        int dia;
        int mes;
        int año;
        try {
             dia = Integer.parseInt(diaTexto);
             mes = Integer.parseInt(mesTexto);
             año = Integer.parseInt(añoTexto);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("Las fechas se escriben en numeros");
        }
        validarFecha(dia, mes, año);
    }
    
    private void estaEnBlanco(String texto) throws CreacionDeElementoException {
        if (texto.isBlank()) {
            throw new CreacionDeElementoException("No puedes dejar espacios en blanco");
        }
    }
    
    private void validarFecha(int dia, int mes, int año) throws CreacionDeElementoException {
        if (dia < 1 || mes < 1 || año < 2000) {
            throw new CreacionDeElementoException("Fecha invalida");
        }
        if (dia > 31) {
            throw new CreacionDeElementoException("Los meses solo tienen 31 dias, no puedes colocar un numero superior");
        }
        if (mes > 12) {
            throw new CreacionDeElementoException("Los años solo tienen 12 meses, no puedes colocar un numero superior");
        }
        if (fechaPrograma.esIgual(dia, mes, año) || !fechaPrograma.esFechaValida(dia, mes, año)) {
            throw new CreacionDeElementoException("Para posponer el vuelo, la fecha debe ser posterior a la fecha actual");
        }
        if (fechaVueloAnterior(dia, mes, año)) {
            throw new CreacionDeElementoException("Para posponer el vuelo, la fecha debe ser posterior a la actual fecha de salida");
        }
        vueloElegido.setFechaSalida(dia+"/"+mes+"/"+año);
        vueloElegido.setVueloRetrasado();
        ventanaAnimacion.mostrarMensaje("El vuelo se ha pospuesto correctamente \nFecha de salida "+vueloElegido.getFechaSalida());
    }
    
    private boolean fechaVueloAnterior(int dia, int mes, int año) throws CreacionDeElementoException {
        int fechaVuelo[] = esFecha.revisar(vueloElegido.getFechaSalida());
        int indiceAño = 2;
        int indiceMes = 1;
        int indiceDia = 0;
        
        if (año > fechaVuelo[indiceAño]) {
            return false;
        } else if (año == fechaVuelo[indiceAño]) {
            if (mes > fechaVuelo[indiceMes]) {
                return false;
            }
            if (mes == fechaVuelo[indiceMes]) {
                return dia <= fechaVuelo[indiceDia];
            }
        } 
        return true;
    }
}
