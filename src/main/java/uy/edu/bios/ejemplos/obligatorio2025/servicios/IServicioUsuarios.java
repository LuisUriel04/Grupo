package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Usuario;

public interface IServicioUsuarios {
    

    Usuario loguear(String usuario, String password)throws ExcepcionBIOSWork;

}
