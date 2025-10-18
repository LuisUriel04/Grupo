package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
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

   // private List<Oferta> postulacionesSeleccionadas; 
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

    /* @Override
    public void anadirUnaOferta(Integer id) {
        repositorioOfertas.findById(id).ifPresent(oferta -> {
            LocalDate hoy = LocalDate.now();

            if (oferta.getFechaCierre().isBefore(hoy)) return; // oferta vencida
            if (postulacionesSeleccionadas.contains(oferta)) return; // ya agregada
            if (postulacionesSeleccionadas.size() >= 3) return; // máximo 3

            postulacionesSeleccionadas.add(oferta);
        }); 
     } 
 */

 @Override
public void anadirUnaOferta(Integer id) throws ExcepcionBIOSWork { 
    
    // 1. Buscar la oferta (usamos orElseThrow para lanzar ExcepcionBIOSWork si no existe)
    Oferta oferta = repositorioOfertas.findById(id)
        .orElseThrow(() -> new ExcepcionBIOSWork("La oferta con ID " + id + " no existe."));

    LocalDate hoy = LocalDate.now();

    // 2. VALIDACIÓN 1: OFERTA VENCIDA
    if (oferta.getFechaCierre().isBefore(hoy)) {
        throw new ExcepcionBIOSWork("La oferta '" + oferta.getTitulo() + "' ya venció. No se puede añadir.");
    } 
    
    // 3. VALIDACIÓN CRÍTICA: VACANTES DISPONIBLES
    if (oferta.getVacantes() <= 0) {
        // Lanzamos la excepción si no hay vacantes (Vacantes: 0)
        throw new ExcepcionBIOSWork("La oferta '" + oferta.getTitulo() + "' ya no tiene vacantes disponibles. No se puede añadir.");
    }
    
    // 4. VALIDACIÓN 3: LÍMITE MÁXIMO (3)
    if (postulacionesSeleccionadas.size() >= 3) {
        throw new ExcepcionBIOSWork("Ya tienes el límite de 3 ofertas seleccionadas. Quita una para añadir otra.");
    }
    
    // 5. VALIDACIÓN 4: YA AGREGADA
    if (postulacionesSeleccionadas.contains(oferta)) {
        return; 
    }

    // 6. Agregar la oferta si todas las validaciones pasan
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

    





@Override /// CLOUDDDD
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
    
    // FASE 2: PROCESAMIENTO (solo si todo validó OK)
    for (Oferta ofertaEnLista : postulacionesSeleccionadas) {
        Oferta ofertaAProcesar = repositorioOfertas.findById(ofertaEnLista.getId()).get();

        // 1. Crear y guardar la Postulación
       Postulacion postulacion = new Postulacion(postulante, ofertaAProcesar, LocalDateTime.now());
        repositorioLineaPostulacion.save(postulacion);
        
        // 2. DESCONTAR VACANTE (UNA SOLA VEZ)
        ofertaAProcesar.setVacantes(ofertaAProcesar.getVacantes() - 1);
        repositorioOfertas.save(ofertaAProcesar);
    }

    vaciarOferta(); 
}



@Override
    public List<Oferta> getPostulacionesSeleccionadas() {
        return postulacionesSeleccionadas;
    } 



}


