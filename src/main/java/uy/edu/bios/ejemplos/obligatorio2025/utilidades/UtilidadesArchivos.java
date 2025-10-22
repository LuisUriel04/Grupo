package uy.edu.bios.ejemplos.obligatorio2025.utilidades;



import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;


public class UtilidadesArchivos {

    public static void guardarComoPDF(byte[] datos, String directorio, String nombreArchivo) throws IOException {
        File archivo = new File(directorio, nombreArchivo + ".pdf");
        archivo.createNewFile();

        try (FileOutputStream fos = new FileOutputStream(archivo)) {
            fos.write(datos);
        }
    }

    public static void eliminarArchivo(String rutaArchivo) {
        File archivo = new File(rutaArchivo);
        archivo.delete();
    }
}


    

  



