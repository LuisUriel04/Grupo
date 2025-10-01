package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Usuario;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioUsuarios;


@Service 
@Primary

public class ServicioUsuario  implements IServicioUsuarios{

    @Autowired
private IRepositorioUsuarios repositorioUsuarios; 


@Override
public Usuario loguear(String usuario, String password) {
    
   
    Usuario user = repositorioUsuarios.findById(usuario).orElse(null); 
    
    // 2. Verificar existencia y contraseña
    if (user != null && user.getPassword().equals(password)) { 
        return user;
    }
    
    // 3. Fallo en el logueo
    return null; 
}
    
}
