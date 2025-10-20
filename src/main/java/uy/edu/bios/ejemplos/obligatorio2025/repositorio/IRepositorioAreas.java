package uy.edu.bios.ejemplos.obligatorio2025.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Area;

public interface IRepositorioAreas extends JpaRepository<Area, Long>{


     List<Area> findByNombre(String nombre);
    


}
    

