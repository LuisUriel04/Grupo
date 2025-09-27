package uy.edu.bios.ejemplos.obligatorio2025.excepciones;

public class ExcepcionYaExiste extends ExcepcionBIOSWork{


    public ExcepcionYaExiste(){



    }

 public ExcepcionYaExiste(String mensaje){

    super(mensaje);
 }

public ExcepcionYaExiste(String mensaje, Exception excepcionInterna){

super(mensaje, excepcionInterna);

}

}
