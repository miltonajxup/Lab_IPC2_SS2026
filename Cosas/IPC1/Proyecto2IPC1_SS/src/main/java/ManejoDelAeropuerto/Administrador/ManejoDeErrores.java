/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.Administrador;

import Exceptions.ListaException;
import Listas.ListaGenerica;
import ManejoDelAeropuerto.VentanaDeOpciones;
import Pasajero.EfectosVentana.PlantillaEleccion;

/**
 *
 * @author millin-115
 */
public class ManejoDeErrores {
    
    private final VentanaCargarArchivos ventanaArchivos;
    private final VentanaDeOpciones ventanaOpciones;
    private final ListaGenerica<String> archivosGuardados;
    private final ListaGenerica<String> errores;
    private final ListaGenerica<String> archivosErrados;

    public ManejoDeErrores(VentanaCargarArchivos ventanaArchivos) {
        this.ventanaArchivos = ventanaArchivos;
        this.ventanaOpciones = new VentanaDeOpciones(ventanaArchivos);
        this.archivosGuardados = new ListaGenerica<>();
        this.errores = new ListaGenerica<>();
        this.archivosErrados = new ListaGenerica<>();
    }
    
    public void añadirArchivoGuardado(String archivo) {
        archivosGuardados.agregarElemento(archivo);
    }
    
    public void añadirErrores(String mensaje) {
        errores.agregarElemento(mensaje);
    }
    
    public void añadirArchivoErrado(String archivo) {
        archivosErrados.agregarElemento(archivo);
    }
    
    public void mostrarErrores() throws ListaException {
        if (errores.getTamaño() < 1) {
            return;
        }
        ventanaArchivos.mostrarMensaje("La carga de Archivos se completo");
        
        int filas = archivosGuardados.getTamaño() + archivosErrados.getTamaño() + 2;
        ventanaOpciones.limpiarPanel();
        ventanaOpciones.setTamaño(filas, 1);
        
        PlantillaEleccion plantillaContador = new PlantillaEleccion(false);
        plantillaContador.setTexto1("Archivos cargados correctos "+archivosGuardados.getTamaño());
        plantillaContador.setTexto2("Errores al cargar archivos "+archivosErrados.getTamaño());
        ventanaOpciones.agregarComponente(plantillaContador);
        
        for (int i = 0; i < archivosGuardados.getTamaño(); i++) {
            PlantillaEleccion plantilla = new PlantillaEleccion(false);
            plantilla.setTexto1(archivosGuardados.getContenido(i));
            ventanaOpciones.agregarComponente(plantilla);
        }
        
        PlantillaEleccion plantillaErrores = new PlantillaEleccion(false);
        plantillaErrores.setTexto1("Los errores registrados son: ");
        ventanaOpciones.agregarComponente(plantillaErrores);
        
        for (int i = 0; i < archivosErrados.getTamaño(); i++) {
            PlantillaEleccion plantilla = new PlantillaEleccion(false);
            plantilla.setTexto1(archivosErrados.getContenido(i));
            plantilla.setTexto2(errores.getContenido(i));
            ventanaOpciones.agregarComponente(plantilla);
        }
        
        ventanaArchivos.mostrarEstaVentana(false);
        ventanaOpciones.mostrarEstaVentana(true);
        vaciarErrores();
    }
    
    public void vaciarErrores() throws ListaException {
        int elementosGuardados = archivosGuardados.getTamaño();
        for (int i = 0; i < elementosGuardados; i++) {
            archivosGuardados.eliminarNodo(0);
        }
        int elementosError = archivosErrados.getTamaño();
        for (int i = 0; i < elementosError; i++) {
            archivosErrados.eliminarNodo(0);
        }
    }
    
}
