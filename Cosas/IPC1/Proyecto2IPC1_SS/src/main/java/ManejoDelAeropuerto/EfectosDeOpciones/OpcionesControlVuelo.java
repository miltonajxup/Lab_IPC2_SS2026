/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.EfectosDeOpciones;

import AeroBalamDevs.FechaDelPrograma;
import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Avion;
import Archivos.ObjetosCargados.Vuelo;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import ManejoDelAeropuerto.ControlDeUsuarioAeropuerto;
import ManejoDelAeropuerto.ControlDelOperador.VentanaControlVuelo;
import ManejoDelAeropuerto.Usuarios.Operador;
import ManejoDelAeropuerto.Usuarios.PersonalAeropuerto;
import ManejoDelAeropuerto.VentanaDeOpciones;
import Pasajero.EfectosVentana.PlantillaEleccion;
import ServiciosSistema.ServiciosAviones;
import ServiciosSistema.ServiciosVuelo;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author millin-115
 */
public class OpcionesControlVuelo {
    
    private final ServiciosVuelo servVuelo;
    private final ListaGenerica<Vuelo> vuelos;
    private final ServiciosAviones servAvion;
    private final ControlDeUsuarioAeropuerto controlAeropuerto;
    private final VentanaDeOpciones ventanaDeOpciones;
    private final VentanaControlVuelo ventanaControlVuelo;
    private Vuelo vueloElegido;

    public OpcionesControlVuelo(GestorDelSistema gestorSistema, ControlDeUsuarioAeropuerto controlAeropuerto, VentanaDeOpciones ventanaDeOpciones, VentanaControlVuelo ventanaControlVuelo) {
        this.servVuelo = gestorSistema.getServVuelos();
        this.vuelos = servVuelo.getVuelos();
        this.servAvion = gestorSistema.getServAviones();
        this.controlAeropuerto = controlAeropuerto;
        this.ventanaDeOpciones = ventanaDeOpciones;
        this.ventanaControlVuelo = ventanaControlVuelo;
    }
    
    public Vuelo getVueloElegido() {
        return vueloElegido;
    }
    
    public void filtarVuelo(PersonalAeropuerto personal) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        ventanaDeOpciones.setTamaño(vuelos.getTamaño(), 1);
        if (controlAeropuerto.esAdministrador()) {
            agregarOpcionesAdministrador();
        } else if (controlAeropuerto.esGerente()) {
            agregarOpcionesGerente(personal);
        } else if (controlAeropuerto.esOperador()) {
            agregarOpcionesOperador(((Operador)personal));
        }
    }
    
    private void agregarOpcionesAdministrador() throws ListaException {
        for (int i = 0; i < vuelos.getTamaño(); i++) {
            crearPlantilla(vuelos.getContenido(i));
        }
    }
    
    private void agregarOpcionesGerente(PersonalAeropuerto personal) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < vuelos.getTamaño(); i++) {
            comprobarAerolinea(personal, vuelos.getContenido(i));
        }
    }
    
    private void agregarOpcionesOperador(Operador operador) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < vuelos.getTamaño(); i++) {
            if (compararTexto(operador.getAeropuerto(), vuelos.getContenido(i).getAeropuertoOrigen())) {
                comprobarAerolinea(operador, vuelos.getContenido(i));
            }
        }
    }
    
    private void comprobarAerolinea(PersonalAeropuerto personal, Vuelo vuelo) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        Avion avion = servAvion.buscarPorCodigo(vuelo.getCodigoAvion());
        if (compararTexto(personal.getAerolinea(), avion.getNombreAerolinea())) {
            crearPlantilla(vuelo);
        }
    }
    
    private void crearPlantilla(Vuelo vuelo) {
        PlantillaEleccion plantilla = new PlantillaEleccion("Elegir");
        plantilla.setTexto1("Vuelo "+vuelo.getCodigoVuelo());
        plantilla.setTexto2("Fecha de salida : "+vuelo.getFechaSalida());
        plantilla.setTexto3("Destino : "+vuelo.getAeropuertoDestino());
        efectoPlantilla(plantilla, vuelo);
        ventanaDeOpciones.agregarComponente(plantilla);
    }
    
    private void efectoPlantilla(PlantillaEleccion plantilla, Vuelo vuelo) {
        ActionListener agregar = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarVuelo(vuelo);
            }
        };
        plantilla.setActionListener(agregar);
    }
    
    private void agregarVuelo(Vuelo vuelo) {
        ventanaControlVuelo.setVuelo(vuelo);
        ventanaControlVuelo.escribirVuelo(vuelo.getCodigoVuelo());
        ventanaControlVuelo.escribirFecha(vuelo.getFechaSalida());
        ventanaControlVuelo.escribirEstadoVuelo(vuelo.getEstadoVuelo());
        ventanaControlVuelo.mostrarOpcionesPosponer(false);
        ventanaDeOpciones.mostrarEstaVentana(false);
        ventanaControlVuelo.mostrarVentana(true);
    }
    
    private boolean compararTexto(String texto1, String texto2) {
        return texto1.equals(texto2);
    }
    
}
