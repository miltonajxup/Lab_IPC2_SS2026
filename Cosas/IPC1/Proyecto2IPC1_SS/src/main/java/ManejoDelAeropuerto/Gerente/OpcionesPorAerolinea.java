/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.Gerente;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Aerolinea;
import Archivos.ObjetosCargados.Pasaporte;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import ManejoDelAeropuerto.ReportesAerolineas.PlantillaReporte;
import ManejoDelAeropuerto.ReportesAerolineas.RegistroViaje;
import ManejoDelAeropuerto.ReportesAerolineas.ReporteSucursal;
import ManejoDelAeropuerto.ReportesAerolineas.Ruta;
import ManejoDelAeropuerto.Usuarios.PersonalAeropuerto;
import ManejoDelAeropuerto.VentanaDeOpciones;
import Pasajero.EfectosVentana.PlantillaEleccion;
import ServiciosSistema.ServiciosPasaporte;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author millin-115
 */
public class OpcionesPorAerolinea {
    
    private final ListaGenerica<Aerolinea> aerolineas;
    private final ServiciosPasaporte servPasaporte;
    private final VentanaDeOpciones ventanaOpciones;
    private final VentanaReportesAerolinea ventanaReportesAerolinea;

    public OpcionesPorAerolinea(GestorDelSistema gestorSistema, VentanaDeOpciones ventanaOpciones, VentanaReportesAerolinea ventanaReportesAerolinea) {
        this.aerolineas = gestorSistema.getServAerolineas().getAerolineas();
        this.servPasaporte = gestorSistema.getServPasaportes();
        this.ventanaOpciones = ventanaOpciones;
        this.ventanaReportesAerolinea = ventanaReportesAerolinea;
    }
    
    public void opcionesAdministrador() throws ListaException {
        ventanaOpciones.setTamaño(aerolineas.getTamaño(), 1);
        for (int i = 0; i < aerolineas.getTamaño(); i++) {
            crearPlantilla(aerolineas.getContenido(i));
        }
    }
    
    public void opcionesGerente(PersonalAeropuerto personal) throws BusquedaIncorrectaException, ListaException {
        for (int i = 0; i < aerolineas.getTamaño(); i++) {
            if (personal.getAerolinea().toLowerCase().equals(aerolineas.getContenido(i).getNombreAerolinea().toLowerCase())) {
                elegirAerolinea(aerolineas.getContenido(i));
            }
        }
    }
    
    private void crearPlantilla(Aerolinea aerolinea) {
        PlantillaEleccion plantilla = new PlantillaEleccion("Elegir");
        plantilla.setTexto1("Aerolinea : "+aerolinea.getNombreAerolinea());
        efecto(plantilla, aerolinea);
        ventanaOpciones.agregarComponente(plantilla);
    }
    
    private void efecto(PlantillaEleccion plantilla, Aerolinea aerolinea) {
        ActionListener agregar = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    elegirAerolinea(aerolinea);
                } catch (BusquedaIncorrectaException | ListaException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        plantilla.setActionListener(agregar);
    }
    
    private void elegirAerolinea(Aerolinea aerolinea) throws BusquedaIncorrectaException, ListaException {
        agregarReportesRutas(aerolinea, ventanaReportesAerolinea.getRutas());
        
        agregarPasaportesRechazados(aerolinea, ventanaReportesAerolinea.getRechazados());
        
        agregarReportesSucursales(aerolinea, ventanaReportesAerolinea.getSucursales());
        
        ventanaReportesAerolinea.setAerolinea(aerolinea);
        ventanaOpciones.mostrarEstaVentana(false);
        ventanaReportesAerolinea.mostrarEstaVentana(true);
    }
    
    private void agregarReportesRutas(Aerolinea aerolinea, JPanel panel) throws ListaException {
        ListaGenerica<Ruta> rutas = aerolinea.getControlReportes().ordenarAMasConcurrida();
        ventanaReportesAerolinea.limpiarPanel(panel);
        if (rutas.getTamaño() <= 0) {
            plantillaPorDefecto(panel, "Para determinar las rutas");
        } else {
            Ruta rutaActual;
            RegistroViaje registroActual;
            ventanaReportesAerolinea.setTamaño(panel, rutas.getTamaño(), 1);
            for (int i = 0; i < rutas.getTamaño(); i++) {
                rutaActual = rutas.getContenido(i);
                PlantillaReporte plantillaReporte = new PlantillaReporte();
                plantillaReporte.setTamaño(rutaActual.getRegistros().getTamaño(), 1);
                plantillaReporte.setTexto1("Ruta de "+rutaActual.getOrigen()+" hacia "+rutaActual.getDestino());
                for (int j = 0; j < rutaActual.getRegistros().getTamaño(); j++) {
                    registroActual = rutaActual.getRegistros().getContenido(i);
                    PlantillaEleccion plantilla = new PlantillaEleccion(false);
                    plantilla.setTexto1("Codigo de Avion : "+registroActual.getCodigoAvion());
                    plantilla.setTexto2("Pasajeros transportados : "+registroActual.getCantidadPasajeros());
                    plantillaReporte.agregarElemento(plantilla);
                }
                ventanaReportesAerolinea.agregarComponente(panel, plantillaReporte);
            }
        }
    }
    
    private void agregarPasaportesRechazados(Aerolinea aerolinea, JPanel panel) throws BusquedaIncorrectaException, ListaException {
        ListaGenerica<String> rechazados = aerolinea.getControlReportes().getRechazados();
        ventanaReportesAerolinea.limpiarPanel(panel);
        if (rechazados.getTamaño() <= 0) {
            PlantillaEleccion plantilla = new PlantillaEleccion(false);
            plantilla.setTexto1("Aun no se han rechazado pasaportes");
            ventanaReportesAerolinea.setTamaño(panel, 1, 1);
            ventanaReportesAerolinea.agregarComponente(panel, plantilla);
        } else {
            Pasaporte pasaporteActual;
            ventanaReportesAerolinea.setTamaño(panel, rechazados.getTamaño(), 1);
            for (int i = 0; i < rechazados.getTamaño(); i++) {
                pasaporteActual = servPasaporte.buscarPasaporte(rechazados.getContenido(i));
                PlantillaEleccion plantilla = new PlantillaEleccion(false);
                plantilla.setTexto1("Pasaporte : "+pasaporteActual.getNoPasaporte());
                plantilla.setTexto2("Nombre : "+pasaporteActual.getNombre());
                ventanaReportesAerolinea.agregarComponente(panel, plantilla);
            }
        }
    }
    
    
    private void agregarReportesSucursales(Aerolinea aerolinea, JPanel panel) throws ListaException {
        ListaGenerica<ReporteSucursal> sucursales = aerolinea.getControlReportes().getSucursales();
        ventanaReportesAerolinea.limpiarPanel(panel);
        if (sucursales.getTamaño() <= 0) {
            plantillaPorDefecto(panel, "En las sucursales");
        } else {
            ReporteSucursal sucursalActual;
            ventanaReportesAerolinea.setTamaño(panel, sucursales.getTamaño(), 1);
            for (int i = 0; i < sucursales.getTamaño(); i++) {
                sucursalActual = sucursales.getContenido(i);
                PlantillaEleccion plantilla = new PlantillaEleccion(false);
                plantilla.setTexto1("Sucursal en Aeropuerto : "+sucursalActual.getSucursal());
                plantilla.setTexto2("Vuelos Realizados : "+sucursalActual.getVuelosRealizados());
                ventanaReportesAerolinea.agregarComponente(panel, plantilla);
            }
        }
    }
    
    private void plantillaPorDefecto(JPanel panel, String texto2) {
        PlantillaEleccion plantilla = new PlantillaEleccion(false);
        plantilla.setTexto1("Aun no se han registrado vuelos");
        plantilla.setTexto2(texto2);
        ventanaReportesAerolinea.setTamaño(panel, 1, 1);
        ventanaReportesAerolinea.agregarComponente(panel, plantilla);
    }
    
}
