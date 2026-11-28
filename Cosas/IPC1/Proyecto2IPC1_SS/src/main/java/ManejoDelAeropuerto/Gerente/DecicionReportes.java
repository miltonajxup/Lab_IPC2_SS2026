/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.Gerente;

import Exceptions.BusquedaIncorrectaException;
import Exceptions.ListaException;
import ManejoDelAeropuerto.Reportes.OpcionesReportes;
import ManejoDelAeropuerto.Usuarios.Administrador;
import ManejoDelAeropuerto.Usuarios.Gerente;
import ManejoDelAeropuerto.Usuarios.PersonalAeropuerto;

/**
 *
 * @author millin-115
 */
public class DecicionReportes {
    
    private final OpcionesReportes opcionesReportes;
    private final OpcionesPorAerolinea opcionesAerolinea;

    public DecicionReportes(OpcionesReportes opcionesReportes, OpcionesPorAerolinea opcionesAerolinea) {
        this.opcionesReportes = opcionesReportes;
        this.opcionesAerolinea = opcionesAerolinea;
    }
    
    public void decidirRerporte(PersonalAeropuerto personal) throws BusquedaIncorrectaException, ListaException {
        if (personal instanceof Administrador) {
            opcionesReportes.mostrarEstaVentana(true);
        } else if (personal instanceof Gerente) {
            opcionesAerolinea.opcionesGerente(personal);
        }
    }
    
}
