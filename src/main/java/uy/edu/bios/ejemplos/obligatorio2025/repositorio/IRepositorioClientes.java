package uy.edu.bios.ejemplos.obligatorio2025.repositorio;


import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor; // Importación correcta


import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;



public interface IRepositorioClientes extends JpaRepository<Cliente, String>, JpaSpecificationExecutor<Cliente> {
    
     // BuscaMos por RUT
    Optional<Cliente> findByRut(String rut);

    Optional<Cliente> findByUsuario(String usuario);

    /* @EntityGraph(type = EntityGraphType.LOAD, attributePaths = {"roles"})
    Optional<Cliente> findByUsuario(String usuario);

    
    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = {"roles"})
    List<Cliente> findAll();

    
    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = {"roles"})
    Optional<Cliente> findById(String usuario); */

// @EntityGraph(attributePaths = {"roles"})
 //   Optional<Usuario> findByUsuario(String usuario);



}
  







