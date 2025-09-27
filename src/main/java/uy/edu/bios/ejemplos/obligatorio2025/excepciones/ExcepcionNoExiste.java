package uy.edu.bios.ejemplos.obligatorio2025.excepciones;


public class ExcepcionNoExiste extends ExcepcionBIOSWork {

public ExcepcionNoExiste() {

    }

    public ExcepcionNoExiste(String mensaje) {
        super(mensaje);
    }

    public ExcepcionNoExiste(String mensaje, Exception excepcionInterna) {
        super(mensaje, excepcionInterna);
    }

}





    

