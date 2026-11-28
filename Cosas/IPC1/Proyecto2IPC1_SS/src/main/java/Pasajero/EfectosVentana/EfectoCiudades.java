/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pasajero.EfectosVentana;

import Pasajero.ComprarBoletos;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import javax.swing.JPanel;

/**
 *
 * @author millin-115
 */
public class EfectoCiudades extends EfectoBotonPlantilla {
    
    private final PlantillaEleccion plantillaCiudadOrigen;
    private final PlantillaEleccion plantillaCiudadDestino;
    private String ciudadOrigen;
    private String ciudadDestino;
    
    public EfectoCiudades(ComprarBoletos comprarBoletos) {
        super(comprarBoletos);
        plantillaCiudadOrigen = new PlantillaEleccion();
        plantillaCiudadDestino = new PlantillaEleccion();
    }
    
    public void limpiarAlCambiar() {
        ciudadOrigen = null;
        ciudadDestino = null;
    }
    
    @Override
    protected void agregarEleccion(JPanel panelCiudad, String eleccion) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        existeEleccion(panelCiudad);
        if (esPanelOrigen(panelCiudad)) {
            ciudadOrigen = eleccion;
            revisarElecciones(panelCiudad);
            agregarPlantilla(panelCiudad, plantillaCiudadOrigen, eleccion);
            getAccionBoletos().setCiudadAeropuertoOrigen(eleccion);
        } else if (esPanelDestino(panelCiudad)) {
            ciudadDestino = eleccion;
            revisarElecciones(panelCiudad);
            agregarPlantilla(panelCiudad, plantillaCiudadDestino, eleccion);
            getAccionBoletos().setCiudadAeropuertoDestino(eleccion);
        }
    }

    private void revisarElecciones(JPanel panelCiudad) throws CreacionDeElementoException {
        if (ciudadOrigen == null || ciudadDestino == null) {
            return;
        }
        if (ciudadOrigen.equals(ciudadDestino)) {
            if (esPanelOrigen(panelCiudad)) {
                ciudadOrigen = null;
            } else if (esPanelDestino(panelCiudad)) {
                ciudadDestino = null;
            }
            throw new CreacionDeElementoException("No puedes comprar un boleto hacia el mismo destino");
        }
    }
    
    @Override
    protected void eliminarEleccion(JPanel panelCiudad) {
        if (esPanelOrigen(panelCiudad)) {
            panelCiudad.remove(plantillaCiudadOrigen);
            getComprarBoletos().actualizarPanel(panelCiudad);
            ciudadOrigen = null;
            getAccionBoletos().cancelarCiudadOrigen();
        }
        if (esPanelDestino(panelCiudad)) {
            panelCiudad.remove(plantillaCiudadDestino);
            getComprarBoletos().actualizarPanel(panelCiudad);
            ciudadDestino = null;
            getAccionBoletos().cancelarCiudadDestino();
        }
        getComprarBoletos().limpiarAlCambiar();
    }
    
    private boolean esPanelOrigen(JPanel panel) {
        return panel.equals(getComprarBoletos().getEspacioCiudadOrigenElegida());
    }
    
    private boolean esPanelDestino(JPanel panel) {
        return panel.equals(getComprarBoletos().getEspacioCiudadDestinoElegida());
    }
    
}
