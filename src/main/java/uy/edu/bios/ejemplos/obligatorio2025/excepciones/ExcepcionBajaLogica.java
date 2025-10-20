package uy.edu.bios.ejemplos.obligatorio2025.excepciones;

public class ExcepcionBajaLogica extends ExcepcionBIOSWork{
    


    public ExcepcionBajaLogica(String mensaje) {

   
        super(mensaje);
    }

public ExcepcionBajaLogica(String mensaje, Exception excepcionInterna){
        super(mensaje, excepcionInterna);
    }

}








