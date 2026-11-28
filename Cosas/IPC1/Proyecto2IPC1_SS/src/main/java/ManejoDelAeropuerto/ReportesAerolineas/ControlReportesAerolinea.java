/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.ReportesAerolineas;

import Archivos.ObjetosCargados.Distancia;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import java.io.Serializable;

/**
 *
 * @author millin-115
 */
public class ControlReportesAerolinea implements Serializable {
    
    private final ListaGenerica<Ruta> rutas;
    private final ListaGenerica<String> rechazados;
    private final ListaGenerica<ReporteSucursal> sucursales;

    public ControlReportesAerolinea() {
        this.rutas = new ListaGenerica<>();
        this.rechazados = new ListaGenerica<>();
        this.sucursales = new ListaGenerica<>();
    }
    
    public ListaGenerica<String> getRechazados() {
        return rechazados;
    }

    public ListaGenerica<ReporteSucursal> getSucursales() {
        return sucursales;
    }
    
    public void añadirRechazado(String numeroPasaporte) throws ListaException {
        for (int i = 0; i < rechazados.getTamaño(); i++) {
            if (numeroPasaporte.equals(rechazados.getContenido(i))) {
                return;
            }
        }
        rechazados.agregarElemento(numeroPasaporte);
    }
    
    public void anadirReporteVuelo(String codigoAvion, int cantidadPasajeros, Distancia distancia) throws ListaException {
        reportarSalida(distancia.getAeropuertoOrigen());
        
        RegistroViaje registro = new RegistroViaje(codigoAvion, cantidadPasajeros);
        Ruta rutaActual;
        for (int i = 0; i < rutas.getTamaño(); i++) {
            rutaActual = rutas.getContenido(i);
            if (distancia.getAeropuertoOrigen().equals(rutaActual.getOrigen()) && 
                    distancia.getAeropuertoDestino().equals(rutaActual.getDestino())) {
                rutaActual.agregarRegistro(registro);
                rutaActual.aumentarVecesRecorridas(1);
                return;
            }
        }
        Ruta nuevo = new Ruta(distancia.getAeropuertoOrigen(), distancia.getAeropuertoDestino());
        nuevo.agregarRegistro(registro);
        rutas.agregarElemento(nuevo);
    }
    
    private void reportarSalida(String aeropuertoSalida) throws ListaException {
        ReporteSucursal sucursalActual;
        for (int i = 0; i < sucursales.getTamaño(); i++) {
            sucursalActual = sucursales.getContenido(i);
            if (aeropuertoSalida.equals(sucursalActual.getSucursal())) {
                sucursalActual.aumentarVueloRealizado(1);
                return;
            }
        }
        ReporteSucursal nuevo = new ReporteSucursal(aeropuertoSalida);
        sucursales.agregarElemento(nuevo);
    }
    
    public ListaGenerica<Ruta> ordenarAMasConcurrida() throws ListaException {
        Ruta auxiliar;
        Ruta anterior;
        int posicion;
        int repeticiones = rutas.getTamaño();
        for (int i = 1; i < repeticiones; i++) {
            posicion = i;
            auxiliar = rutas.getContenido(i);
            anterior = rutas.getContenido(posicion-1);
            while (posicion > 0 && anterior.getVecesRecorridas() > auxiliar.getVecesRecorridas()) {
                posicion--;
                anterior = rutas.getContenido(posicion);
            }
            rutas.eliminarNodo(i);
            rutas.agregarEnIndice(auxiliar, posicion);
            
            if (posicion < i) {
                i = posicion;
            }
        }
        return rutas;
    }
    
}
