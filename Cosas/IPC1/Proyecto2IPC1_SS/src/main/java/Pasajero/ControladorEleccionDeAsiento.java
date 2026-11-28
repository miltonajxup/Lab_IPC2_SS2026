/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pasajero;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Avion;
import Archivos.ObjetosCargados.Pasaporte;
import Archivos.ObjetosCargados.Reservacion;
import Archivos.ObjetosCargados.Tarjeta;
import Archivos.ObjetosCargados.Vuelo;
import DisposicionesDelAvion.BoletosRecomendados;
import DisposicionesDelAvion.LugarDelAvion;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import ServiciosSistema.ServiciosPasaporte;

/**
 *
 * @author millin-115
 */
public class ControladorEleccionDeAsiento {
    
    private final GestorDelSistema gestorSistema;
    private final ServiciosPasaporte servPasaporte;
    private final EleccionDeAsiento eleccionAsiento;
    private final VerificacionComprarBoletos verificacionBoletos;
    private final ListaGenerica<Pasaporte> pasaportesElegidos;
    private final BoletosRecomendados recomendaciones;
    private Avion avionElegido;
    private Vuelo vueloElegido;

    public ControladorEleccionDeAsiento(GestorDelSistema gestorSistema, EleccionDeAsiento eleccionAsiento, VerificacionComprarBoletos verificacionBoletos) {
        this.gestorSistema = gestorSistema;
        this.servPasaporte = gestorSistema.getServPasaportes();
        this.eleccionAsiento = eleccionAsiento;
        this.verificacionBoletos = verificacionBoletos;
        this.pasaportesElegidos = verificacionBoletos.getPasaportesViajeros();
        this.recomendaciones = new BoletosRecomendados();
    }
    
    public void colocarBotontes() throws ListaException {
        avionElegido = verificacionBoletos.getAvionElegido();
        avionElegido.setValoresVuelo(verificacionBoletos);
        
        if (verificacionBoletos.getBoletosSeleccionados() <= 1) {
            eleccionAsiento.mostrarBotonOpciones(false);
        } else {
            //recomendaciones.colocarRecomendaciones(avionElegido, verificacionBoletos.getBoletosSeleccionados());
        }
        
        eleccionAsiento.limpiarPanel();
        eleccionAsiento.setTamaño(avionElegido.getFilas(), avionElegido.getColumnas());
        
        for (int i = 0; i < avionElegido.getLugares().length; i++) {
            for (int j = 0; j < avionElegido.getLugares()[0].length; j++) {
                eleccionAsiento.agregarAFondo(avionElegido.getBoton(i, j));
            }
        }
    }
    
    public void crearReservacion() throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        vueloElegido = verificacionBoletos.getVueloElegido();
        int boletosSeleccionados = verificacionBoletos.getBoletosSeleccionados();
        ListaGenerica<LugarDelAvion> asientosSeleccionados = verificacionBoletos.getAsientosElegidos();
        if (asientosSeleccionados.getTamaño() < boletosSeleccionados) {
            throw new CreacionDeElementoException("No se han termindado de seleccionar todos los asientos");
        }
        
        Tarjeta tarjeta;
        Tarjeta tarjetaReserva = null;
        boolean tarjetaPropia;
        Pasaporte pasaporteActual;
        for (int i = 0; i < asientosSeleccionados.getTamaño(); i++) {
            
            pasaporteActual = pasaportesElegidos.getContenido(i);
            
            tarjeta = buscarTarjeta(pasaporteActual.getNoPasaporte());
            if (tarjeta != null) {
                tarjetaReserva = tarjeta;
                tarjetaPropia = true;
            } else {
                if (tarjetaReserva != null) {
                    tarjeta = tarjetaReserva;
                } else {
                    for (int j = i; j < pasaportesElegidos.getTamaño(); j++) {
                        tarjeta = buscarTarjeta(pasaportesElegidos.getContenido(j).getNoPasaporte());
                        if (tarjeta != null) {
                            break;
                        }
                    }
                }
                tarjetaPropia = false;
            }
            if (tarjeta == null) {
                volverAMenuPasajero();
                throw new CreacionDeElementoException("No se puede completar la compra porque ni un pasaporte esta vinculado a una tarjeta");
            }
            
            Reservacion reservacion = new Reservacion(pasaporteActual.getNoPasaporte(), vueloElegido.getCodigoVuelo(), tarjeta.getNumeroTarjeta(), asientosSeleccionados.getContenido(i).getNumeroDeAsiento());
            gestorSistema.getServReservaciones().agregarReservacion(reservacion);
            
            eleccionAsiento.mostrarMensaje("El vuleo de "+pasaporteActual.getNombre()+" se agrego correctamente");
            
            avionElegido.agregarPasajero(reservacion);
            
            
            tarjeta.setDineroActual(-vueloElegido.getPrecioBoleto());
            pasaporteActual.setGastosTarjeta(vueloElegido.getPrecioBoleto());
            pasaporteActual.setBoletosComprados(1);
            asientosSeleccionados.getContenido(i).ocuparLugar(true);
            
            if (!tarjetaPropia) {
                String propietario = servPasaporte.buscarPasaporte(tarjeta.getNumeroPasaporte()).getNombre();
                eleccionAsiento.mostrarMensaje("Debido a que "+pasaporteActual.getNombre()+" no tiene vinculado una tarjeta\nSe cargo a la tarjeta de "+propietario);
            }
            if (pasaporteActual.getContraseña() == null) {
                pasaporteActual.setContraseña("Co"+pasaporteActual.getNoPasaporte());
                eleccionAsiento.mostrarMensaje("Para "+pasaporteActual.getNombre()+" se creo la contraseña : "+pasaporteActual.getContraseña());
            }
        }
        volverAMenuPasajero();
    }
    
    private Tarjeta buscarTarjeta(String pasaporte) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        return gestorSistema.getServTarjetas().obtenerSiExiste(pasaporte);
    }
    
    public void volverAMenuPasajero() throws ListaException {
        avionElegido.limpiar();
        eleccionAsiento.volverMenuPasajero();
        verificacionBoletos.limpiarValoresBoleto();
        recomendaciones.vaciarRecomendaciones();
    }
    
}
