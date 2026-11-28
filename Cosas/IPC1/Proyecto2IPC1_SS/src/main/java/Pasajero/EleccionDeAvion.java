/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pasajero;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Vuelo;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import Pasajero.EfectosVentana.EfectoBotonPlantilla;
import Pasajero.EfectosVentana.EfectoVuelo;
import Pasajero.EfectosVentana.PlantillaEleccion;
import ServiciosSistema.ServiciosVuelo;
import java.awt.GridLayout;
import javax.swing.JPanel;

/**
 *
 * @author millin-115
 */
public class EleccionDeAvion {
    
    private final ServiciosVuelo servVuelos;
    private final ListaGenerica<Vuelo> vuelos;
    private final ComprarBoletos comprarBoletos;
    private final JPanel espacioVuelosDisponibles;
    private final JPanel espacioVueloElegido;
    private final VerificacionComprarBoletos accionComprar;
    private final EfectoBotonPlantilla efectoVuelo;
    private String fechaSalida;

    public EleccionDeAvion(GestorDelSistema gestorSistema, ComprarBoletos comprarBoletos, VerificacionComprarBoletos accionComprar) {
        this.servVuelos = gestorSistema.getServVuelos();
        this.vuelos = servVuelos.getVuelos();
        this.comprarBoletos = comprarBoletos;
        this.espacioVuelosDisponibles = comprarBoletos.getEspacioVuelosDisponibles();
        this.espacioVueloElegido = comprarBoletos.getEspacioVueloElegido();
        this.accionComprar = accionComprar;
        this.efectoVuelo = new EfectoVuelo(comprarBoletos);
    }
    
    public void buscarVuelos(boolean vuelosDestino) throws CreacionDeElementoException, ListaException {
        revisarFecha();
        
        int contadorAgregados = 0;
        espacioVuelosDisponibles.removeAll();
        comprarBoletos.actualizarPanel(espacioVuelosDisponibles);
        espacioVuelosDisponibles.setLayout(new GridLayout(vuelos.getTamaño(), 1));
        for (int i = 0; i < vuelos.getTamaño(); i++) {
            if (!vuelosDestino && existeVuelo(vuelos.getContenido(i))) {
                crearPlantilla(vuelos.getContenido(i));
                contadorAgregados++;
            } else if (vuelosDestino && vuelosDestino(vuelos.getContenido(i))) {
                crearPlantilla(vuelos.getContenido(i));
                contadorAgregados++;
            }
        }
        if (contadorAgregados == 0) {
            PlantillaEleccion plantilla = new PlantillaEleccion();
            plantilla.mostrarBoton(false);
            plantilla.setTexto1("No existen vuelos");
            plantilla.setTexto2("para esta fecha");
            espacioVuelosDisponibles.add(plantilla);
        }
        comprarBoletos.actualizarPanel(espacioVuelosDisponibles);
    }
    
    private void crearPlantilla(Vuelo vuelo) {
        PlantillaEleccion plantilla = new PlantillaEleccion("Elegir");
        plantilla.setTexto1("Fecha de Vuelo : "+vuelo.getFechaSalida());
        plantilla.setTexto2("Codigo de Vuelo : "+vuelo.getCodigoVuelo());
        plantilla.setTexto3("Codigo de avion : "+vuelo.getCodigoAvion());
        efectoVuelo.agregarEfecto(espacioVueloElegido, plantilla, vuelo.getCodigoVuelo());
        espacioVuelosDisponibles.add(plantilla);
    }
    
    private boolean existeVuelo(Vuelo vuelo) throws ListaException {
        return fechaSalida.equals(vuelo.getFechaSalida()) && vuelosDestino(vuelo);
    }
    
    private boolean vuelosDestino(Vuelo vuelo) throws ListaException {
        String origen = accionComprar.getAeropuertoOrigen().getNombreAeropuerto();
        String destino = accionComprar.getAeropuertoDestino().getNombreAeropuerto();
        return origen.equals(vuelo.getAeropuertoOrigen()) && destino.equals(vuelo.getAeropuertoDestino());
    }
    
    private void revisarFecha() throws CreacionDeElementoException, ListaException {
        int dia;
        int mes;
        int año;
        try {
            dia = Integer.parseInt(comprarBoletos.getEspacioDia().getText());
            mes = Integer.parseInt(comprarBoletos.getEspacioMes().getText());
            año = Integer.parseInt(comprarBoletos.getEspacioAño().getText());
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("La fecha se tiene que ingresar en numeros");
        }
        if (dia > 30) {
            throw new CreacionDeElementoException("El dia no puede ser mas de 30");
        }
        if (mes > 12) {
            throw new CreacionDeElementoException("El mes no puede ser mas de 12");
        }
        if (año < 1900 || año > 3000) {
            throw new CreacionDeElementoException("El año no es una fecha coherente");
        }
        
        fechaSalida = dia+"/"+mes+"/"+año;
    }
    
}
