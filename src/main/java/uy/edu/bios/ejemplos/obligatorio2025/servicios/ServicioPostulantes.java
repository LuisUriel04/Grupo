package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionNoExiste;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionYaExiste;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulacion;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulante;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Rol;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Usuario;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioClientes;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioConsultores;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioLineasPostulacion;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioOfertas;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioPostulantes;



@Service 
@Primary
public class ServicioPostulantes implements IServicioPostulantes{

    @Autowired
    private IRepositorioPostulantes repositorioPostulantes;
    
    
    @Autowired
    private IRepositorioClientes repositorioClientes; 
    
    @Autowired
    private IRepositorioConsultores repositorioConsultores; 
    

 
@Autowired
private IRepositorioLineasPostulacion repositorioLineaPostulacion; // Para buscar las postulaciones
 
@Autowired
private IRepositorioOfertas repositorioOfertas;
    
    
    @Override
    public Postulante obtener(String ci) {
        return repositorioPostulantes.findByUsuario(ci).orElse(null);
    }
    
    
    
    @Override
    public void agregar(Postulante postulante) throws ExcepcionBIOSWork {
        
       postulante.setActivo(true);
 
        Usuario usuarioExistente = repositorioConsultores.findById(postulante.getUsuario()).orElse(null);
 
        if (usuarioExistente == null) {
            usuarioExistente = repositorioClientes.findById(postulante.getUsuario()).orElse(null);
        }
 
        if (usuarioExistente != null) {
            throw new ExcepcionYaExiste("El usuario ya existe.");
        }
 
        postulante.getRoles().add(new Rol("postulante"));
 
        repositorioPostulantes.save(postulante);
    }
 
       @Override
public void modificar(Postulante postulante) throws ExcepcionBIOSWork {
    postulante.setActivo(true);

    Postulante postulanteExiste = repositorioPostulantes.findById(postulante.getUsuario()).orElse(null);

    if (postulanteExiste == null) {
        throw new ExcepcionNoExiste("El cliente no existe.");
    }

    postulante.getRoles().clear();

    for (Rol r : postulanteExiste.getRoles()) {
        postulante.getRoles().add(r);
    }

    repositorioPostulantes.save(postulante);
}
       
     

@Override
@Transactional 
public void eliminar(String ci) throws ExcepcionBIOSWork {
    
    
    Postulante postulanteAEliminar = repositorioPostulantes.findById(ci)
        .orElseThrow(() -> new ExcepcionBIOSWork("No se puede eliminar, el Postulante con CI " + ci + " no existe."));
    
    
    
    
    List<Postulacion> postulaciones = repositorioLineaPostulacion.findByPostulante(postulanteAEliminar);
    
    for (Postulacion post : postulaciones) {
       
        Oferta oferta = post.getOferta();
        
        if (oferta != null) {
           
            oferta.setVacantes(oferta.getVacantes() + 1);
            
            
            repositorioOfertas.save(oferta); 
        }
    }
    
    
    repositorioLineaPostulacion.deleteAll(postulaciones);
    
    
    repositorioPostulantes.delete(postulanteAEliminar);
}

}
       
       

    
   



    