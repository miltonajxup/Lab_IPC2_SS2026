/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pasajero.EfectosVentana;

import Pasajero.VerificacionComprarBoletos;
import Pasajero.ComprarBoletos;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author millin-115
 */
public class EfectoBotonPlantilla {
    
    private final ComprarBoletos comprarBoletos;
    private final VerificacionComprarBoletos accionBoletos;
    private final PlantillaEleccion plantilla;

    public EfectoBotonPlantilla(ComprarBoletos comprarBoletos) {
        this.comprarBoletos = comprarBoletos;
        this.accionBoletos = comprarBoletos.getAccionBoletos();
        plantilla = new PlantillaEleccion();
    }
    
    protected ComprarBoletos getComprarBoletos() {
        return comprarBoletos;
    }
    
    protected VerificacionComprarBoletos getAccionBoletos() {
        return accionBoletos;
    }
    
    public void agregarEfecto(JPanel panel, PlantillaEleccion plantilla, String texto) {
        ActionListener escogerCiudad = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    agregarEleccion(panel, texto);
                    //System.out.println("ciudades elegidas, origen: "+ciudadOrigen+" destino: "+ciudadDestino);
                } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        plantilla.setActionListener(escogerCiudad);
    }
    
    protected void agregarEleccion(JPanel panel, String texto) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        existeEleccion(panel);
        agregarPlantilla(panel, plantilla, texto);
    }
    
    protected void eliminarEleccion(JPanel panel) {
        panel.remove(plantilla);
        getComprarBoletos().actualizarPanel(panel);
        cancelarAccion();
    }
    
    protected void existeEleccion(JPanel panelCiudad) throws CreacionDeElementoException {
        if (panelCiudad.getComponents().length > 0) {
            if (panelCiudad.getComponent(0) != null) {
                throw new CreacionDeElementoException("Solo puedes escoger una vez un destino, eliminalo para cambiar");
            }
        }
    }
    
    protected void agregarPlantilla(JPanel panel, PlantillaEleccion plantilla, String texto)  throws BusquedaIncorrectaException, ListaException {
        settearAccion(texto);
        plantilla.setTexto1(texto);
        efectoEliminar(panel, plantilla);
        panel.add(plantilla);
        getComprarBoletos().actualizarPanel(panel);
    }
    
    protected void efectoEliminar(JPanel panelCiudad, PlantillaEleccion plantilla) {
        if (plantilla.getActionListener() == null) {
            ActionListener eliminar = new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    eliminarEleccion(panelCiudad);
                }
            };
            plantilla.setActionListener(eliminar);
        }
    }
    
    protected void settearAccion(String texto) throws BusquedaIncorrectaException, ListaException {
        
    }
    
    protected void cancelarAccion() {
        
    }
    
}
