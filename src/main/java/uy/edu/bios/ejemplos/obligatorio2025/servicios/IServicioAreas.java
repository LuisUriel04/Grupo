package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Area;

public interface IServicioAreas {

    List<Area> listar();

    List<Area> buscar(String criterioNombre);

    Area obtener(String nombre);

    void agregar(Area area) throws ExcepcionBIOSWork;

    void modificar(Area area) throws ExcepcionBIOSWork;

    void eliminar(String nombre) throws ExcepcionBIOSWork;
}
