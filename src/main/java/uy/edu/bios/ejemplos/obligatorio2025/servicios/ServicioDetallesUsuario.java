package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.HashSet;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Rol;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Usuario;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioUsuario; 


@Service
public class ServicioDetallesUsuario implements UserDetailsService {

    
    private final IRepositorioUsuario repositorioUsuario;

    public ServicioDetallesUsuario(IRepositorioUsuario repositorioUsuario) {
        this.repositorioUsuario = repositorioUsuario;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        
        Usuario usuario = repositorioUsuario.findByUsuario(username)
            .orElseThrow(() -> new UsernameNotFoundException("El Usuario '" + username + "' no existe."));

        
        if (!usuario.isActivo()) {
            throw new UsernameNotFoundException("El Usuario '" + username + "' no está activo.");
        }
        
        
        Set<GrantedAuthority> roles = new HashSet<>();
        
        
        if (usuario.getRoles() != null) {
            for (Rol r : usuario.getRoles()) {
                
                roles.add(new SimpleGrantedAuthority(r.getNombreRol()));
            }
        }

        
        return new User(
            usuario.getUsuario(),
            usuario.getPassword(),
            usuario.isActivo(),     
            true, true, true,      
            roles
        );
<<<<<<< HEAD
=======
      }

   
   
>>>>>>> edd01cac790047eb97a22b074aa4c49023b73908
    }
}


 
   

      


