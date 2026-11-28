/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.Reportes;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Aerolinea;
import Archivos.ObjetosCargados.Aeropuerto;
import Archivos.ObjetosCargados.Avion;
import Archivos.ObjetosCargados.Distancia;
import Archivos.ObjetosCargados.Pasaporte;
import Archivos.ObjetosCargados.Reservacion;
import Archivos.ObjetosCargados.Tarjeta;
import Archivos.ObjetosCargados.Vuelo;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import Pasajero.EfectosVentana.PlantillaEleccion;

/**
 *
 * @author millin-115
 */
public class ColocarListados {
    
    private final ListaGenerica<Aeropuerto> aeropuertos;
    private final ListaGenerica<Aerolinea> aerolineas;
    private final ListaGenerica<Avion> aviones;
    private final ListaGenerica<Distancia> distancias;
    private final ListaGenerica<Vuelo> vuelos;
    private final ListaGenerica<Pasaporte> pasaportes;
    private final ListaGenerica<Tarjeta> tarjetas;
    private final ListaGenerica<Reservacion> reservaciones;
    private final VentanaTodasLasListas ventanaListas;
    private final int columnas;

    public ColocarListados(GestorDelSistema gestor, VentanaTodasLasListas ventanaListas) {
        this.aeropuertos = gestor.getServAeropuerto().getAeropuertos();
        this.aerolineas = gestor.getServAerolineas().getAerolineas();
        this.aviones = gestor.getServAviones().getAviones();
        this.distancias = gestor.getServDistancias().getDistancias();
        this.vuelos = gestor.getServVuelos().getVuelos();
        this.pasaportes = gestor.getServPasaportes().getPasaportes();
        this.tarjetas = gestor.getServTarjetas().getTarjetas();
        this.reservaciones = gestor.getServReservaciones().getReservaciones();
        this.ventanaListas = ventanaListas;
        this.columnas = 1;
    }
    
    public void colocarListas() throws ListaException {
        colocarAeropuertos(false);
        colocarAerolineas(false);
        colocarAviones(false);
        colocarDistancias(false);
        colocarVuelos(false);
        colocarPasaportes(false);
        colocarTarjetas(false);
        colocarReservacion(false);
    }
    
    public void colocarAeropuertos(boolean invertir) throws ListaException {
        ventanaListas.limpiarPanel(ventanaListas.getEspacioAeropuertos());
        ventanaListas.setTamaño(ventanaListas.getEspacioAeropuertos(), aeropuertos.getTamaño(), columnas);
        
        if (invertir) {
            for (int i = aeropuertos.getTamaño()-1; i >= 0; i--) {
                crearAeropuerto(aeropuertos.getContenido(i));
            }
        } else {
            for (int i = 0; i < aeropuertos.getTamaño(); i++) {
                crearAeropuerto(aeropuertos.getContenido(i));
            }
        }
        
    }
    
    private void crearAeropuerto(Aeropuerto aeropuerto) {
        PlantillaEleccion plantilla = new PlantillaEleccion(false);
        plantilla.setTexto1("Aeropuerto : "+aeropuerto.getNombreAeropuerto());
        ventanaListas.agregarComponente(ventanaListas.getEspacioAeropuertos(), plantilla);
    }
    
    public void colocarAerolineas(boolean invertir) throws ListaException {
        ventanaListas.limpiarPanel(ventanaListas.getEspacioAerolineas());
        ventanaListas.setTamaño(ventanaListas.getEspacioAerolineas(), aerolineas.getTamaño(), columnas);
        
        if (invertir) {
            for (int i = aerolineas.getTamaño()-1; i >= 0; i--) {
                crearAerolineas(aerolineas.getContenido(i));
            }
        } else {
            for (int i = 0; i < aerolineas.getTamaño(); i++) {
                crearAerolineas(aerolineas.getContenido(i));
            }
        }
        
    }
    
    private void crearAerolineas(Aerolinea aerolinea) {
        PlantillaEleccion plantilla = new PlantillaEleccion(false);
        plantilla.setTexto1("Aerolinea : "+aerolinea.getNombreAerolinea());
        ventanaListas.agregarComponente(ventanaListas.getEspacioAerolineas(), plantilla);
    }
    
    public void colocarAviones(boolean invertir) throws ListaException {
        ventanaListas.limpiarPanel(ventanaListas.getEspacioAviones());
        ventanaListas.setTamaño(ventanaListas.getEspacioAviones(), aviones.getTamaño(), columnas);
        
        if (invertir) {
            for (int i = aviones.getTamaño()-1; i >= 0; i--) {
                crearAviones(aviones.getContenido(i));
            }
        } else {
            for (int i = 0; i < aviones.getTamaño(); i++) {
                crearAviones(aviones.getContenido(i));
            }
        }
        
    }
    
    private void crearAviones(Avion avion) {
        PlantillaEleccion plantilla = new PlantillaEleccion(false);
        plantilla.setTexto1("Codigo de Avion : "+avion.getCodigoDeAvion());
        plantilla.setTexto2("Aerolinea a la que pertenece : "+avion.getNombreAerolinea());
        ventanaListas.agregarComponente(ventanaListas.getEspacioAviones(), plantilla);
    }
    
    public void colocarDistancias(boolean invertir) throws ListaException {
        ventanaListas.limpiarPanel(ventanaListas.getEspacioDistancias());
        ventanaListas.setTamaño(ventanaListas.getEspacioDistancias(), distancias.getTamaño(), columnas);
        
        if (invertir) {
            for (int i = distancias.getTamaño()-1; i >= 0; i--) {
                crearDistancia(distancias.getContenido(i));
            }
        } else {
            for (int i = 0; i < distancias.getTamaño(); i++) {
                crearDistancia(distancias.getContenido(i));
            }
        }
        
    }
    
    private void crearDistancia(Distancia distancia) {
        PlantillaEleccion plantilla = new PlantillaEleccion(false);
        plantilla.setTexto1("Aeropuerto Origen : "+distancia.getAeropuertoOrigen());
        plantilla.setTexto2("Aeropuerto Destino : "+distancia.getAeropuertoDestino());
        plantilla.setTexto3("Distancia : "+distancia.getCantidadMillas()+" millas");
        ventanaListas.agregarComponente(ventanaListas.getEspacioDistancias(), plantilla);
    }
    
    public void colocarVuelos(boolean invertir) throws ListaException {
        ventanaListas.limpiarPanel(ventanaListas.getEspacioVuelos());
        ventanaListas.setTamaño(ventanaListas.getEspacioVuelos(), vuelos.getTamaño(), columnas);
        
        if (invertir) {
            for (int i = vuelos.getTamaño()-1; i >= 0; i--) {
                crearVuelo(vuelos.getContenido(i));
            }
        } else {
            for (int i = 0; i < vuelos.getTamaño(); i++) {
                crearVuelo(vuelos.getContenido(i));
            }
        }
        
    }
    
    private void crearVuelo(Vuelo vuelo) {
        PlantillaEleccion plantilla = new PlantillaEleccion(false);
        plantilla.setTexto1("Codigo de Vuelo : "+vuelo.getCodigoVuelo());
        plantilla.setTexto2("Fecha de salida : "+vuelo.getFechaSalida());
        ventanaListas.agregarComponente(ventanaListas.getEspacioVuelos(), plantilla);
    }
    
    public void colocarPasaportes(boolean invertir) throws ListaException {
        ventanaListas.limpiarPanel(ventanaListas.getEspacioPasaportes());
        ventanaListas.setTamaño(ventanaListas.getEspacioPasaportes(), pasaportes.getTamaño(), columnas);
        
        if (invertir) {
            for (int i = pasaportes.getTamaño()-1; i >= 0; i--) {
                crearPasaporte(pasaportes.getContenido(i));
            }
        } else {
            for (int i = 0; i < pasaportes.getTamaño(); i++) {
                crearPasaporte(pasaportes.getContenido(i));
            }
        }
        
    }
    
    private void crearPasaporte(Pasaporte pasaporte) {
        PlantillaEleccion plantilla = new PlantillaEleccion(false);
        plantilla.setTexto1("Numero de Pasaporte : "+pasaporte.getNoPasaporte());
        plantilla.setTexto2("Nombre : "+pasaporte.getNombre());
        ventanaListas.agregarComponente(ventanaListas.getEspacioPasaportes(), plantilla);
    }
    
    public void colocarTarjetas(boolean invertir) throws ListaException {
        ventanaListas.limpiarPanel(ventanaListas.getEspacioTarjetas());
        ventanaListas.setTamaño(ventanaListas.getEspacioTarjetas(), tarjetas.getTamaño(), columnas);
        
        if (invertir) {
            for (int i = tarjetas.getTamaño()-1; i >= 0; i--) {
                crearTarjeta(tarjetas.getContenido(i));
            }
        } else {
            for (int i = 0; i < tarjetas.getTamaño(); i++) {
                crearTarjeta(tarjetas.getContenido(i));
            }
        }
        
    }
    
    private void crearTarjeta(Tarjeta tarjeta) {
        PlantillaEleccion plantilla = new PlantillaEleccion(false);
        plantilla.setTexto1("Numero de Tarjeta : "+tarjeta.getNumeroTarjeta());
        plantilla.setTexto2("Numero de Pasaporte : "+tarjeta.getNumeroPasaporte());
        ventanaListas.agregarComponente(ventanaListas.getEspacioTarjetas(), plantilla);
    }
    
    public void colocarReservacion(boolean invertir) throws ListaException {
        ventanaListas.limpiarPanel(ventanaListas.getEspacioReservaciones());
        ventanaListas.setTamaño(ventanaListas.getEspacioReservaciones(), reservaciones.getTamaño(), columnas);
        
        if (invertir) {
            for (int i = reservaciones.getTamaño()-1; i >= 0; i--) {
                crearResservacion(reservaciones.getContenido(i));
            }
        } else {
            for (int i = 0; i < reservaciones.getTamaño(); i++) {
                crearResservacion(reservaciones.getContenido(i));
            }
        }
        
    }
    
    private void crearResservacion(Reservacion reservacion) {
        PlantillaEleccion plantilla = new PlantillaEleccion(false);
        plantilla.setTexto1("Numero de Pasaporte : "+reservacion.getNoPasaporte());
        plantilla.setTexto2("Codigo de Vuelo"+reservacion.getCodigoVuelo());
        plantilla.setTexto3("Asiento numero : "+reservacion.getNoAsiento());
        ventanaListas.agregarComponente(ventanaListas.getEspacioReservaciones(), plantilla);
    }
    
}
