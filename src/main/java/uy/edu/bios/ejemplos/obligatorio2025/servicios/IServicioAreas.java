package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Area;

public interface IServicioAreas {
    
List<Area> listar();
    Area obtener(String nombre);

}
