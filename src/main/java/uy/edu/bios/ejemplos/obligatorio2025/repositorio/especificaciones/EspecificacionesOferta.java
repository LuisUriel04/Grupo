package uy.edu.bios.ejemplos.obligatorio2025.repositorio.especificaciones;

import org.springframework.data.jpa.domain.Specification;


import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;

public class EspecificacionesOferta {


    public static Specification<Oferta> buscarPorTitulo(String titulo) {
        if (titulo == null) return null;

        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("titulo"), titulo);
    }
 
    



public static Specification<Oferta> descripcionContiene(String descripcion) {
    if (descripcion == null || descripcion.trim().isEmpty()) return null;
    
    
    String busqueda = "%" + descripcion.toLowerCase() + "%";

    return (root, query, criteriaBuilder) -> 
        criteriaBuilder.like(criteriaBuilder.lower(root.get("titulo")), busqueda);
}

    
}
