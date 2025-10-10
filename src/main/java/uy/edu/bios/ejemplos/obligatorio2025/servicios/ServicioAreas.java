package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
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
        return repo.findByNombre(criterioNombre);
    }

    @Override
    public Area obtener(String nombre) {
        if (nombre == null) return null;
        return repo.findById(nombre).orElse(null);
    }

    @Override
    public void agregar(Area area) throws ExcepcionBIOSWork {
        if (area == null || area.getNombre() == null || area.getNombre().isBlank()) {
            throw new ExcepcionYaExiste("El nombre del área es obligatorio.");
        }
        if (repo.existsById(area.getNombre())) {
            throw new ExcepcionYaExiste("El área ya existe: " + area.getNombre());
        }
        repo.save(area);
    }

    @Override
    public void modificar(Area area) throws ExcepcionBIOSWork {
        if (area == null || area.getNombre() == null || area.getNombre().isBlank()) {
            throw new ExcepcionNoExiste("El nombre del área es obligatorio.");
        }
        if (!repo.existsById(area.getNombre())) {
            throw new ExcepcionNoExiste("No existe un área con nombre: " + area.getNombre());
        }
        repo.save(area);
    }

    @Override
    public void eliminar(String nombre) throws ExcepcionBIOSWork {
        if (!repo.existsById(nombre)) {
            throw new ExcepcionNoExiste("No existe un área con nombre: " + nombre);
        }
        repo.deleteById(nombre);
    }
}

