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

    @Override
    public void anadirUnaOferta(Integer id) {
        repositorioOfertas.findById(id).ifPresent(oferta -> {
            LocalDate hoy = LocalDate.now();

            if (oferta.getFechaCierre().isBefore(hoy)) return; // oferta vencida
            if (postulacionesSeleccionadas.contains(oferta)) return; // ya agregada
            if (postulacionesSeleccionadas.size() >= 3) return; // máximo 3

            postulacionesSeleccionadas.add(oferta);
        }); 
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
    public void postular(String ci) throws ExcepcionBIOSWork {
        if (postulacionesSeleccionadas.isEmpty()) {
            throw new ExcepcionBIOSWork("No hay ofertas seleccionadas.");
        }

        Postulante postulante = repositorioPostulantes.findById(ci)
                .orElseThrow(() -> new ExcepcionBIOSWork("No se encontró el postulante."));

        long cantidadActual = repositorioLineaPostulacion.countByPostulante(postulante);
        if (cantidadActual >= 3) {
            throw new ExcepcionBIOSWork("Ya tenés 3 postulaciones vigentes.");
        }

        for (Oferta oferta : postulacionesSeleccionadas) {
            if (oferta.getFechaCierre().isBefore(LocalDate.now())) {
                throw new ExcepcionBIOSWork("La oferta " + oferta.getTitulo() + " ya venció.");
            }

            boolean yaPostulado = repositorioLineaPostulacion
                    .findByPostulanteAndOferta(postulante, oferta)
                    .isPresent();

            if (yaPostulado) {
                throw new ExcepcionBIOSWork("Ya te postulaste a la oferta: " + oferta.getTitulo());
            }

            Postulacion postulacion = new Postulacion(postulante, oferta, LocalDateTime.now());
            repositorioLineaPostulacion.save(postulacion);
        }

        vaciarOferta(); 
    }

     @Override
    public List<Oferta> getPostulacionesSeleccionadas() {
        return postulacionesSeleccionadas;
    } 



}


