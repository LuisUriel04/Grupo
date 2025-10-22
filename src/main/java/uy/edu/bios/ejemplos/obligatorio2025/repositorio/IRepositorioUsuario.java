package uy.edu.bios.ejemplos.obligatorio2025.repositorio;

import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Usuario;

public interface IRepositorioUsuario extends JpaRepository<Usuario, String> { 

    
    @EntityGraph(attributePaths = {"roles"})
    Optional<Usuario> findByUsuario(String usuario);
}
