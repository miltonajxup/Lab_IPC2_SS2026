/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AeroBalamDevs;

import ManejoDelAeropuerto.GestorAeropuerto;

/**
 *
 * @author millin-115
 */
public class AeroBalamDevs {
    
    public void inicializador() {
        
        GestorDelSistema gestorSistema = new GestorDelSistema();
        gestorSistema.inicializarSistema();
        
        GestorAeropuerto gestorAeropuerto = new GestorAeropuerto();
        gestorAeropuerto.inicializarUsuarios();
        
        ControladorDeVentanas controladorVentanas = new ControladorDeVentanas(gestorSistema, gestorAeropuerto);
        controladorVentanas.crearVentanas();
        
        //ControlDeArchivosDeTexto control = new ControlDeArchivosDeTexto();
        
    }
    
}
