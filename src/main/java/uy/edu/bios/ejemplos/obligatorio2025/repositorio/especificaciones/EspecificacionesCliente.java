package uy.edu.bios.ejemplos.obligatorio2025.repositorio.especificaciones;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;

public class EspecificacionesCliente {

    public static Specification<Cliente> rutIgualA(String textoRut) {
    if (textoRut == null || textoRut.isBlank()) return null;

    Long rut;

    // Intentamos convertir el texto a Long
    try {
        rut = Long.parseLong(textoRut);
    } catch (NumberFormatException e) {
        // Si no se puede convertir, retornamos null (no hacemos filtro)
        return null;
    }

   return new Specification<Cliente>() {
    @Override
    public Predicate toPredicate(Root<Cliente> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
        return criteriaBuilder.equal(root.get("nombre"), rut);
    }
};

}


    // Especificación para filtrar por nombre (descripcion)
    public static Specification<Cliente> descripcionContiene(String descripcion) {
        if (descripcion == null) return null;
        return (root, query, criteriaBuilder) -> 
            criteriaBuilder.like(root.get("nombre"), "%" + descripcion + "%");
    }

    // Especificación combinada para buscar por rut o nombre
    public static Specification<Cliente> buscar(String criterio) {
        if (criterio == null || criterio.isBlank()) return null;

         return Specification.anyOf(rutIgualA(criterio), descripcionContiene(criterio));
    }
}





