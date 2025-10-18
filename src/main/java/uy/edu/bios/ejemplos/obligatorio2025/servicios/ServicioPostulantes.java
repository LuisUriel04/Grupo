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
       
      /*  @Override
    public void eliminar(String ci) throws ExcepcionBIOSWork {
        
     
        Postulante postulanteAEliminar = repositorioPostulantes.findById(ci)
            .orElseThrow(() -> new ExcepcionBIOSWork("No se puede eliminar, el Postulante con CI " + ci + " no existe."));
            
       
        repositorioPostulantes.delete(postulanteAEliminar);
    }

 */
// Archivo: ServicioPostulantes.java

@Override
@Transactional // La transacción asegura que TODO se revierta si algo falla.
public void eliminar(String ci) throws ExcepcionBIOSWork {
    
    // 1. Buscar al postulante (y validar su existencia)
    Postulante postulanteAEliminar = repositorioPostulantes.findById(ci)
        .orElseThrow(() -> new ExcepcionBIOSWork("No se puede eliminar, el Postulante con CI " + ci + " no existe."));
    
    // -------------------------------------------------------------------------
    // PASO 2: REVERTIR LAS VACANTES DE TODAS SUS POSTULACIONES
    // -------------------------------------------------------------------------
    
    // Obtener todas las postulaciones del postulante
    List<Postulacion> postulaciones = repositorioLineaPostulacion.findByPostulante(postulanteAEliminar);
    
    for (Postulacion post : postulaciones) {
        // Obtenemos la oferta asociada a la postulación
        Oferta oferta = post.getOferta();
        
        if (oferta != null) {
            // Revertir la vacante: la incrementamos en 1
            oferta.setVacantes(oferta.getVacantes() + 1);
            
            // Guardamos la OFERTA actualizada en la base de datos
            repositorioOfertas.save(oferta); 
        }
    }
    
    // -------------------------------------------------------------------------
    // PASO 3: LIMPIEZA Y ELIMINACIÓN FINAL
    // -------------------------------------------------------------------------
    
    // Es buena práctica eliminar explícitamente las postulaciones
    // (a menos que uses una eliminación en cascada muy estricta en JPA)
    repositorioLineaPostulacion.deleteAll(postulaciones);
    
    // Finalmente, eliminar al postulante.
    repositorioPostulantes.delete(postulanteAEliminar);
}

}
       
       

    
   



    