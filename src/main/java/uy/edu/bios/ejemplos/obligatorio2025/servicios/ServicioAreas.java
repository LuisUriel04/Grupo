package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Area;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioAreas;

@Service
@Primary


public class ServicioAreas implements IServicioAreas{

 @Autowired
    private IRepositorioAreas repositorioAreas;
    
    
    
    @Override
    public List<Area> listar() {
        
        return repositorioAreas.findAll();
       
    }

  @Override
public Area obtener(String nombre) {
    return repositorioAreas.findByNombre(nombre).orElse(null);
}




    




}
