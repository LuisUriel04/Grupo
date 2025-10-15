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
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioOfertas;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioLineasPostulacion;

@Service
@Primary
public class ServiciosOfertas implements IServicioOfertas {

    @Autowired
    private IRepositorioOfertas repositorioOfertas;

    @Autowired
    private IRepositorioLineasPostulacion repositorioLineaPostulacion;

    // -------------------------------
    // LISTAR TODAS LAS OFERTAS
    // -------------------------------
    @Override
    public List<Oferta> listar() {
        return repositorioOfertas.findAll();
    }

    // -------------------------------
    // BUSCAR OFERTAS POR TÍTULO
    // -------------------------------
    @Override
    public List<Oferta> buscar(String textoABuscar) {
        return repositorioOfertas.findByTituloContainingIgnoreCase(textoABuscar);
    }

    // -------------------------------
    // OBTENER OFERTA POR ID
    // -------------------------------
    @Override
    public Oferta obtener(Integer id) {
        return repositorioOfertas.findById(id).orElse(null);
    }

<<<<<<< HEAD
  @Override
public void agregar(Oferta oferta) throws ExcepcionBIOSWork {
   
   
    if (oferta.getId() != null) { // verificamos si el id de ofer existe
        Oferta ofertaExistente = repositorioOfertas.findById(oferta.getId()).orElse(null);
        
        if (ofertaExistente != null) {
             throw new ExcepcionYaExiste("La Oferta de Trabajo Ya existe.");
        }
=======
    // -------------------------------
    // AGREGAR NUEVA OFERTA
    // -------------------------------
    @Override
    @Transactional
    public void agregar(Oferta oferta) throws ExcepcionBIOSWork {
        Oferta ofertaExistente = repositorioOfertas.findById(oferta.getId()).orElse(null);
        if (ofertaExistente != null) {
            throw new ExcepcionYaExiste("La oferta de trabajo ya existe.");
        }
        repositorioOfertas.save(oferta);
>>>>>>> 03a910bcd582454fdc6c68f7e796591e5b602a68
    }
    
    repositorioOfertas.save(oferta);
}

@Override
public List<Oferta> ListarPorArea(String nombre) {
    
    return repositorioOfertas.findByAreaNombre(nombre);
}


    

    // -------------------------------
    // MODIFICAR OFERTA EXISTENTE
    // -------------------------------
    @Override
    public void modificar(Oferta oferta) throws ExcepcionBIOSWork {
        if (!repositorioOfertas.existsById(oferta.getId())) {
            throw new ExcepcionNoExiste("La oferta a modificar no existe.");
        }
        repositorioOfertas.save(oferta);
    }

    // -------------------------------
    // ELIMINAR OFERTA
    // -------------------------------
    @Override
    public void eliminar(Integer id) throws ExcepcionBIOSWork {
        if (!repositorioOfertas.existsById(id)) {
            throw new ExcepcionNoExiste("La oferta a eliminar no existe.");
        }
        repositorioOfertas.deleteById(id);
    }
<<<<<<< HEAD
    @Override
    public List<Oferta> listarPorCliente(String usuario) {
        return repositorioOfertas.findByClienteUsuario(usuario); 
=======

    // -------------------------------
    // LISTAR POSTULACIONES POR OFERTA
    // -------------------------------
    @Override
    public List<Postulacion> listarPostulacionesPorOferta(Integer idOferta) throws ExcepcionBIOSWork {
        Oferta oferta = repositorioOfertas.findById(idOferta)
                .orElseThrow(() -> new ExcepcionNoExiste("La oferta no existe."));

        return repositorioLineaPostulacion.findAllByOfertaOrderByFechaPosAsc(oferta)
                .stream()
                .filter(p -> p.getPostulante() != null)
                .collect(Collectors.toList());
    }

    // -------------------------------
    // LISTAR OFERTAS VIGENTES POR POSTULANTE (con filtro)
    // -------------------------------
    @Override
    public List<Oferta> listarVigentesPorPostulante(String nombreUsuarioPostulante, boolean mostrarSoloNoPostuladas)
            throws ExcepcionBIOSWork {

        LocalDate hoy = LocalDate.now();

        // 1️⃣ Trae todas las ofertas con fecha de cierre vigente
        List<Oferta> vigentes = repositorioOfertas.findByFechaCierreGreaterThanEqual(hoy);

        if (nombreUsuarioPostulante == null || nombreUsuarioPostulante.isBlank()) {
            return vigentes;
        }

        // 2️⃣ Filtra según el estado (postulado o no postulado)
        return vigentes.stream()
                .filter(oferta -> {
                    boolean postulado = oferta.getPostulaciones().stream()
                            .anyMatch(p -> p.getPostulante() != null &&
                                           p.getPostulante().getUsuario().equals(nombreUsuarioPostulante));
                    return mostrarSoloNoPostuladas ? !postulado : postulado;
                })
                .collect(Collectors.toList());
    }
>>>>>>> 03a910bcd582454fdc6c68f7e796591e5b602a68
}
}