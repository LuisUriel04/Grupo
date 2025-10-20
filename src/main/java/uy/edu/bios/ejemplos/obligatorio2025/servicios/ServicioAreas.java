package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.dao.DataIntegrityViolationException;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBajaLogica;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionNoExiste;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionYaExiste;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Area;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioAreas;

@Service
@Primary
public class ServicioAreas implements IServicioAreas {

    @Autowired
    private IRepositorioAreas repo;

    @Override
    public List<Area> listar() {
        return repo.findAll();
    }

    @Override
    public List<Area> buscar(String criterioNombre) {
        if (criterioNombre == null || criterioNombre.isBlank()) {
            return repo.findAll();
        }
        return repo.findByNombre(criterioNombre); // busca por nombre aunque no sea PK
    }

    @Override
    public Area obtenerPorId(Long id) {
        if (id == null) return null;
        return repo.findById(id).orElse(null);
    }

    @Override
    public Area obtenerPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) return null;
        List<Area> areas = repo.findByNombre(nombre.trim());
        return areas.isEmpty() ? null : areas.get(0); // devuelve la primera coincidencia
    }

    @Override
    public void agregar(Area area) throws ExcepcionBIOSWork {
        if (area == null || area.getNombre() == null || area.getNombre().isBlank()) {
            throw new ExcepcionYaExiste("El nombre del área es obligatorio.");
        }
        // Verifica si ya existe un área con el mismo nombre
        if (!repo.findByNombre(area.getNombre().trim()).isEmpty()) {
            throw new ExcepcionYaExiste("El área ya existe: " + area.getNombre());
        }
        repo.save(area);
    }

    @Override
    public void modificar(Area area) throws ExcepcionBIOSWork {
        if (area == null || area.getId() == null) {
            throw new ExcepcionNoExiste("El área no existe o el ID es nulo.");
        }
        Area existente = repo.findById(area.getId()).orElse(null);
        if (existente == null) {
            throw new ExcepcionNoExiste("No existe un área con ID: " + area.getId());
        }

        // Actualiza los campos que pueden modificarse
        existente.setNombre(area.getNombre().trim());

        repo.save(existente);
    }

    



@Override
    public void eliminar(Long id)
            throws ExcepcionBIOSWork {
        Area areaExistente = repo.findById(id).orElse(null);

        if (areaExistente == null) {
            throw new ExcepcionNoExiste("El Area a eliminar no existe.");
        }

        try {
            repo.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new ExcepcionBajaLogica("El Area Ya tiene Ofertas Asociadas.");
        }
    }

}