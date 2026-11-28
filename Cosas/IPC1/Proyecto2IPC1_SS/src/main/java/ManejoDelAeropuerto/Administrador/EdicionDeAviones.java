/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.Administrador;

import Archivos.ObjetosCargados.Avion;
import DisposicionesDelAvion.LugarDelAvion;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ExtrasFrontent.EspacioEnBlanco;

/**
 *
 * @author millin-115
 */
public class EdicionDeAviones {
    
    private Avion avion;
    private final EspacioEnBlanco espacioBlanco;
    
    public EdicionDeAviones() {
        this.espacioBlanco = new EspacioEnBlanco();
    }
    
    public String getCodigo() {
        return avion.getCodigoDeAvion();
    }
    
    public void setAvion(Avion avion) {
        this.avion = avion;
    }
    
    public void verificarValores(String valorFilas, String valorColumnas, String valorColumnaPasillo) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        espacioBlanco.verificar(valorFilas);
        espacioBlanco.verificar(valorColumnas);
        espacioBlanco.verificar(valorColumnaPasillo);
        
        int filas;
        int columnas;
        int pasillo;
        try {
            filas = Integer.parseInt(valorFilas);
            columnas = Integer.parseInt(valorColumnas);
            pasillo = Integer.parseInt(valorColumnaPasillo);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("Los valores tienen que ser ingresados en numeros");
        }
        int espacios = filas * (columnas-1);
        int espaciosOcupados = avion.getPasajeros().getTamaño();
        if (espacios < espaciosOcupados) {
            throw new CreacionDeElementoException("El avion ya tiene vendido "+espaciosOcupados+" boletos, las dimensiones no pueden ser menos");
        }
        if (filas < 1) {
            throw new CreacionDeElementoException("Las filas tienen que ser por lo menos una");
        }
        if (columnas < 2) {
            throw new CreacionDeElementoException("Las columnas tienen que ser por lo menos dos");
        }
        if (pasillo < 1 || pasillo > columnas) {
            throw new CreacionDeElementoException("La columna del pasillo solo puede estar entre 1 y "+columnas);
        }
        
        avion.redimensionar(filas, columnas, pasillo);
        int asientosReubicados = 0;
        LugarDelAvion lugarActual;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (avion.getPasajeros().getTamaño() > 0 && asientosReubicados < avion.getPasajeros().getTamaño() && i != pasillo) {
                    asientosReubicados++;
                    lugarActual = avion.buscarLugar(asientosReubicados);
                    lugarActual.ocuparLugar(true);
                    avion.getPasajeros().getContenido((asientosReubicados-1)).setNoAsiento(asientosReubicados);
                }
            }
        }
        
    }
    
}
