package uy.edu.bios.ejemplos.obligatorio2025.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Consultor;



public interface IRepositorioConsultores extends JpaRepository<Consultor, String>{
    

    List<Consultor> findByUsuarioContaining(String usuario);
}
