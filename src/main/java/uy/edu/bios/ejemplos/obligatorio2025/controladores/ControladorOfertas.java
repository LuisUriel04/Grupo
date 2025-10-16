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
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioAreas;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioClientes;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioOfertas;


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


@GetMapping("/agregar")
    public String mostrarAgregar(@ModelAttribute Oferta oferta, Model model) {
        cargarAreasEnModelo(model);
        return "ofertas/formAgregar";
    }





    @PostMapping("/agregar")
    public String procesarAgregar(@ModelAttribute @Valid Oferta oferta, BindingResult result, Model model, Principal principal) {
        if (result.hasErrors()) {
            cargarAreasEnModelo(model);
            return "ofertas/formAgregar";
        }

        try {
            Cliente cliente = servicioClientes.obtenerPorUsuario(principal.getName());
            if (cliente == null) {
                throw new ExcepcionBIOSWork("No se encontró el cliente logueado.");
            }

            Area area = servicioAreas.obtener(oferta.getArea().getNombre());
            if (area == null) {
                model.addAttribute("mensaje", "Área de trabajo seleccionada no válida.");
                cargarAreasEnModelo(model);
                return "ofertas/formAgregar";
            }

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
    public String mostrarModificar(@PathVariable("id") Integer id, Model model, Principal principal) {
        Oferta oferta = servicioOfertas.obtener(id);
        Cliente cliente = servicioClientes.obtenerPorUsuario(principal.getName());
        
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
    public String procesarModificar(@ModelAttribute @Valid Oferta oferta, BindingResult result, Model model, Principal principal) {
        if (result.hasErrors()) {
            cargarAreasEnModelo(model);
            return "ofertas/formModificar";
        }
            
        try {
            Cliente cliente = servicioClientes.obtenerPorUsuario(principal.getName());
            Oferta existente = servicioOfertas.obtener(oferta.getId());

            if (existente == null || cliente == null || !existente.getCliente().getUsuario().equals(principal.getName())) {
                throw new ExcepcionBIOSWork("Acceso Denegado. No tiene permisos para modificar esta oferta.");
            }
            
            Area area = servicioAreas.obtener(oferta.getArea().getNombre());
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
    public String eliminar(@PathVariable("id") Integer id, Principal principal, Model model) {
        try {
            Oferta oferta = servicioOfertas.obtener(id);
            Cliente cliente = servicioClientes.obtenerPorUsuario(principal.getName());

            if (oferta == null || cliente == null || !oferta.getCliente().getNombre().equals(cliente.getNombre())) {
                throw new ExcepcionBIOSWork("No tiene permisos para eliminar esta oferta.");
            }

            servicioOfertas.eliminar(id);
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", e.getMessage());
        }
        return "redirect:/ofertas";
    }
@GetMapping({"", "/", "/listar", "/listaOfertas"})
public String listarOfertas(@RequestParam(required = false) String nombre, Model model, Principal principal) {
    try {
        Cliente cliente = servicioClientes.obtenerPorUsuario(principal.getName());
        List<Oferta> listaOfertas = new ArrayList<>();

        if (cliente != null) {
            if (nombre != null && !nombre.isEmpty()) {
                listaOfertas = servicioOfertas.listarPorArea(nombre)
                                             .stream()
                                             .filter(oferta -> oferta.getCliente().equals(cliente))
                                             .toList();
                model.addAttribute("areaSeleccionada", nombre);
            } else {
                listaOfertas = servicioOfertas.listarPorCliente(principal.getName());
            }
        }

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

// NUEVO: LISTAR OFERTAS VIGENTES POR POSTULANTE
// ----------------------------------------------------------
/* @GetMapping("/vigentes")
public String mostrarVigentes(@RequestParam(required = false) String usuario,
                              @RequestParam(required = false) String soloNoPostuladas,
                              Model model) {
    try {
        boolean filtroSoloNoPostuladas = "true".equalsIgnoreCase(soloNoPostuladas);
        List<Oferta> ofertas = servicioOfertas.listarVigentesPorPostulante(usuario, filtroSoloNoPostuladas);

        model.addAttribute("ofertas", ofertas);
        model.addAttribute("usuario", usuario);
        model.addAttribute("soloNoPostuladas", filtroSoloNoPostuladas);
    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
    }
    return "ofertas/vigentes";
} */

// NUEVO: LISTAR OFERTAS VIGENTES POR POSTULANTE
// ----------------------------------------------------------
@GetMapping("/vigentes")
public String mostrarVigentes(@RequestParam(required = false) String soloNoPostuladas,
                              Model model, 
                              Principal principal) { // 👈 Añadimos Principal
    try {
        // Obtenemos el nombre de usuario logueado
        String usuarioLogueado = principal.getName(); 

        boolean filtroSoloNoPostuladas = "true".equalsIgnoreCase(soloNoPostuladas);
        
        // Pasamos el usuario logueado al servicio
        List<Oferta> ofertas = servicioOfertas.listarVigentesPorPostulante(usuarioLogueado, filtroSoloNoPostuladas);

        model.addAttribute("ofertas", ofertas);
        // model.addAttribute("usuario", usuarioLogueado); // Ya no es necesario enviarlo a la vista si usas Principal
        model.addAttribute("soloNoPostuladas", filtroSoloNoPostuladas);
        
        // Cargamos las áreas para el filtro si es necesario
        // cargarAreasEnModelo(model); 
        
    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
        model.addAttribute("ofertas", new ArrayList<Oferta>());
    }
    
    // Asegúrate de que esta vista sea la que tiene el listado de ofertas para Postulantes
    return "ofertas/vigentes"; 
}

// NUEVO: LISTAR POSTULANTES DE UNA OFERTA
// ----------------------------------------------------------
/* @GetMapping("/postulantes/{idOferta}")
public String mostrarPostulantes(@PathVariable Integer idOferta, Model model) {
    try {
        List<Postulacion> postulaciones = servicioOfertas.listarPostulacionesPorOferta(idOferta);
        model.addAttribute("postulaciones", postulaciones);
    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
    }
    return "ofertas/listaPostulantesOferta";
} */

// NUEVO: LISTAR POSTULANTES DE UNA OFERTA
// ----------------------------------------------------------
@GetMapping("/postulantes/{idOferta}")
public String mostrarPostulantes(@PathVariable Integer idOferta, Model model) {
    try {
        // Esto asume que servicioOfertas.listarPostulacionesPorOferta devuelve una List<Postulacion>
        List<Postulacion> postulaciones = servicioOfertas.listarPostulacionesPorOferta(idOferta); 
        
        model.addAttribute("postulaciones", postulaciones);
        model.addAttribute("idOferta", idOferta); // Útil para la navegación
    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
    }
    return "ofertas/listaPostulantesOferta"; // 👈 La plantilla que debe existir
}


}