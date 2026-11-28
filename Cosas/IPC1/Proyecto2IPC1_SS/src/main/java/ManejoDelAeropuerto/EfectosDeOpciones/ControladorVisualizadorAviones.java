/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.EfectosDeOpciones;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Avion;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import ManejoDelAeropuerto.ControlDeUsuarioAeropuerto;
import ManejoDelAeropuerto.ControlDelOperador.VisualizarAsientos;
import ManejoDelAeropuerto.Usuarios.Operador;
import ManejoDelAeropuerto.Usuarios.PersonalAeropuerto;
import ManejoDelAeropuerto.VentanaDeOpciones;
import Pasajero.EfectosVentana.PlantillaEleccion;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author millin-115
 */
public class ControladorVisualizadorAviones {
    
    private final ListaGenerica<Avion> aviones;
    private final ControlDeUsuarioAeropuerto controlAeropuerto;
    private final VentanaDeOpciones ventanaDeOpciones;
    private final VisualizarAsientos ventanaAsientos;

    public ControladorVisualizadorAviones(GestorDelSistema gestorSistema, ControlDeUsuarioAeropuerto controlAeropuerto, VentanaDeOpciones ventanaDeOpciones,VisualizarAsientos ventanaAsientos) {
        this.aviones = gestorSistema.getServAviones().getAviones();
        this.controlAeropuerto = controlAeropuerto;
        this.ventanaDeOpciones = ventanaDeOpciones;
        this.ventanaAsientos = ventanaAsientos;
    }
    
    public void filtrarAvion(PersonalAeropuerto personal) throws ListaException {
        ventanaDeOpciones.setTamaño(aviones.getTamaño(), 1);
        if (controlAeropuerto.esAdministrador()) {
            agregarOpcionesAdministrador();
        } else if (controlAeropuerto.esGerente()) {
            agregarOpcionesGerente(personal);
        } else if (controlAeropuerto.esOperador()) {
            agregarOpcionesOperador(((Operador)personal));
        }
    }
    
    private void agregarOpcionesAdministrador() throws ListaException {
        for (int i = 0; i < aviones.getTamaño(); i++) {
            crearPlantilla(aviones.getContenido(i));
        }
    }
    
    private void agregarOpcionesGerente(PersonalAeropuerto personal) throws ListaException {
        for (int i = 0; i < aviones.getTamaño(); i++) {
            if (comparar(personal.getAerolinea(), aviones.getContenido(i).getNombreAerolinea())) {
                crearPlantilla(aviones.getContenido(i));
            }
        }
    }
    
    private void agregarOpcionesOperador(Operador operador) throws ListaException {
        for (int i = 0; i < aviones.getTamaño(); i++) {
            if (comparar(operador.getAeropuerto(), aviones.getContenido(i).getAeropuertoActual()) &&
                    comparar(operador.getAerolinea(), aviones.getContenido(i).getNombreAerolinea())) {
                crearPlantilla(aviones.getContenido(i));
            }
        }
    }
    
    private void crearPlantilla(Avion avion) {
        PlantillaEleccion plantilla = new PlantillaEleccion("Elegir");
        plantilla.setTexto1("Avion : "+avion.getCodigoDeAvion());
        plantilla.setTexto2("Aeropuerto : "+avion.getAeropuertoActual());
        efectoDePlantilla(plantilla, avion);
        ventanaDeOpciones.agregarComponente(plantilla);
    }
    
    private void efectoDePlantilla(PlantillaEleccion plantilla, Avion avion) {
        ActionListener agregarAvion = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarAvion(avion);
            }
        };
        plantilla.setActionListener(agregarAvion);
    }
    
    
    private void agregarAvion(Avion avion) {
        ventanaAsientos.escribirTitulo(avion.getCodigoDeAvion());
        ventanaAsientos.limpiarPanel();
        ventanaAsientos.setTamaño(avion.getFilas(), avion.getColumnas());
        avion.desactivarEfectos();
        for (int i = 0; i < avion.getLugares().length; i++) {
            for (int j = 0; j < avion.getLugares()[0].length; j++) {
                ventanaAsientos.agregarLugar(avion.getLugares()[i][j].getBotonLugar());
            }
        }
        ventanaDeOpciones.mostrarEstaVentana(false);
        ventanaAsientos.mostrarEstaVentana(true);
    }
    
    
    private boolean comparar(String texto1, String texto2) {
        return texto1.equals(texto2);
    }
    
}
