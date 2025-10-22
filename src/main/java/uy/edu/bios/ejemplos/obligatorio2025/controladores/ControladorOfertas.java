package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import java.security.Principal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


import jakarta.validation.Valid; // Nota: Usamos jakarta.validation.Valid (o javax.validation.Valid)
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Area;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulacion;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulante;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioAreas;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioClientes;

import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioOfertas;
import java.util.Objects;



@Controller
@RequestMapping("/ofertas")
public class ControladorOfertas {

    @Autowired
    private IServicioOfertas servicioOfertas;

    @Autowired
    private IServicioClientes servicioClientes;

    @Autowired
    private IServicioAreas servicioAreas;

    
    private void cargarAreasEnModelo(Model model) {
        model.addAttribute("areasDisponibles", servicioAreas.listar());
    }


/*  @GetMapping
    public String mostrarIndex(String criterio, Model model) {
        List<Oferta> oferta = servicioOfertas.buscarPorTitulo(criterio);

        model.addAttribute("ofertas", oferta);

        return "ofertas/listaOfertas"; 
            
       
    
    } */

 


  @GetMapping("/detalle/{id}")
public String verDetalleOferta(@PathVariable Integer id, Model model) throws ExcepcionBIOSWork {
    Oferta oferta = servicioOfertas.obtener(id);

    if (oferta == null) {
        model.addAttribute("mensaje", "Oferta no encontrada con id: " + id);
        return "ofertas/listaOfertas"; 
    }

    model.addAttribute("oferta", oferta);
    return "ofertas/detalle"; 
}





    @GetMapping("/agregar")
    public String mostrarAgregar(@ModelAttribute Oferta oferta, Model model) {
        cargarAreasEnModelo(model);
        return "ofertas/formAgregar";
    }


     @PostMapping("/agregar")
     public String procesarAgregar(@ModelAttribute @Valid Oferta oferta, BindingResult result,
                              Model model, Principal principal) {

    // Si no seleccionó área, agregamos un error manual
    if (oferta.getArea() == null || oferta.getArea().getId() == null) {
        result.rejectValue("area", "NotNull.oferta.area", "La oferta debe estar asociada a un área.");
    }

    if (result.hasErrors()) {
        cargarAreasEnModelo(model);
        return "ofertas/formAgregar";
    }

    try {
        Cliente cliente = servicioClientes.buscarPorNombre(principal.getName());
        if (cliente == null) throw new ExcepcionBIOSWork("No se encontró el cliente logueado.");

        // Ahora sí, obtenemos el área de la BD
        Area area = servicioAreas.obtenerPorId(oferta.getArea().getId());
        oferta.setCliente(cliente);
        oferta.setArea(area);
        oferta.setFechaPub(LocalDate.now());

        servicioOfertas.agregar(oferta);
        return "redirect:/ofertas";

    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "Error al agregar la oferta: " + e.getMessage());
        cargarAreasEnModelo(model);
        return "ofertas/formAgregar";
    }
}

    
    

    @GetMapping("/modificar/{id}")
    public String mostrarModificar(@PathVariable Integer id, Model model, Principal principal) {
        Oferta oferta = servicioOfertas.obtener(id);
        Cliente cliente = servicioClientes.buscarPorNombre(principal.getName());

        if (oferta == null) {
            model.addAttribute("mensaje", "La oferta a modificar no existe.");
            return "redirect:/ofertas";
        }

        if (cliente == null || !oferta.getCliente().getUsuario().equals(principal.getName())) {
            model.addAttribute("mensaje", "Acceso Denegado. No tiene permisos para modificar esta oferta.");
            return "redirect:/ofertas";
        }

        model.addAttribute("oferta", oferta);
        cargarAreasEnModelo(model);
        return "ofertas/formModificar";
    }

    @PostMapping("/modificar")
    public String procesarModificar(@ModelAttribute @Valid Oferta oferta, BindingResult result,
                                    Model model, Principal principal) {
        if (result.hasErrors()) {
            cargarAreasEnModelo(model);
            return "ofertas/formModificar";
        }

        try {
            Cliente cliente = servicioClientes.buscarPorNombre(principal.getName());
            Oferta existente = servicioOfertas.obtener(oferta.getId());

            if (existente == null || cliente == null ||
                !existente.getCliente().getUsuario().equals(principal.getName())) {
                throw new ExcepcionBIOSWork("Acceso Denegado. No tiene permisos para modificar esta oferta.");
            }

            // Obtener área por id (nuevo cambio)
            Area area = servicioAreas.obtenerPorId(oferta.getArea().getId());
            if (area == null) {
                model.addAttribute("mensaje", "Área de trabajo seleccionada no válida.");
                cargarAreasEnModelo(model);
                return "ofertas/formModificar";
            }

            oferta.setCliente(existente.getCliente());
            oferta.setArea(area);

            servicioOfertas.modificar(oferta);
            return "redirect:/ofertas";
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", e.getMessage());
            cargarAreasEnModelo(model);
            return "ofertas/formModificar";
        }
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, Principal principal, Model model) {
        try {
            Oferta oferta = servicioOfertas.obtener(id);
            Cliente cliente = servicioClientes.buscarPorNombre(principal.getName());

            if (oferta == null || cliente == null ||
                !oferta.getCliente().getUsuario().equals(cliente.getUsuario())) {
                throw new ExcepcionBIOSWork("No tiene permisos para eliminar esta oferta.");
            }

            servicioOfertas.eliminar(id);
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", e.getMessage());
        }
        return "redirect:/ofertas";
    }



    
   @GetMapping({"", "/", "/listar", "/listaOfertas"})
    public String listarOfertas(Model model, Principal principal) {
        try {
            List<Oferta> listaOfertas = servicioOfertas.listarPorCliente(principal.getName());
            model.addAttribute("ofertas", listaOfertas);
            cargarAreasEnModelo(model);
            return "ofertas/listaOfertas";
        } catch (Exception e) {
            model.addAttribute("mensaje", "Error al cargar las ofertas: " + e.getMessage());
            model.addAttribute("ofertas", new ArrayList<Oferta>());
            cargarAreasEnModelo(model);
            return "ofertas/listaOfertas";
       } 
     } 

    @GetMapping("/vigentes")
    public String mostrarVigentes(@RequestParam(required = false) String soloNoPostuladas,
                                  @RequestParam(required = false) String nombre,
                                  Model model, Principal principal) {
        try {
            cargarAreasEnModelo(model);
            String usuarioLogueado = principal != null ? principal.getName() : null;
            List<Oferta> ofertas;

            if (usuarioLogueado != null && "true".equalsIgnoreCase(soloNoPostuladas)) {
                ofertas = servicioOfertas.listarVigentesPorPostulante(usuarioLogueado, true, nombre);
            } else if (usuarioLogueado != null) {
                ofertas = servicioOfertas.listarVigentesPorPostulante(usuarioLogueado, false, nombre);
            } else {
                ofertas = (nombre != null && !nombre.isEmpty() && !"0".equals(nombre))
                          ? servicioOfertas.listarPorArea(nombre)
                          : servicioOfertas.listar();
            }

            model.addAttribute("ofertas", ofertas);
            model.addAttribute("soloNoPostuladas", soloNoPostuladas);
            model.addAttribute("areaSeleccionada", nombre);
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
            model.addAttribute("ofertas", new ArrayList<Oferta>());
            cargarAreasEnModelo(model);
        }

        return "ofertas/vigentes";
    }


@GetMapping("/postulantes/{idOferta}")
public String mostrarPostulantes(@PathVariable Integer idOferta, Model model) {
    try {
        List<Postulacion> postulaciones = servicioOfertas.listarPostulacionesPorOferta(idOferta);

        // Lista “plana” de postulantes para que la vista itere sin problemas:
        List<Postulante> postulantes = postulaciones.stream()
                .map(Postulacion::getPostulante)
                .filter(Objects::nonNull)
                .toList();

        model.addAttribute("postulantes", postulantes);                 
        model.addAttribute("cantidadPostulantes", postulantes.size());  
        model.addAttribute("idOferta", idOferta);
    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
    }
    return "ofertas/listaPostulantesOferta";
}


}
