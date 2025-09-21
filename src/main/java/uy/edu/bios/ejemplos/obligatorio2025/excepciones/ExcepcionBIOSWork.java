package uy.edu.bios.ejemplos.obligatorio2025.excepciones;

public class ExcepcionBIOSWork extends Exception{

    public ExcepcionBIOSWork(){


    }
    public ExcepcionBIOSWork(String mensaje){
super(mensaje);

    }
public ExcepcionBIOSWork(String mensaje,Exception excepcionInterna){

super(mensaje,excepcionInterna);

}

}



