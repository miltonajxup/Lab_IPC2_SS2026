/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pasajero.EfectosVentana;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Pasaporte;
import Pasajero.ComprarBoletos;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author millin-115
 */
public class EfectoPasaporte extends EfectoBotonPlantilla {
    
    private final GestorDelSistema gestorSistema;
    private final ListaGenerica<Pasaporte> pasaportes;
    private final ListaGenerica<PlantillaEleccion> plantillas;
    
    public EfectoPasaporte(ComprarBoletos comprarBoletos, GestorDelSistema gestorSistema) {
        super(comprarBoletos);
        this.gestorSistema = gestorSistema;
        this.pasaportes = getAccionBoletos().getPasaportesViajeros();
        this.plantillas = new ListaGenerica<>();
    }
    
    public void limpiarAlCambiar() {
        int tamaño = plantillas.getTamaño();
        for (int i = 0; i < tamaño; i++) {
            try {
                plantillas.eliminarNodo(0);
            } catch (ListaException e) {
            }
        }
    }
    
    @Override
    public void agregarEfecto(JPanel panel, PlantillaEleccion plantilla, String texto) {
        ActionListener escogerCiudad = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    agregarEleccion(panel, plantilla.getTexto1(), plantilla.getTexto2());
                } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        plantilla.setActionListener(escogerCiudad);
    }
    
    private void agregarEleccion(JPanel panel, String nombrePasaporte, String numeroPasaporte) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        PlantillaEleccion plantilla = new PlantillaEleccion();
        plantilla.setTexto1(nombrePasaporte);
        plantilla.setTexto2(numeroPasaporte);
        plantillaRepetida(plantilla);
        plantillas.agregarElemento(plantilla);
        efectoEliminar(panel, plantilla);
        panel.add(plantilla);
        getComprarBoletos().actualizarPanel(panel);
        getAccionBoletos().agregarPasaporte(numeroPasaporte);
    }
    
    private void plantillaRepetida(PlantillaEleccion plantilla) throws CreacionDeElementoException, ListaException {
        for (int i = 0; i < plantillas.getTamaño(); i++) {
            if ((plantilla.getTexto1().equals(plantillas.getContenido(i).getTexto1())) && (plantilla.getTexto2().equals(plantillas.getContenido(i).getTexto2()))) {
                throw new CreacionDeElementoException("Solo puedes elegir una vez un pasaporte");
            }
        }
    }
    
    @Override
    protected void efectoEliminar(JPanel panelCiudad, PlantillaEleccion plantilla) {
        if (plantilla.getActionListener() == null) {
            ActionListener eliminar = new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        eliminarEleccion(panelCiudad, plantilla.getTexto2());
                    } catch (BusquedaIncorrectaException | ListaException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                }
            };
            plantilla.setActionListener(eliminar);
        }
    }
    
    private void eliminarEleccion(JPanel panel, String numeroPasaporte) throws BusquedaIncorrectaException, ListaException {
        int indice = gestorSistema.getServPasaportes().getIndicePasaporte(pasaportes, numeroPasaporte);
        PlantillaEleccion plantilla = plantillas.getContenido(indice);
        panel.remove(plantilla);
        getComprarBoletos().actualizarPanel(panel);
        plantillas.eliminarNodo(indice);
        getAccionBoletos().eliminarPasaporte(numeroPasaporte);
    }
    
}
