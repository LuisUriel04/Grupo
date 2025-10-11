package uy.edu.bios.ejemplos.obligatorio2025.repositorio;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulacion;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulante;

public interface IRepositorioLineasPostulacion extends JpaRepository<Postulacion, Long> {
    


    // Buscar todas las postulaciones de un postulante
    List<Postulacion> findByPostulante(Postulante postulante);

    // Buscar todas las postulaciones de una oferta
    List<Postulacion> findByOferta(Oferta oferta);

    // Buscar si un postulante ya se postuló a una oferta específica
    Optional<Postulacion> findByPostulanteAndOferta(Postulante postulante, Oferta oferta);

    // Contar cuántas postulaciones hay para una oferta
    long countByOferta(Oferta oferta);

    // Contar cuántas postulaciones hizo un postulante
    long countByPostulante(Postulante postulante);

    // Listar todas las ofertas a las que se postuló un postulante (método útil para servicio)
    List<Postulacion> findAllByPostulanteOrderByFechaPosDesc(Postulante postulante);

    // Listar todos los postulantes de una oferta ordenados por fecha de postulación
    List<Postulacion> findAllByOfertaOrderByFechaPosAsc(Oferta oferta);
}


    

