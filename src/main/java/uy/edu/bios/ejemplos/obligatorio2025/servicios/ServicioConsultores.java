package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionNoExiste;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionYaExiste;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Area;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Consultor;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioClientes;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioConsultores;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.especificaciones.EspecificacionesArea;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.especificaciones.EspecificacionesCliente;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.especificaciones.EspecificacionesConsultores;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Usuario;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Rol;

@Service
@Primary
public class ServicioConsultores implements IServiciosConsultores {

   
    
    @Autowired
    private IRepositorioClientes repositorioClientes; 
    
    @Autowired
    private IRepositorioConsultores repositorioConsultores; 
    
     @Override
    public List<Consultor> Listar() {
        
        return repositorioConsultores.findAll();
    }
    
    
    @Override
    public Consultor obtener(String usuario) {
        
        return repositorioConsultores.findByUsuario(usuario).orElse(null); 
    }
    
     

@Override
public List<Consultor> buscarPorUsuario(String criterio) {
    
    Specification<Consultor> spec = EspecificacionesConsultores.descripcionContiene(criterio);

    
    if (spec != null) {
        return repositorioConsultores.findAll(spec);
    } else {
        return repositorioConsultores.findAll(); 
     }
}

    
    @Override
    public void agregar(Consultor consultor) throws ExcepcionBIOSWork {
        
        consultor.setActivo(true);
    
        Usuario usuarioExistente = repositorioConsultores.findById(consultor.getUsuario()).orElse(null);
    
        if (usuarioExistente == null) {
            usuarioExistente = repositorioClientes.findById(consultor.getUsuario()).orElse(null);
        }
    
        if (usuarioExistente != null) {
            throw new ExcepcionYaExiste("El usuario ya existe.");
        }
    
        consultor.getRoles().add(new Rol("consultor"));
    
        repositorioConsultores.save(consultor);
    }
    
    @Override
    public void modificar(Consultor consultor) throws ExcepcionBIOSWork {
        consultor.setActivo(true);

        Consultor consultorExiste = repositorioConsultores.findById(consultor.getUsuario()).orElse(null);

        if (consultorExiste == null) {
            throw new ExcepcionNoExiste("El consultor no existe.");
        }

        consultor.getRoles().clear();

        for (Rol r : consultorExiste.getRoles()) {
            consultor.getRoles().add(r);
        }

        repositorioConsultores.save(consultor);
    }
        
    @Override
    public void eliminar(String usuario) throws ExcepcionBIOSWork {
        
        
        Consultor consultorAEliminar = repositorioConsultores.findById(usuario)
             .orElseThrow(() -> new ExcepcionBIOSWork("No Se Puede eliminar, El Consutor " + usuario + " no existe."));
                
        
        repositorioConsultores.delete(consultorAEliminar);
    }
}

    
    


   
    
    
    
   
    
       
       