package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Rol;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Usuario;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioClientes;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioConsultores;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioPostulantes;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioUsuarios;

/* @Service
public class ServicioDetallesUsuario implements UserDetailsService {

    @Autowired
    private IRepositorioClientes repositorioClientes;

    @Autowired
    private IRepositorioPostulantes repositorioPostulantes;

    @Autowired
    private IRepositorioConsultores repositorioConsultores;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        
        
        Usuario usuario = repositorioClientes.findById(username).orElse(null);

       
        if (usuario == null) {
            usuario = repositorioPostulantes.findById(username).orElse(null);
        }

        
        if (usuario == null) {
            usuario = repositorioConsultores.findById(username).orElse(null);
        }

        
        if (usuario == null || !usuario.isActivo()) {
            throw new UsernameNotFoundException("El Usuario no existe o no está activo.");
        }


        Set<GrantedAuthority> roles = new HashSet<>();
        for (Rol r : usuario.getRoles()) {
            roles.add(new SimpleGrantedAuthority(r.getNombreRol()));
        }

        
        return new User(
                usuario.getUsuario(),
                usuario.getPassword(),
                usuario.isActivo(),
                true, true, true,
                roles
        );
    }
}
 */

 @Service
public class ServicioDetallesUsuario implements UserDetailsService {

    @Autowired
    private IRepositorioUsuarios repositorioUsuarios; // Usar solo el repositorio base

    // Se eliminan los otros repositorios (Clientes, Postulantes, Consultores)

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // Buscar directamente el usuario por su ID (nombre de usuario)
        Usuario usuario = repositorioUsuarios.findById(username)
            .orElseThrow(() -> new UsernameNotFoundException("El Usuario '" + username + "' no existe."));

        // Retornar un UserDetails con la información mínima:
        // 1. Nombre de usuario (username)
        // 2. Contraseña (password - DEBE SER EL HASH BCrypt)
        // 3. Roles (vacío, ya que eliminaste la gestión de roles y activo)
        
        return new User(
            usuario.getUsuario(),
            usuario.getPassword(),
            // Usamos una colección vacía de GrantedAuthority ya que eliminaste la lógica de roles
            Collections.emptyList() 
        );
   
   
      
        

      }

   
   
    }
