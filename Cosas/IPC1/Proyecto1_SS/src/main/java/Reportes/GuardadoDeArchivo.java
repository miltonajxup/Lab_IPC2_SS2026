
package Reportes;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 *
 * @author millin-115
 */
public class GuardadoDeArchivo {
    
    private final String carpeta;
    private final String archivoReportes;
    
    public GuardadoDeArchivo() {
        
        carpeta = "reportes";
        archivoReportes = carpeta + "/reportesGuardados.html";
        
        File direccion = new File(carpeta);
        if (!direccion.exists()) {
            direccion.mkdirs();
        }
    }

    public void escribirReportes(String textoAGuardar) {
        try (PrintWriter printWriter = new PrintWriter(new FileWriter(archivoReportes, true))) {
            printWriter.print(textoAGuardar);
        } catch (IOException e) {
        }
    }
    
    
    
}
