package uy.edu.bios.ejemplos.obligatorio2025.repositorio;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor; // Importación correcta
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;


public interface IRepositorioClientes extends JpaRepository<Cliente, Long>, JpaSpecificationExecutor<Cliente> {
    
     Optional<Cliente> findByRut(Long rut);
}

