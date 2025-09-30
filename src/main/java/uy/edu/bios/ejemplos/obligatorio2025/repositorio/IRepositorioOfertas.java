package uy.edu.bios.ejemplos.obligatorio2025.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;

public interface IRepositorioOfertas extends JpaRepository<Oferta,Integer>{
    
List<Oferta> findByTituloContainingIgnoreCase(String titulo);


}
