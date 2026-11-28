/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Archivos;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class GuardadoEnBinarios {
    
    private final String carpetaPrincipal;

    public GuardadoEnBinarios() {
        this.carpetaPrincipal = "ArchivosBinarios/";
    }
    
    public void guardarEnBinario(Object object, String carpeta, String nombreArchivo, int numeroArchivo) {
        String rutaCompleta = carpetaPrincipal+carpeta+"/"+nombreArchivo+numeroArchivo+".bin";
        existeCarpeta(carpetaPrincipal+carpeta);
        try (ObjectOutputStream outStream = new ObjectOutputStream(new FileOutputStream(rutaCompleta))) {
            outStream.writeObject(object);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void guardarEnBinario(Object object, String rutaArchivo) {
        String rutaCompleta = carpetaPrincipal+rutaArchivo+".bin";
        try (ObjectOutputStream outStream = new ObjectOutputStream(new FileOutputStream(rutaCompleta))) {
            outStream.writeObject(object);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public Object leerEnBinario(String carpeta, String nombre, int numeroArchivo) throws IOException, ClassNotFoundException {
        String rutaCompleta = carpetaPrincipal+carpeta+"/"+nombre+numeroArchivo+".bin";
        try (ObjectInputStream inpStream = new ObjectInputStream(new FileInputStream(rutaCompleta))) {
            return inpStream.readObject();
        }
    }
    
    private void existeCarpeta(String rutaArchivo) {
        File file = new File(rutaArchivo);
        if (!file.exists()) {
            file.mkdirs();
        }
    }
    
}
