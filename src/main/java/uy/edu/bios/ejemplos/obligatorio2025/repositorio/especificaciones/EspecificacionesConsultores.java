package uy.edu.bios.ejemplos.obligatorio2025.repositorio.especificaciones;

import org.springframework.data.jpa.domain.Specification;


import uy.edu.bios.ejemplos.obligatorio2025.modelo.Consultor;

public class EspecificacionesConsultores {
    
public static Specification<Consultor> buscarPorUsuario(String usuario) {
        if (usuario == null) return null;

        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("usuario"), usuario);
    }
 
    
public static Specification<Consultor> descripcionContiene(String descripcion) {
        if (descripcion == null) return null;
        return (root, query, criteriaBuilder) -> 
            criteriaBuilder.like(root.get("usuario"), "%" + descripcion + "%");
    }
    

}






