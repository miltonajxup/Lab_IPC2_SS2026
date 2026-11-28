/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.ReportesAerolineas;

import Listas.ListaGenerica;
import java.io.Serializable;

/**
 *
 * @author millin-115
 */
public class Ruta implements Serializable {
    
    private final ListaGenerica<RegistroViaje> registros;
    private final String origen;
    private final String destino;
    private int vecesRecorridas;

    public Ruta(String origen, String destino) {
        this.registros = new ListaGenerica<>();
        this.origen = origen;
        this.destino = destino;
        this.vecesRecorridas = 1;
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }
    
    public ListaGenerica<RegistroViaje> getRegistros() {
        return registros;
    }
    
    public void agregarRegistro(RegistroViaje registro) {
        registros.agregarElemento(registro);
    }
    
    public void aumentarVecesRecorridas(int modificacion) {
        this.vecesRecorridas += modificacion;
    }
    
    public int getVecesRecorridas() {
        return vecesRecorridas;
    }
    
}
