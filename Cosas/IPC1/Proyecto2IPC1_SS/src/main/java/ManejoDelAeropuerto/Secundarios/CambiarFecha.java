/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.Secundarios;

import AeroBalamDevs.FechaDelPrograma;
import EleccionesDeUsuarios.OpcionesDeAeropuerto;
import Exceptions.CreacionDeElementoException;
import ExtrasFrontent.EsUnaFecha;
import ManejoDelAeropuerto.OpcionesUsuarioAeropuerto;

/**
 *
 * @author millin-115
 */
public class CambiarFecha {
    
    private final FechaDelPrograma fechaPrograma;
    private final EsUnaFecha esFecha;
    private final OpcionesDeAeropuerto opcionesDeAeropuerto;
    private final OpcionesUsuarioAeropuerto opcionesUsuario;

    public CambiarFecha(FechaDelPrograma fechaPrograma, OpcionesDeAeropuerto opcionesDeAeropuerto, OpcionesUsuarioAeropuerto opcionesUsuario) {
        this.fechaPrograma = fechaPrograma;
        this.esFecha = fechaPrograma.getEsFecha();
        this.opcionesDeAeropuerto = opcionesDeAeropuerto;
        this.opcionesUsuario = opcionesUsuario;
    }
    
    public void cambiarFecha(String fechaTexto) throws CreacionDeElementoException {
        int[] nuevaFecha = esFecha.revisar(fechaTexto);
        fechaPrograma.setDia(nuevaFecha[0]);
        fechaPrograma.setMes(nuevaFecha[1]);
        fechaPrograma.setAño(nuevaFecha[2]);
        opcionesDeAeropuerto.escribirFecha();
        opcionesUsuario.escribirFecha();
    }
    
}
