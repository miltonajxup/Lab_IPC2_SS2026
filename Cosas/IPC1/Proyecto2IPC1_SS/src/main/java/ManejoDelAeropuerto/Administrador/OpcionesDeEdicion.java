/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.Administrador;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Avion;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import ManejoDelAeropuerto.VentanaDeOpciones;
import Pasajero.EfectosVentana.PlantillaEleccion;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author millin-115
 */
public class OpcionesDeEdicion {
    
    private final ListaGenerica<Avion> aviones;
    private final VentanaEditarAvion ventanaEditar;
    private final VentanaDeOpciones ventanaOpciones;
    private final EdicionDeAviones edicionAviones;

    public OpcionesDeEdicion(GestorDelSistema gestorSistema, VentanaEditarAvion ventanaEditar, VentanaDeOpciones ventanaOpciones, EdicionDeAviones edicionAviones) {
        this.aviones = gestorSistema.getServAviones().getAviones();
        this.ventanaEditar = ventanaEditar;
        this.ventanaOpciones = ventanaOpciones;
        this.edicionAviones = edicionAviones;
    }
    
    public void colocarOpciones() throws ListaException {
        ventanaOpciones.setTamaño(aviones.getTamaño(), 1);
        for (int i = 0; i < aviones.getTamaño(); i++) {
            PlantillaEleccion plantilla = new PlantillaEleccion("Elegir");
            plantilla.setTexto1("Avion "+aviones.getContenido(i).getCodigoDeAvion());
            efectoEleccion(plantilla, aviones.getContenido(i));
            ventanaOpciones.agregarComponente(plantilla);
        }
    }
    
    private void efectoEleccion(PlantillaEleccion plantilla, Avion avion) {
        ActionListener elegirAvion = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                efecto(avion);
            }
        };
        plantilla.setActionListener(elegirAvion);
    }
    
    private void efecto(Avion avion) {
        ventanaEditar.escirbirDescripcion(avion.getCodigoDeAvion(), String.valueOf(avion.getFilas()), String.valueOf(avion.getColumnas()));
        edicionAviones.setAvion(avion);
        ventanaEditar.mostrarEstaVentana(true);
        ventanaOpciones.mostrarEstaVentana(false);
    }
    
}
