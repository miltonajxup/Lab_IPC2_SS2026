/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ordenamiento;

import AeroBalamDevs.GestorDelSistema;
import Exceptions.ListaException;

/**
 *
 * @author millin-115
 */
public class OrdenamientoDeListas {
    
    private final GestorDelSistema gestor;
    private OrdenarAeropuertos ordenAeropuertos;
    private OrdenarAerolineas ordenAerolineas;
    private OrdenarAviones ordenAviones;
    private OrdenarDistancias ordenDistancias;
    private OrdenarVuelos ordenVuelos;
    private OrdenarPasaportes ordenPasaportes;
    private OrdenarTarjetas ordenTarjetas;
    private OrdenarReservaciones ordenReservaciones;

    public OrdenamientoDeListas(GestorDelSistema gestor) {
        this.gestor = gestor;
    }
    
    public void crearOrdenamientos() {
        ordenAeropuertos = new OrdenarAeropuertos(this, gestor.getServAeropuerto().getAeropuertos());
        ordenAerolineas = new OrdenarAerolineas(this, gestor.getServAerolineas().getAerolineas());
        ordenAviones = new OrdenarAviones(this, gestor.getServAviones().getAviones());
        ordenDistancias = new OrdenarDistancias(this, gestor.getServDistancias().getDistancias());
        ordenVuelos = new OrdenarVuelos(this, gestor.getServVuelos().getVuelos());
        ordenPasaportes = new OrdenarPasaportes(this, gestor.getServPasaportes().getPasaportes());
        ordenTarjetas = new OrdenarTarjetas(this, gestor.getServTarjetas().getTarjetas());
        ordenReservaciones = new OrdenarReservaciones(this, gestor.getServReservaciones().getReservaciones());
    }
    
    public void ordenarAeropuertos() throws ListaException {
        ordenAeropuertos.ordenarAeropuertos();
    }
    
    public void ordenarAerolineas() throws ListaException {
        ordenAerolineas.ordenarAerolineas();
    }
    
    public void ordenarAviones() throws ListaException {
        ordenAviones.ordenarAviones();
    }
    
    public void ordenarDistancias() throws ListaException {
        ordenDistancias.ordenarDistancias();
    }
    
    public void ordenarVuelos() throws ListaException {
        ordenVuelos.ordenarVuelos();
    }
    
    public void ordenarPasaportes() throws ListaException {
        ordenPasaportes.ordenarPasaportes();
    }
    
    public void ordenarTarjetas() throws ListaException {
        ordenTarjetas.ordenarTarjetas();
    }
    
    public void ordenarReservaciones() throws ListaException {
        ordenReservaciones.ordenarReservaciones();
    }
    
    public String devolverMenor(String texto1, String texto2) {
        char letra1 = 0;
        char letra2 = 0;
        int indice = 0;
        while (true) {
            try {
                letra1 = texto1.charAt(indice);
            } catch (IndexOutOfBoundsException e) {
                return texto1;
            }
            try {
                letra2 = texto2.charAt(indice);
            } catch (IndexOutOfBoundsException e) {
                return texto2;
            }
            if (letra1 != letra2) {
                if (letra1 < letra2) {
                    return texto1;
                }
                if (letra1 > letra2) {
                    return texto2;
                }
            }
            indice++;
        }
    }
    
    public boolean primeroMenor(String texto1, String texto2) {
        char letra1 = 0;
        char letra2 = 0;
        int indice = 0;
        while (true) {
            try {
                letra1 = texto1.charAt(indice);
            } catch (IndexOutOfBoundsException e) {
                return true;
            }
            try {
                letra2 = texto2.charAt(indice);
            } catch (IndexOutOfBoundsException e) {
                return false;
            }
            if (letra1 != letra2) {
                return letra1 < letra2;
            }
            indice++;
        }
    }
    
    public boolean primeroMayor(String texto1, String texto2) {
        char letra1;
        char letra2;
        int indice = 0;
        while (true) {
            try {
                letra1 = texto1.charAt(indice);
            } catch (IndexOutOfBoundsException e) {
                return false;
            }
            try {
                letra2 = texto2.charAt(indice);
            } catch (IndexOutOfBoundsException e) {
                return true;
            }
            if (letra1 != letra2) {
                return letra1 > letra2;
            }
            indice++;
        }
    }
    
}
