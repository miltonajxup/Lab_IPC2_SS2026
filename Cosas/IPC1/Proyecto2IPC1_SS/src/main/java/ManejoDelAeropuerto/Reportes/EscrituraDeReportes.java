/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.Reportes;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Aerolinea;
import Archivos.ObjetosCargados.Pasaporte;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import ManejoDelAeropuerto.ReportesAerolineas.RegistroViaje;
import ManejoDelAeropuerto.ReportesAerolineas.ReporteSucursal;
import ManejoDelAeropuerto.ReportesAerolineas.Ruta;
import ServiciosSistema.ServiciosPasaporte;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class EscrituraDeReportes {
    
    private final ServiciosPasaporte servPasaporte;
    private final String carpeta;
    
    public EscrituraDeReportes(GestorDelSistema gestor) {
        this.servPasaporte = gestor.getServPasaportes();
        this.carpeta = "Reportes/";
    }
    
    public void escribirReportesAerolinea(Aerolinea aerolinea) throws BusquedaIncorrectaException, ListaException {
        revisarCarpeta();
        
        ListaGenerica<Ruta> rutas = aerolinea.getControlReportes().ordenarAMasConcurrida();
        
        String nombreCompleto = carpeta+aerolinea.getNombreAerolinea()+".html";
        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreCompleto))) {
            writer.println("<!DOCTYLE html>");
            writer.println("<html>");
            writer.println("<body>");
            writer.println("<h1>Reportes de la erolinea "+aerolinea.getNombreAerolinea()+"</h1>");
            writer.println("<h3>Rutas mas Concurridas</h3>");
            
            writer.println("<table border = '1'>");
            escribirRutas(rutas, writer);
            writer.println("</table>");
            
            escribirPasaportes(aerolinea, writer);
            
            escribirSucursales(aerolinea, writer);

            writer.println("<Ybody>");
            writer.println("</html>");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    private void escribirRutas(ListaGenerica<Ruta> rutas, PrintWriter writer) throws ListaException {
        Ruta rutaActual;
        writer.println("<tr>");
        for (int i = 0; i < rutas.getTamaño(); i++) {
            rutaActual = rutas.getContenido(i);
            writer.println("<th>Ruta de "+rutaActual.getOrigen()+" hacia "+rutaActual.getDestino()+" </th>");
        }
        writer.println("</tr>");
        
        int nivel = 0;
        boolean hayMas = true;

        while (hayMas) {
            hayMas = false;
            writer.println("<tr>");

            for (int i = 0; i < rutas.getTamaño(); i++) {
                Ruta ruta = rutas.getContenido(i);
                ListaGenerica<RegistroViaje> registros = ruta.getRegistros();

                if (nivel < registros.getTamaño()) {
                    RegistroViaje registro = registros.getContenido(nivel);
                    writer.println("<td>Avión: " + registro.getCodigoAvion() +
                                   " con " + registro.getCantidadPasajeros() + " pasajeros</td>");
                    hayMas = true; // al menos una ruta tenía más registros
                } 
            }

            writer.println("</tr>");
            nivel++;
        }
    }
    
    private void escribirPasaportes(Aerolinea aerolinea, PrintWriter writer) throws BusquedaIncorrectaException, ListaException {
        ListaGenerica<String> rechazados = aerolinea.getControlReportes().getRechazados();
        writer.println("<h3>Pasaportes Rechazados</h3>");
        if (rechazados.getTamaño() <= 0) {
            writer.println("<h2>Aun no se han rechazado pasaportes</h2>");
        } else {
            writer.println("<table border = '1'>");
            
            Pasaporte pasaporteAcutal;
            writer.println("<tr>");
            writer.println("<th>Numero de Pasaporte</th>");
            writer.println("<th>Propietario</th>");
            writer.println("</tr>");
            for (int i = 0; i < rechazados.getTamaño(); i++) {
                pasaporteAcutal = servPasaporte.buscarPasaporte(rechazados.getContenido(i));
                
                writer.println("<tr>");
                writer.println("<td>"+pasaporteAcutal.getNoPasaporte()+"</td>");
                writer.println("<td>"+pasaporteAcutal.getNombre()+"</td>");
                writer.println("</tr>");
            }
            
            writer.println("</table>");
        }
    }
    
    private void escribirSucursales(Aerolinea aerolinea, PrintWriter writer) throws ListaException {
        ListaGenerica<ReporteSucursal> sucursales = aerolinea.getControlReportes().getSucursales();
        writer.println("<h3>Vuelos exitosos en las sucursales</h3>");
        if (sucursales.getTamaño() <= 0) {
            writer.println("<h2>La aerolinea aun no ha realizado vuelos</h2>");
        } else {
            writer.println("<table border = '1'>");
            
            ReporteSucursal sucursalActual;
            writer.println("<tr>");
            writer.println("<th>Sucursal (Aeropuerto)</th>");
            writer.println("<th>Vuelos Realizados</th>");
            writer.println("</tr>");
            for (int i = 0; i < sucursales.getTamaño(); i++) {
                sucursalActual = sucursales.getContenido(i);
                writer.println("<tr>");
                writer.println("<td>"+sucursalActual.getSucursal()+"</td>");
                writer.println("<td>"+sucursalActual.getVuelosRealizados()+"</td>");
                writer.println("</tr>");
            }
            writer.println("<t/able>");
        }
    }
    
    private void revisarCarpeta() {
        File file = new File(carpeta);
        if (!file.exists()) {
            file.mkdirs();
        }
    }
    
}
