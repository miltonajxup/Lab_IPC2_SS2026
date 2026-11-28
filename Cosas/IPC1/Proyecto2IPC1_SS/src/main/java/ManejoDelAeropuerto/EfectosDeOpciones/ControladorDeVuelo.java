/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.EfectosDeOpciones;

import AeroBalamDevs.FechaDelPrograma;
import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Aerolinea;
import Archivos.ObjetosCargados.Aeropuerto;
import Archivos.ObjetosCargados.Avion;
import Archivos.ObjetosCargados.Distancia;
import Archivos.ObjetosCargados.Pasaporte;
import Archivos.ObjetosCargados.Reservacion;
import Archivos.ObjetosCargados.Vuelo;
import DisposicionesDelAvion.LugarDelAvion;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.ControlAeropuertoException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import ManejoDelAeropuerto.Animacion.HiloAnimacion;
import ManejoDelAeropuerto.Animacion.VentanaAnimacionVuelo;
import ServiciosSistema.ServiciosAerolineas;
import ServiciosSistema.ServiciosAeropuerto;
import ServiciosSistema.ServiciosAviones;
import ServiciosSistema.ServiciosDistancia;
import ServiciosSistema.ServiciosPasaporte;

/**
 *
 * @author millin-115
 */
public class ControladorDeVuelo {
    
    private final FechaDelPrograma fechaPrograma;
    private final ServiciosAviones servAvion;
    private final ServiciosDistancia servDistancia;
    private final ServiciosPasaporte servPasaporte;
    private final ServiciosAeropuerto servAeropuerto;
    private final ServiciosAerolineas servAerolineas;
    private final VentanaAnimacionVuelo ventanaAnimacion;
    private Vuelo vueloElegido;

    public ControladorDeVuelo(GestorDelSistema gestor) {
        this.fechaPrograma = gestor.getFechaPrograma();
        this.servAvion = gestor.getServAviones();
        this.servDistancia = gestor.getServDistancias();
        this.servPasaporte = gestor.getServPasaportes();
        this.servAeropuerto = gestor.getServAeropuerto();
        this.servAerolineas = gestor.getServAerolineas();
        this.ventanaAnimacion = new VentanaAnimacionVuelo();
    }
    
    public void setVueloElegido(Vuelo vueloElegido) {
        this.vueloElegido = vueloElegido;
    }
    
    public String getFechaVuelo() {
        return vueloElegido.getFechaSalida();
    }
    
    public String getEstadoVuelo() {
        return vueloElegido.getEstadoVuelo();
    }
    
    public void iniciarVuelo() throws ControlAeropuertoException, CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        if (!"enEspera".equals(vueloElegido.getEstadoVuelo()) && !"retrasado".equals(vueloElegido.getEstadoVuelo())) {
            throw new ControlAeropuertoException("No puedes iniciar el vuelo, Estado : "+vueloElegido.getEstadoVuelo());
        }
        if (!fechaPrograma.esIgual(vueloElegido.getFechaSalida())) {
            throw new ControlAeropuertoException("Solo se puede iniciar un vuelo en su fecha de salida");
        }
        Distancia distancia = servDistancia.viajarDistancia(vueloElegido.getAeropuertoOrigen(), vueloElegido.getAeropuertoDestino());
        Avion avion = servAvion.buscarPorCodigo(vueloElegido.getCodigoAvion());
        Aeropuerto aeropuertoOrigen = servAeropuerto.busquedaAeropuertoNombre(vueloElegido.getAeropuertoOrigen());
        Aeropuerto aeropuertoDestino = servAeropuerto.busquedaAeropuertoNombre(vueloElegido.getAeropuertoDestino());
        
        animacionDeVuelo(aeropuertoOrigen, aeropuertoDestino);
        
        aeropuertoOrigen.setCantidadDeAviones(-1);
        aeropuertoDestino.setCantidadDeAviones(1);
        
        avion.setAeropuertoActual(aeropuertoDestino.getNombreAeropuerto());
        
        reportarVuelo(avion, distancia);
        
        reubicarPasajero(avion, aeropuertoDestino, distancia);
        vueloElegido.setVueloCompletado();
    }
    
    private void animacionDeVuelo(Aeropuerto aeropuertoOrigen, Aeropuerto aeropuertoDestino) {
        ventanaAnimacion.mostrarVentana(true);
        ventanaAnimacion.escribirOrigen(aeropuertoOrigen.getCiudad(), aeropuertoOrigen.getNombreAeropuerto());
        ventanaAnimacion.escribirDestino(aeropuertoDestino.getCiudad(), aeropuertoDestino.getNombreAeropuerto());
        HiloAnimacion hilo = new HiloAnimacion(ventanaAnimacion);
        hilo.start();
    }
    
    private void reportarVuelo(Avion avion, Distancia distancia) throws BusquedaIncorrectaException, ListaException {
        Aerolinea aerolinea = servAerolineas.buscarPorNombre(avion.getNombreAerolinea());
        aerolinea.getControlReportes().anadirReporteVuelo(avion.getCodigoDeAvion(), avion.getPasajeros().getTamaño(), distancia);
    }
    
    private void reubicarPasajero(Avion avion, Aeropuerto aeropuertoDestino, Distancia distancia) throws BusquedaIncorrectaException, ListaException {
        ListaGenerica<Reservacion> pasajeros = avion.getPasajeros();
        Pasaporte pasaporteActual;
        for (int i = 0; i < avion.getPasajeros().getTamaño(); i++) {
            pasaporteActual = servPasaporte.buscarPasaporte(pasajeros.getContenido(i).getNoPasaporte());
            pasaporteActual.setPaisActual(aeropuertoDestino.getPais());
            pasaporteActual.actualizarMillasRecorridas(distancia.getCantidadMillas());
        }
        
        desocuparAvion(avion);
        
    }
    
    private void desocuparAvion(Avion avion) throws ListaException {
        LugarDelAvion[][] lugares = avion.getLugares();
        for (int i = 0; i < lugares.length; i++) {
            for (int j = 0; j < lugares[0].length; j++) {
                if (lugares[i][j].getEstaOcupado()) {
                    lugares[i][j].ocuparLugar(false);
                }
            }
        }
        
        int tamaño = avion.getPasajeros().getTamaño();
        for (int i = 0; i < tamaño; i++) {
            avion.getPasajeros().eliminarNodo(0);
        }
    }
    
    public void cancelarVuelo() throws ControlAeropuertoException {
        if (!"completado".equals(vueloElegido.getEstadoVuelo())) {
            vueloElegido.setVueloCancelado();
        } else {
            throw new ControlAeropuertoException("Ya no es posible cancelar el vuelo porque ya se completo");
        }
    }
    
}
