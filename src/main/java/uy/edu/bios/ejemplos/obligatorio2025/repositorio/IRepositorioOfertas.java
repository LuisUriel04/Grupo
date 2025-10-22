package uy.edu.bios.ejemplos.obligatorio2025.repositorio;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;


import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;

public interface IRepositorioOfertas extends JpaRepository<Oferta,Integer>, JpaSpecificationExecutor<Oferta>{
    
//List<Oferta> findByTitulo(String titulo);

Optional<Oferta> findByTitulo(String titulo);

Optional<Oferta> findByCliente(Cliente cliente);

    
    List<Oferta> findByFechaCierreGreaterThanEqual(LocalDate fecha);

    // Listar ofertas por área
    List<Oferta> findByAreaNombre(String nombreArea);

List<Oferta> findByClienteUsuario(String usuario);

List<Oferta> findByFechaCierreGreaterThanEqualAndArea_Nombre(LocalDate fecha, String nombreArea);// agregado 18/10


}
