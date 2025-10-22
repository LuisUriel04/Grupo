package uy.edu.bios.ejemplos.obligatorio2025.repositorio.especificaciones;

import org.springframework.data.jpa.domain.Specification;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Area;


public class EspecificacionesArea {
    

public static Specification<Area> buscarPorNombre(String nombre) {
        if (nombre == null) return null;

        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("nombre"), nombre);
    }
 
    



public static Specification<Area> descripcionContiene(String descripcion) {
    if (descripcion == null || descripcion.trim().isEmpty()) return null;
    
    
    String busqueda = "%" + descripcion.toLowerCase() + "%";

    return (root, query, criteriaBuilder) -> 
        criteriaBuilder.like(criteriaBuilder.lower(root.get("nombre")), busqueda);
}



}
