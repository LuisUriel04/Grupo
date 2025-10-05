package uy.edu.bios.ejemplos.obligatorio2025.repositorio;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Area;

public interface IRepositorioAreas extends JpaRepository<Area, String>{


     Optional<Area> findByNombre(String nombre);
    
}
    

