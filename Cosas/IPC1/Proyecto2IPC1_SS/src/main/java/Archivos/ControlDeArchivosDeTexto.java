/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Archivos;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class ControlDeArchivosDeTexto {
    
    private final CargaDeArchivos cargaArchivos;
    private final String archivoReportes;
    
    public ControlDeArchivosDeTexto(CargaDeArchivos cargaArchivos) {
        this.cargaArchivos = cargaArchivos;
        archivoReportes = "Reportes/reportes.html";
    }
    
    public void cargarArchivos(String rutaDelArchivo) {
        try (BufferedReader reader = new BufferedReader(new FileReader(rutaDelArchivo))) {
            String linea = reader.readLine();
            while (linea != null) {
                cargaArchivos.cargar(linea);
                linea = reader.readLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void guardarTexto(String textoAGuardar) {
        existeArchivo();
        try (PrintWriter writer = new PrintWriter(new FileWriter(archivoReportes))) {
            writer.print(textoAGuardar);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    private void existeArchivo() {
        File file = new File(archivoReportes);
        if (!file.exists()) {
            file.mkdirs();
        }
    }
    
}
