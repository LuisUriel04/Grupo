package uy.edu.bios.ejemplos.obligatorio2025.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;


import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulante;

public interface IRepositorioPostulantes extends JpaRepository<Postulante, String>{
    
}
