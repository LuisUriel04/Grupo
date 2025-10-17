package uy.edu.bios.ejemplos.obligatorio2025.repositorio;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;
import org.springframework.data.jpa.repository.JpaRepository;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulacion;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulante;

public interface IRepositorioPostulantes extends JpaRepository<Postulante, String>{
   
  
    
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = {"roles"})
    Optional<Postulante> findByUsuario(String usuario);

    
    List<Postulante> findByUsuarioContaining(String usuario);

    // Listar todos con roles cargados
    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = {"roles"})
    List<Postulante> findAll();

    
    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = {"roles"}) // Buscar por ID (CI) con roles cargados
    Optional<Postulante> findById(String ci);




}

