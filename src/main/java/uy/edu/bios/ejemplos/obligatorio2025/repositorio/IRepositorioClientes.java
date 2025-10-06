package uy.edu.bios.ejemplos.obligatorio2025.repositorio;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor; // Importación correcta
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;


public interface IRepositorioClientes extends JpaRepository<Cliente, String>, JpaSpecificationExecutor<Cliente> {
    
    
     Optional<Cliente> findByRut(Long rut);
        
     @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths ={"roles"})
    
     List<Cliente> findAll(); 
  
     @EntityGraph(type = EntityGraphType.LOAD, attributePaths ={"roles"})
     @Override
   Optional<Cliente> findById(String id); 
    
}
      
  







