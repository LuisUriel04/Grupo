package uy.edu.bios.ejemplos.obligatorio2025.repositorio;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Area;



public interface IRepositorioAreas extends JpaRepository<Area, Long>, JpaSpecificationExecutor<Area>{


     //List<Area> findByNombre(String nombre);
    
     Optional<Area> findByNombre(String nombre);

}
    

