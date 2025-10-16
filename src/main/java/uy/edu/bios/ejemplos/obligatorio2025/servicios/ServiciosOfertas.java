package uy.edu.bios.ejemplos.obligatorio2025.servicios;


import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionNoExiste;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionYaExiste;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulacion;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioLineasPostulacion;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioOfertas;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioPostulantes;


@Service
@Primary
public class ServiciosOfertas implements IServicioOfertas {

    @Autowired
    private IRepositorioOfertas repositorioOfertas;

 @Autowired
    private IRepositorioLineasPostulacion repositorioLineaPostulacion;
    
    @Override
    public List<Oferta> listar() {
        return repositorioOfertas.findAll();
    }

    
    @Override
    public List<Oferta> buscar(String textoABuscar) {
        return repositorioOfertas.findByTituloContainingIgnoreCase(textoABuscar);
    }

    
    @Override
    public Oferta obtener(Integer id) {
        return repositorioOfertas.findById(id).orElse(null);
    }


 

   @Override
   @Transactional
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

@Override
public List<Oferta> listarVigentesPorPostulante(String nombreUsuarioPostulante, boolean mostrarSoloNoPostuladas)
        throws ExcepcionBIOSWork {

    LocalDate hoy = LocalDate.now();

    // Obtiene todas las ofertas vigentes
    List<Oferta> vigentes = repositorioOfertas.findByFechaCierreGreaterThanEqual(hoy);

    // Si no se pasa un nombre de usuario, se retornan todas las ofertas vigentes
    if (nombreUsuarioPostulante == null || nombreUsuarioPostulante.isBlank()) {
        return vigentes;
    }

    // Filtra las ofertas basándose en si el postulante ya se ha postulado o no
    return vigentes.stream()
            .filter(oferta -> {
                boolean postulado = oferta.getPostulaciones().stream()
                        .anyMatch(p -> p.getPostulante() != null &&
                                       p.getPostulante().getUsuario().equals(nombreUsuarioPostulante));
                return mostrarSoloNoPostuladas ? !postulado : postulado;
            })
            .collect(Collectors.toList());
}

}