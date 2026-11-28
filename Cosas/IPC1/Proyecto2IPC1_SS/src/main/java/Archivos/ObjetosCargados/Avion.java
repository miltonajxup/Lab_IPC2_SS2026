/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Archivos.ObjetosCargados;

import DisposicionesDelAvion.ListenersDeLugares;
import DisposicionesDelAvion.LugarDelAvion;
import Exceptions.BusquedaIncorrectaException;
import Pasajero.VerificacionComprarBoletos;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import Listas.ListaOrtogonal;
import java.io.Serializable;
import javax.swing.JButton;

/**
 *
 * @author millin-115
 */
public class Avion implements Serializable {
    
    private final String nombreAerolinea;
    private String aeropuertoActual;
    private final String codigoDeAvion;
    private int capacidadPasajeros;
    private int filas;
    private int columnas;
    private int columnaPasillo;
    private LugarDelAvion[][] lugares;
    private transient ListenersDeLugares listener;
    private final ListaOrtogonal<LugarDelAvion> lugaresAvion;
    private final ListaGenerica<Reservacion> pasajeros;
    private final int capacidadGasolina;
    private final double consumoPorMilla;
    
    public Avion (String nombreAerolinea, String aeropuertoActual, String codigoAvion, int capacidadGasolina, double consumoPorMilla) {
        this.nombreAerolinea = nombreAerolinea;
        this.aeropuertoActual = aeropuertoActual;
        this.codigoDeAvion = codigoAvion;
        this.filas = 50;
        this.columnas = 5;
        this.columnaPasillo = 2;
        this.lugaresAvion = new ListaOrtogonal<>();
        this.pasajeros = new ListaGenerica<>();
        this.capacidadGasolina = capacidadGasolina;
        this.consumoPorMilla = consumoPorMilla;
    }

    public String getNombreAerolinea() {
        return nombreAerolinea;
    }

    public String getAeropuertoActual() {
        return aeropuertoActual;
    }
    
    public void setAeropuertoActual(String aeropuerto) {
        this.aeropuertoActual = aeropuerto;
    }

    public String getCodigoDeAvion() {
        return codigoDeAvion;
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public int getCapacidadGasolina() {
        return capacidadGasolina;
    }

    public double getConsumoPorMilla() {
        return consumoPorMilla;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }
    
    public int getPasillo() {
        return columnaPasillo;
    }

    public void redimensionar(int filas, int columnas, int columnaPasillo) {
        this.filas = filas;
        this.columnas = columnas;
        this.columnaPasillo = columnaPasillo-1;
        crearLugares();
    }
    
    public void terminarCreacion(ListenersDeLugares listener) {
        this.listener = listener;
        crearLugares();
    }
    
    public int getLugaresSeleccionados() {
        return listener.getLugaresSeleccionados();
    }
    
    public void setValoresVuelo(VerificacionComprarBoletos verificacionBoletos) {
        listener.setValoresVuelo(verificacionBoletos);
    }
    
    public void desactivarEfectos() {
        listener.setEfectoActivado(false);
    }
    
    public void limpiar() {
        listener.limpiarLugaresSeleccionados();
    }
    
    public void agregarPasajero(Reservacion reservacion) throws ListaException {
        for (int i = 0; i < pasajeros.getTamaño(); i++) {
            if (reservacion.getCodigoVuelo().equals(pasajeros.getContenido(i).getCodigoVuelo()) && 
                    reservacion.getNoPasaporte().equals(pasajeros.getContenido(i).getNoPasaporte())) {
                return;
            }
        }
        pasajeros.agregarElemento(reservacion);
    }
    
    public ListaGenerica<Reservacion> getPasajeros() {
        return pasajeros;
    }
    
    public void crearLugares() {
        int numeroDeAsiento = 0;
        lugares = new LugarDelAvion[filas][columnas];
        for (int i = 0; i < lugares.length; i++) {
            for (int j = 0; j < lugares[0].length; j++) {
                lugares[i][j] = new LugarDelAvion();
                if (j == columnaPasillo) {
                    lugares[i][j].inicializarComoPasillo("Pasillo");
                    listener.listenerDePasillo(lugares[i][j].getBotonLugar());
                } else {
                    numeroDeAsiento++;
                    lugares[i][j].inicializarComoAsiento(numeroDeAsiento);
                    listener.listenerDeAsiento(lugares[i][j]);
                }
            }
        }
        capacidadPasajeros = filas*(columnas-1);
    }
    
    public void reservarLugares() {
        LugarDelAvion lugarActual;
        for (int i = 0; i < pasajeros.getTamaño(); i++) {
            try {
                lugarActual = buscarLugar(pasajeros.getContenido(i).getNoAsiento());
                lugarActual.ocuparLugar(true);
            } catch (BusquedaIncorrectaException | ListaException e) {
            }
        }
    }
    
    public int getLugaresOcupados() {
        int contador = 0;
        for (int i = 0; i < lugares.length; i++) {
            for (int j = 0; j < lugares[0].length; j++) {
                if (lugares[i][j].getEstaOcupado()) {
                    contador++;
                }
            }
        }
        return contador;
    }
    
    public LugarDelAvion[][] getLugares() {
        return lugares;
    }
    
    public LugarDelAvion buscarLugar(int numeroDeAsiento) throws BusquedaIncorrectaException {
        for (int i = 0; i < lugares.length; i++) {
            for (int j = 0; j < lugares[0].length; j++) {
                if (numeroDeAsiento == lugares[i][j].getNumeroDeAsiento()) {
                    return lugares[i][j];
                }
            }
        }
        throw new BusquedaIncorrectaException("No se encontro el lugar del avion numero "+numeroDeAsiento);
    }
    
    public JButton getBoton(int fila, int columna) {
        return lugares[fila][columna].getBotonLugar();
    }
    
    public ListaOrtogonal<LugarDelAvion> getLugaresAvion() {
        return lugaresAvion;
    }
    
    public JButton getBotonLugar(int fila, int columna) throws ListaException {
        return lugaresAvion.obtenerContenido(fila, columna).getBotonLugar();
    }
    
    public int getEspaciosLibres() {
        int espaciosLibres = 0;
        for (int i = 0; i < lugares.length; i++) {
            for (int j = 0; j < lugares[0].length; j++) {
                if (!lugares[i][j].getEstaOcupado()) {
                    espaciosLibres++;
                }
            }
        }
        return espaciosLibres;
    }
    
}
