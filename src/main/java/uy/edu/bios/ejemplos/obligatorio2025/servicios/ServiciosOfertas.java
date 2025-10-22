package uy.edu.bios.ejemplos.obligatorio2025.servicios;


import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionNoExiste;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionYaExiste;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulacion;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioLineasPostulacion;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioOfertas;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.especificaciones.EspecificacionesOferta;



@Service
@Primary
public class ServiciosOfertas implements IServicioOfertas {

    @Autowired
    private IRepositorioOfertas repositorioOfertas;

    
 @Autowired
    private IRepositorioLineasPostulacion repositorioLineaPostulacion;
    
    @Override
    public List<Oferta> listar() {
 
            LocalDate hoy = LocalDate.now();  return repositorioOfertas.findByFechaCierreGreaterThanEqual(hoy); 
         }

    
  /*   @Override
    public List<Oferta> buscar(String textoABuscar) {
       
        return repositorioOfertas.findByTitulo(textoABuscar);
    */

    @Override
public List<Oferta> buscarPorTitulo(String criterio) {
    
    Specification<Oferta> spec = EspecificacionesOferta.descripcionContiene(criterio);

    
    if (spec != null) {
        return repositorioOfertas.findAll(spec);
    } else {
        return repositorioOfertas.findAll(); 
    }
}
    @Override
    public Oferta obtener(Integer id) {
       
        return repositorioOfertas.findById(id).orElse(null);
    }


 

   @Override
   @Transactional
public void agregar(Oferta oferta) throws ExcepcionBIOSWork {
   
   
    if (oferta.getId() != null) { 
        Oferta ofertaExistente = repositorioOfertas.findById(oferta.getId()).orElse(null);
        
        if (ofertaExistente != null) {
             throw new ExcepcionYaExiste("La Oferta de Trabajo Ya existe.");
        }
    }
    
    repositorioOfertas.save(oferta);
}

@Override
public List<Oferta> listarPorArea(String nombre) {
    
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

@Override
public List<Postulacion> listarPostulacionesPorOferta(Integer idOferta) throws ExcepcionBIOSWork {
    Oferta oferta = repositorioOfertas.findById(idOferta)
            .orElseThrow(() -> new ExcepcionNoExiste("La oferta no existe."));

    return repositorioLineaPostulacion.findAllByOfertaOrderByFechaPosAsc(oferta)
            .stream()
            .filter(p -> p.getPostulante() != null)
            .collect(Collectors.toList());
}




@Override //18/10
public List<Oferta> listarVigentesPorPostulante(String nombreUsuarioPostulante, 
                                                boolean mostrarSoloNoPostuladas, 
                                                String nombreArea)
        throws ExcepcionBIOSWork {

    List<Oferta> ofertasBase;
    LocalDate hoy = LocalDate.now();

    
    
    
    if (!mostrarSoloNoPostuladas && nombreUsuarioPostulante != null && !nombreUsuarioPostulante.isBlank()) {
        
        
        if (nombreArea != null && !nombreArea.equals("0")) {
           
            ofertasBase = repositorioOfertas.findByAreaNombre(nombreArea);
        } else {
           
            ofertasBase = repositorioOfertas.findAll(); 
        }

    } else { 
        
        
       
        if (nombreArea != null && !nombreArea.equals("0")) {
            ofertasBase = repositorioOfertas.findByFechaCierreGreaterThanEqualAndArea_Nombre(hoy, nombreArea);
        } else {
            ofertasBase = repositorioOfertas.findByFechaCierreGreaterThanEqual(hoy);
        }
    }

   
    if (nombreUsuarioPostulante == null || nombreUsuarioPostulante.isBlank()) {
        return ofertasBase;
    }

    
    return ofertasBase.stream()
            .filter(oferta -> {
                
                boolean postulado = oferta.getPostulaciones().stream()
                        .anyMatch(p -> p.getPostulante() != null &&
                                       p.getPostulante().getUsuario().equals(nombreUsuarioPostulante));

                // Retorna la oferta si cumple con el criterio de 'mostrarSoloNoPostuladas'
                return mostrarSoloNoPostuladas ? !postulado : postulado;
            })
            .collect(Collectors.toList());
}


}


    

   
   
  
   




