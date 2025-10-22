package uy.edu.bios.ejemplos.obligatorio2025.repositorio;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;


import uy.edu.bios.ejemplos.obligatorio2025.modelo.Consultor;




public interface IRepositorioConsultores extends JpaRepository<Consultor, String>, JpaSpecificationExecutor<Consultor>{
    

 
    
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = {"roles"})
    Optional<Consultor> findByUsuario(String usuario);

    
    List<Consultor> findByUsuarioContaining(String usuario);





}
