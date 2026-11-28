/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.VerificacionAlCrear;

import AeroBalamDevs.GestorDelSistema;
import ExtrasFrontent.EspacioEnBlanco;
import ManejoDelAeropuerto.GestorAeropuerto;

/**
 *
 * @author millin-115
 */
public class VerificadoresPersonalAeropuerto {
    
    private final EspacioEnBlanco espacioBlanco;
    private final VerificacionAdministrador verificarAdministrador;
    private final VerificacionGerente verificarGerente;
    private final VerificacionOperador verificarOperador;

    public VerificadoresPersonalAeropuerto(GestorAeropuerto gestorAeropuerto, GestorDelSistema gestorSistema) {
        this.espacioBlanco = new EspacioEnBlanco();
        this.verificarAdministrador = new VerificacionAdministrador(gestorAeropuerto, espacioBlanco);
        this.verificarGerente = new VerificacionGerente(gestorAeropuerto, gestorSistema, espacioBlanco);
        this.verificarOperador = new VerificacionOperador(gestorAeropuerto, gestorSistema, espacioBlanco);
    }

    public VerificacionAdministrador getVerificarAdministrador() {
        return verificarAdministrador;
    }

    public VerificacionGerente getVerificarGerente() {
        return verificarGerente;
    }

    public VerificacionOperador getVerificarOperador() {
        return verificarOperador;
    }
    
}
