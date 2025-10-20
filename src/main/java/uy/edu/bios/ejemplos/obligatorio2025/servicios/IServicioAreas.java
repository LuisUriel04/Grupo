package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Area;

public interface IServicioAreas {

    List<Area> listar();

    List<Area> buscar(String criterioNombre);

    Area obtenerPorId(Long id);      
    Area obtenerPorNombre(String nombre); 

    void agregar(Area area) throws ExcepcionBIOSWork;

    void modificar(Area area) throws ExcepcionBIOSWork;

    void eliminar(Long id) throws ExcepcionBIOSWork; 
}

