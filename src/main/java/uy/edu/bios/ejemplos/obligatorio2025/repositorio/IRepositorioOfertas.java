package uy.edu.bios.ejemplos.obligatorio2025.repositorio;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;

public interface IRepositorioOfertas extends JpaRepository<Oferta,Integer>{
    
List<Oferta> findByTituloContainingIgnoreCase(String titulo);

List<Oferta> findByCliente(Cliente cliente);

    
    List<Oferta> findByFechaCierreGreaterThanEqual(LocalDate fecha);

    // Listar ofertas por área
    List<Oferta> findByAreaNombre(String nombreArea);

List<Oferta> findByClienteUsuario(String usuario);

List<Oferta> findByFechaCierreGreaterThanEqualAndArea_Nombre(LocalDate fecha, String nombreArea);// agregado 18/10


}
