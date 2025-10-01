package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Usuario;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioUsuarios;

@Controller

@RequestMapping("/usuarios")
public class ControladorUsuario {
    

@Autowired
    private IServicioUsuarios servicioUsuarios;


public Usuario procesarLogin(String usuario, String password) { 
        try {
            
            return servicioUsuarios.loguear(usuario, password);
        } catch (ExcepcionBIOSWork e) {
            
            System.err.println("Error de negocio en login: " + e.getMessage());
            return null; 
        }
    
        }

}

