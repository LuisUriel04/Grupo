package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionNoExiste;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionYaExiste;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;

import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioOfertas;

@Service 
@Primary

public class ServiciosOfertas implements IServicioOfertas {

    
    @Autowired

    private IRepositorioOfertas repositorioOfertas;
    
    
    
    @Override
    public List<Oferta> Listar() {
        
     return repositorioOfertas.findAll();

    }

    @Override
    public List<Oferta> Buscar(String textoABuscar) {
        
         return repositorioOfertas.findByTituloContainingIgnoreCase(textoABuscar); 
    }

    @Override
    public Oferta obtener(Integer id) {
       
        return repositorioOfertas.findById(id).orElse(null);
    }

  @Override
public void agregar(Oferta oferta) throws ExcepcionBIOSWork {
   
   
    if (oferta.getId() != null) { // verificamos si el id de ofer existe
        Oferta ofertaExistente = repositorioOfertas.findById(oferta.getId()).orElse(null);
        
        if (ofertaExistente != null) {
             throw new ExcepcionYaExiste("La Oferta de Trabajo Ya existe.");
        }
    }
    
    repositorioOfertas.save(oferta);
}

@Override
public List<Oferta> ListarPorArea(String nombre) {
    
    return repositorioOfertas.findByAreaNombre(nombre);
}


    

    @Override
    public void modificar(Oferta oferta) throws ExcepcionBIOSWork {
       
        
        if (!repositorioOfertas.existsById(oferta.getId())) {
            throw new ExcepcionNoExiste("La oferta a modificar no existe.");
        }
        repositorioOfertas.save(oferta);
    }

    @Override
    public void eliminar(Integer id) throws ExcepcionBIOSWork {
        
      if (!repositorioOfertas.existsById(id)) {
            throw new ExcepcionNoExiste("La oferta a eliminar no existe.");
        }
        repositorioOfertas.deleteById(id);

    }
    @Override
    public List<Oferta> listarPorCliente(String usuario) {
        return repositorioOfertas.findByClienteUsuario(usuario); 
}
}