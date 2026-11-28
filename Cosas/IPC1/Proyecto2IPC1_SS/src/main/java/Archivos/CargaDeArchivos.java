/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Archivos;

import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ManejoDelAeropuerto.Administrador.ManejoDeErrores;
import ManejoDelAeropuerto.VerificacionAlCrear.RenovacionPasaporte;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionAvion;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionDeAerolinea;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionDeAeropuerto;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionDistancia;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionPasaporte;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionReservacion;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionTarjeta;
import ManejoDelAeropuerto.VerificacionAlCrear.VerificacionVuelo;
import ManejoDelAeropuerto.VerificacionAlCrear.Verificadores;

/**
 *
 * @author millin-115
 */
public class CargaDeArchivos {
    
    private final VerificacionDeAeropuerto verificarAeropuerto;
    private final VerificacionDeAerolinea verificarAerolinea;
    private final VerificacionAvion verificarAvion;
    private final VerificacionDistancia verificarDistancia;
    private final VerificacionVuelo verificarVuelo;
    private final VerificacionPasaporte verificarPasaporte;
    private final VerificacionTarjeta verificarTarjeta;
    private final RenovacionPasaporte renovarPasaporte;
    private final VerificacionReservacion verificarReservacion;
    private ManejoDeErrores manejoErrores;
    
    public CargaDeArchivos(Verificadores verificadores) {
        this.verificarAeropuerto = verificadores.getVerificarAeropuerto();
        this.verificarAerolinea = verificadores.getVerificarAerolinea();
        this.verificarAvion = verificadores.getVerificarAvion();
        this.verificarDistancia = verificadores.getVerificarDistancia();
        this.verificarVuelo = verificadores.getVerificarVuelo();
        this.verificarPasaporte = verificadores.getVerificarPasaporte();
        this.verificarTarjeta = verificadores.getVerificarTarjeta();
        this.renovarPasaporte = verificadores.getRenovarPasaporte();
        this.verificarReservacion = verificadores.getVerificarReservacion();
    }
    
    public void controlesDeErrores(ManejoDeErrores manejoErrores) {
        this.manejoErrores = manejoErrores;
    }
    
    public void cargar(String linea) {
        String[] archivo = linea.split("\\(");
        String[] archivoLimpio = null;
        try {
            archivoLimpio = archivo[1].split("\\)");
        } catch (IndexOutOfBoundsException e) {
            String error;
            if (archivo[0].isBlank()) {
                error = "Se encontro una linea en blanco";
            } else {
                error = "Error en "+archivo[0];
            }
            manejoErrores.añadirArchivoErrado(error);
            manejoErrores.añadirErrores("Formato de carga Invalido 'TIPO(atributo1,atributo2,etc...)'");
        }
        if (archivoLimpio != null) {
            if ("aeropuerto".equals(archivo[0].toLowerCase())) {
                crearAeropuerto(archivoLimpio[0].split(","));
            } else if ("aerolinea".equals(archivo[0].toLowerCase()) || "aerolínea".equals(archivo[0].toLowerCase())) {
                crearAerolinea(archivoLimpio[0].split(","));
            } else if ("avion".equals(archivo[0].toLowerCase())) {
                crearAvion(archivoLimpio[0].split(","));
            } else if ("distancia".equals(archivo[0].toLowerCase())) {
                crearDistancia(archivoLimpio[0].split(","));
            } else if ("vuelo".equals(archivo[0].toLowerCase())) {
                crearVuelo(archivoLimpio[0].split(","));
            } else if ("pasaporte".equals(archivo[0].toLowerCase())) {
                crearPasaporte(archivoLimpio[0].split(","));
            } else if ("tarjeta".equals(archivo[0].toLowerCase())) {
                crearTarjeta(archivoLimpio[0].split(","));
            } else if ("renovacion_pasaporte".equals(archivo[0].toLowerCase())) {
                crearRenovacion(archivoLimpio[0].split(","));
            } else if ("reservacion".equals(archivo[0].toLowerCase())) {
                crearReservacion(archivoLimpio[0].split(","));
            }
        }
    }
    ///home/millin-115/Descargas/Reportes/prueba.txt
    private void crearAeropuerto(String[] atributos) {
        try {
            verificarAeropuerto.verificarAeropuerto(atributos[0], atributos[1], atributos[2]);
            manejoErrores.añadirArchivoGuardado("Archivo Aeropuerto "+atributos[0]+" guardado con exito");
        } catch (IndexOutOfBoundsException | CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            manejoErrores.añadirArchivoErrado("Error al agregar Aeropuerto "+atributos[0]);
            manejoErrores.añadirErrores(e.getMessage());
        }
    }
    
    private void crearAerolinea(String[] atributos) {
        try {
            verificarAerolinea.verificarAerolinea(atributos[0], atributos[1]);
            manejoErrores.añadirArchivoGuardado("Archivo Aerolinea "+atributos[1]+" guardado con exito");
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            manejoErrores.añadirArchivoErrado("Error al agregar Aerolinea "+atributos[1]);
            manejoErrores.añadirErrores(e.getMessage());
        }
    }
    
    
    private void crearAvion(String[] atributos) {
        try {
            verificarAvion.verificarAvion(atributos[0], atributos[1], atributos[2], atributos[3], atributos[4], atributos[5]);
            manejoErrores.añadirArchivoGuardado("Archivo Avion "+atributos[2]+" guardado con exito");
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            manejoErrores.añadirArchivoErrado("Error al agregar Avion "+atributos[2]);
            manejoErrores.añadirErrores(e.getMessage());
        }
    }
    
    
    private void crearDistancia(String[] atributos) {
        try {
            verificarDistancia.verificarDistancia(atributos[0], atributos[1], atributos[2]);
            manejoErrores.añadirArchivoGuardado("Archivo Distancia de "+atributos[0]+" hacia "+atributos[1]+" guardado con exito");
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            manejoErrores.añadirArchivoErrado("Error al agregar Distancia de "+atributos[0]+" hacia "+atributos[1]);
            manejoErrores.añadirErrores(e.getMessage());
        }
    }
    
    
    private void crearVuelo(String[] atributos) {
        try {
            verificarVuelo.verificarVuelo(atributos[0], atributos[1], atributos[2], atributos[3], atributos[4], atributos[5]);
            manejoErrores.añadirArchivoGuardado("Archivo Vuelo "+atributos[0]+" guardado con exito");
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            manejoErrores.añadirArchivoErrado("Error al agregar Vuelo "+atributos[0]);
            manejoErrores.añadirErrores(e.getMessage());
        }
    }
    
    
    private void crearPasaporte(String[] atributos) {
        try {
            verificarPasaporte.verificarPasaporte(atributos[0], atributos[1], atributos[2], atributos[3], atributos[4], atributos[5], atributos[6], atributos[7], atributos[8], atributos[9], atributos[10], atributos[11]);
            manejoErrores.añadirArchivoGuardado("Archivo Pasaporte "+atributos[5]+" guardado con exito");
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            manejoErrores.añadirArchivoErrado("Error al agregar el Pasaporte de "+atributos[5]);
            manejoErrores.añadirErrores(e.getMessage());
        }
    }
    
    
    private void crearTarjeta(String[] atributos) {
        try {
            verificarTarjeta.verificarTarjeta(atributos[0], atributos[1], atributos[2], atributos[3]);
            manejoErrores.añadirArchivoGuardado("Archivo Tarjeta "+atributos[0]+" guardado con exito");
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            manejoErrores.añadirArchivoErrado("Error al agregar la Tarjeta "+atributos[0]);
            manejoErrores.añadirErrores(e.getMessage());
        }
    }
    
    private void crearRenovacion(String[] atributos) {
        try {
            renovarPasaporte.revisarRenovacion(atributos[0], atributos[1]);
            manejoErrores.añadirArchivoGuardado("Renovacion del Pasaporte de "+atributos[0]+" guardado con exito");
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            manejoErrores.añadirArchivoErrado("Error al renovar el pasaporte de "+atributos[0]);
            manejoErrores.añadirErrores(e.getMessage());
        }
    }
    
    private void crearReservacion(String[] atributos) {
        try {
            verificarReservacion.verificarReservacion(atributos[0], atributos[1], atributos[2], atributos[3]);
            manejoErrores.añadirArchivoGuardado("Archivo Reservacion "+atributos[0]+" guardado con exito");
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            manejoErrores.añadirArchivoErrado("Error al agregar la reservacion del pasaporte "+atributos[0]);
            manejoErrores.añadirErrores(e.getMessage());
        }
    }
    
}
