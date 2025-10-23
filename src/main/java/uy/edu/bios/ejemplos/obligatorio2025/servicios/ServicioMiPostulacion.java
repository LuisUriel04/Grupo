package uy.edu.bios.ejemplos.obligatorio2025.servicios;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import org.springframework.web.context.annotation.SessionScope;


import jakarta.transaction.Transactional;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionNoExiste;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulacion;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulante;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioLineasPostulacion;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioOfertas;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioPostulantes;

@Service
@SessionScope
public class ServicioMiPostulacion implements IServicioMiPostulacion {

    @Autowired
    private IRepositorioOfertas repositorioOfertas;

    @Autowired
    private IRepositorioPostulantes repositorioPostulantes;

    @Autowired
    private IRepositorioLineasPostulacion repositorioLineaPostulacion;

   

   
   private List<Oferta> postulacionesSeleccionadas = new ArrayList<>();

   


  @Override
public List<Oferta> getOfertasPostuladas(String nombreUsuario) {
   
    Postulante postulante = repositorioPostulantes.findById(nombreUsuario)

        .orElseThrow(() -> new RuntimeException("Postulante no encontrado con ID: " + nombreUsuario)); 

    List<Postulacion> postulaciones = repositorioLineaPostulacion.findByPostulante(postulante); 
    
  
    return postulaciones.stream()
                .map(Postulacion::getOferta)
                .collect(Collectors.toList());
}
   
   
    public ServicioMiPostulacion() {
        postulacionesSeleccionadas = new ArrayList<>();
    } 

    @Override
    public Postulacion getPostulacion() {
        if (postulacionesSeleccionadas.isEmpty()) return null;
        return new Postulacion(null, postulacionesSeleccionadas.get(0), null);
    }

    

 @Override
public void anadirUnaOferta(Integer id) throws ExcepcionBIOSWork { 
    
    
    Oferta oferta = repositorioOfertas.findById(id)
        .orElseThrow(() -> new ExcepcionBIOSWork("La oferta con ID " + id + " no existe."));

    LocalDate hoy = LocalDate.now();

    
    if (oferta.getFechaCierre().isBefore(hoy)) {
        throw new ExcepcionBIOSWork("La oferta '" + oferta.getTitulo() + "' ya venció. No se puede añadir.");
    } 
    
    
    if (oferta.getVacantes() <= 0) {
        
        throw new ExcepcionBIOSWork("La oferta '" + oferta.getTitulo() + "' ya no tiene vacantes disponibles. No se puede añadir.");
    }
    
    
    if (postulacionesSeleccionadas.size() >= 3) {
        throw new ExcepcionBIOSWork("Ya tienes el límite de 3 ofertas seleccionadas. Quita una para añadir otra.");
    }
    
    if (postulacionesSeleccionadas.contains(oferta)) {
        return; 
    }

    
    postulacionesSeleccionadas.add(oferta);
}
    
    @Override
    public void quitarUnaOferta(Integer id) {
        postulacionesSeleccionadas.removeIf(oferta -> oferta.getId().equals(id));
    }

    @Override
    public void quitarOferta(Integer id) {
        quitarUnaOferta(id);
    }

    @Override
    public void vaciarOferta() {
        postulacionesSeleccionadas.clear();
    }

    
   @Override 
    @Transactional
    public void postularAunaOferta(String nombreUsuario, Integer idOferta) throws ExcepcionBIOSWork {
        
        // 1. Obtener el Postulante
        Postulante postulante = repositorioPostulantes.findById(nombreUsuario)
                .orElseThrow(() -> new ExcepcionBIOSWork("No se encontró el postulante con nombre de usuario: " + nombreUsuario));

        // 2. Obtener la Oferta
        Oferta oferta = repositorioOfertas.findById(idOferta)
                .orElseThrow(() -> new ExcepcionBIOSWork("La oferta con ID " + idOferta + " no existe."));

        // 3. Validaciones
        
        // a. Límite de postulaciones vigentes (solo si se agrega una)
        long cantidadActual = repositorioLineaPostulacion.countByPostulante(postulante);
        if (cantidadActual >= 3) {
            throw new ExcepcionBIOSWork("Ya tienes el límite de 3 postulaciones vigentes (incluyendo esta).");
        }
        
        // b. Vigencia
        if (oferta.getFechaCierre().isBefore(LocalDate.now())) {
            throw new ExcepcionBIOSWork("La oferta " + oferta.getTitulo() + " ya venció. No se puede postular.");
        }
        
        // c. Vacantes
        if (oferta.getVacantes() <= 0) {
            throw new ExcepcionBIOSWork("La oferta " + oferta.getTitulo() + " ya no tiene vacantes disponibles.");
        }
        
        // d. Ya postulado
        boolean yaPostulado = repositorioLineaPostulacion
                .findByPostulanteAndOferta(postulante, oferta)
                .isPresent();

        if (yaPostulado) {
            throw new ExcepcionBIOSWork("Ya te postulaste a la oferta: " + oferta.getTitulo());
        }

        // 4. Creación de la Postulación
        Postulacion postulacion = new Postulacion(postulante, oferta, LocalDateTime.now());
        repositorioLineaPostulacion.save(postulacion);
        
        // 5. Actualización de Vacantes
        oferta.setVacantes(oferta.getVacantes() - 1);
        repositorioOfertas.save(oferta);
    }




 @Override 
@Transactional
public void postular(String ci) throws ExcepcionBIOSWork {
    if (postulacionesSeleccionadas.isEmpty()) {
        throw new ExcepcionBIOSWork("No hay ofertas seleccionadas.");
    }

    Postulante postulante = repositorioPostulantes.findById(ci)
            .orElseThrow(() -> new ExcepcionBIOSWork("No se encontró el postulante."));

    long cantidadActual = repositorioLineaPostulacion.countByPostulante(postulante);
    if (cantidadActual + postulacionesSeleccionadas.size() > 3) {
        throw new ExcepcionBIOSWork("Al postularte a las ofertas seleccionadas, superarías el límite de 3 postulaciones vigentes.");
    }

    // FASE 1: VALIDACIÓN COMPLETA
    for (Oferta ofertaEnLista : postulacionesSeleccionadas) {
        Oferta ofertaActualizada = repositorioOfertas.findById(ofertaEnLista.getId())
                .orElseThrow(() -> new ExcepcionNoExiste("Oferta no encontrada con ID: " + ofertaEnLista.getId()));

        if (ofertaActualizada.getFechaCierre().isBefore(LocalDate.now())) {
            throw new ExcepcionBIOSWork("La oferta " + ofertaActualizada.getTitulo() + " ya venció.");
        }
        
        if (ofertaActualizada.getVacantes() <= 0) {
            throw new ExcepcionBIOSWork("La oferta " + ofertaActualizada.getTitulo() + " ya no tiene vacantes disponibles.");
        }
        
        boolean yaPostulado = repositorioLineaPostulacion
                .findByPostulanteAndOferta(postulante, ofertaActualizada)
                .isPresent();

        if (yaPostulado) {
            throw new ExcepcionBIOSWork("Ya te postulaste a la oferta: " + ofertaActualizada.getTitulo());
        }
    }
    
   
    for (Oferta ofertaEnLista : postulacionesSeleccionadas) {
        Oferta ofertaAProcesar = repositorioOfertas.findById(ofertaEnLista.getId()).get();

       
       Postulacion postulacion = new Postulacion(postulante, ofertaAProcesar, LocalDateTime.now());
        repositorioLineaPostulacion.save(postulacion);
        
        
        ofertaAProcesar.setVacantes(ofertaAProcesar.getVacantes() - 1);
        repositorioOfertas.save(ofertaAProcesar);
    }

    vaciarOferta(); 
} 



@Override
    public List<Oferta> getPostulacionesSeleccionadas() {
        return postulacionesSeleccionadas;
    } 


 @Override 
@Transactional 
public void cancelarPostulacion(String nombreUsuario, Integer idOferta) throws ExcepcionBIOSWork {
   
    
    Postulante postulante = repositorioPostulantes.findById(nombreUsuario)
            .orElseThrow(() -> new ExcepcionBIOSWork("Postulante no encontrado."));

    
    Oferta oferta = repositorioOfertas.findById(idOferta)
            .orElseThrow(() -> new ExcepcionBIOSWork("La oferta con ID " + idOferta + " no existe."));

   
    Optional<Postulacion> optPostulacion = repositorioLineaPostulacion
            .findByPostulanteAndOferta(postulante, oferta); 

    if (optPostulacion.isEmpty()) {
        throw new ExcepcionBIOSWork("No se encontró una postulación activa a la oferta.");
    }

   
    Postulacion postulacionACancelar = optPostulacion.get();
    repositorioLineaPostulacion.delete(postulacionACancelar); 
    
 
    oferta.setVacantes(oferta.getVacantes() + 1);
    repositorioOfertas.save(oferta);
} 





}