/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.VerificacionAlCrear;

import AeroBalamDevs.GestorDelSistema;
import ExtrasFrontent.EspacioEnBlanco;

/**
 *
 * @author millin-115
 */
public class Verificadores {
    
    private final EspacioEnBlanco espacioBlanco;
    private final VerificacionDeAeropuerto verificarAeropuerto;
    private final VerificacionDeAerolinea verificarAerolinea;
    private final VerificacionAvion verificarAvion;
    private final VerificacionDistancia verificarDistancia;
    private final VerificacionVuelo verificarVuelo;
    private final VerificacionPasaporte verificarPasaporte;
    private final VerificacionTarjeta verificarTarjeta;
    private final RenovacionPasaporte renovarPasaporte;
    private final VerificacionReservacion verificarReservacion;

    public Verificadores(GestorDelSistema gestorSistema) {
        this.espacioBlanco = new EspacioEnBlanco();
        this.verificarAeropuerto = new VerificacionDeAeropuerto(gestorSistema, espacioBlanco);
        this.verificarAerolinea = new VerificacionDeAerolinea(gestorSistema, espacioBlanco);
        this.verificarAvion = new VerificacionAvion(gestorSistema, espacioBlanco);
        this.verificarDistancia = new VerificacionDistancia(gestorSistema, espacioBlanco);
        this.verificarVuelo = new VerificacionVuelo(gestorSistema, espacioBlanco);
        this.verificarPasaporte = new VerificacionPasaporte(gestorSistema, espacioBlanco);
        this.verificarTarjeta = new VerificacionTarjeta(gestorSistema, espacioBlanco);
        this.renovarPasaporte = new RenovacionPasaporte(gestorSistema, espacioBlanco);
        this.verificarReservacion = new VerificacionReservacion(gestorSistema, espacioBlanco);
    }

    public VerificacionDeAeropuerto getVerificarAeropuerto() {
        return verificarAeropuerto;
    }

    public VerificacionDeAerolinea getVerificarAerolinea() {
        return verificarAerolinea;
    }

    public VerificacionAvion getVerificarAvion() {
        return verificarAvion;
    }

    public VerificacionDistancia getVerificarDistancia() {
        return verificarDistancia;
    }

    public VerificacionVuelo getVerificarVuelo() {
        return verificarVuelo;
    }

    public VerificacionPasaporte getVerificarPasaporte() {
        return verificarPasaporte;
    }

    public VerificacionTarjeta getVerificarTarjeta() {
        return verificarTarjeta;
    }
    
    public RenovacionPasaporte getRenovarPasaporte() {
        return renovarPasaporte;
    }

    public VerificacionReservacion getVerificarReservacion() {
        return verificarReservacion;
    }
    
}
