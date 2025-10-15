package uy.edu.bios.ejemplos.obligatorio2025.controladores;


import java.security.Principal;
import java.time.LocalDate;
import java.util.ArrayList;


import java.util.List;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;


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
public class ControladorOferta {

    @Autowired
    private IServicioOfertas servicioOfertas;

    @Autowired
    private IServicioAreas servicioAreas;


    @Autowired
    private IServicioClientes servicioClientes;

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
            throw new ExcepcionBIOSWork("Área de trabajo seleccionada no válida.");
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
    
    // ControladorOferta.java

@PostMapping("/modificar")
public String procesarModificar(@ModelAttribute @Valid Oferta oferta, BindingResult result, Model model, Principal principal) {
    if (result.hasErrors()) {
        cargarAreasEnModelo(model);
        return "ofertas/formModificar";
    }
      
    
    Oferta ofertaOriginal = servicioOfertas.obtener(oferta.getId());

   
    if (ofertaOriginal != null) {
        oferta.setFechaPub(ofertaOriginal.getFechaPub());
        oferta.setCliente(ofertaOriginal.getCliente()); 
    } else {
       
        return "redirect:/ofertas"; 
    }



    try {
        Cliente cliente = servicioClientes.obtenerPorUsuario(principal.getName());
        Oferta existente = servicioOfertas.obtener(oferta.getId());


        
        if (existente == null || cliente == null || !existente.getCliente().getUsuario().equals(principal.getName())) {
            throw new ExcepcionBIOSWork("Acceso Denegado. No tiene permisos para modificar esta oferta.");
        }
        
        
        Area area = servicioAreas.obtener(oferta.getArea().getNombre());
        if (area == null) {
            throw new ExcepcionBIOSWork("Área de trabajo seleccionada no válida.");
        }

        
        oferta.setCliente(cliente);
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
                
                      listaOfertas = servicioOfertas.ListarPorArea(nombre)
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
=======
    // ----------------------------------------------------------
    // LISTAR TODAS LAS OFERTAS
    // ----------------------------------------------------------
@GetMapping
public String listar(Model model) {
    model.addAttribute("ofertas", servicioOfertas.listar());
    return "ofertas/listaOfertas"; // 👈 usa tu vista actual
>>>>>>> 03a910bcd582454fdc6c68f7e796591e5b602a68
}
    // ----------------------------------------------------------
    // MOSTRAR DETALLE DE UNA OFERTA
    // ----------------------------------------------------------
    @GetMapping("/{id}")
    public String mostrarDetalle(@PathVariable("id") Integer id, Model model) {
        Oferta oferta = servicioOfertas.obtener(id);

        if (oferta != null) {
            model.addAttribute("oferta", oferta);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró la oferta con el ID " + id + ".");
        }

        return "ofertas/detalle";
    }











    

    
    

    // ----------------------------------------------------------
    // MOSTRAR FORMULARIO DE AGREGAR
    // ----------------------------------------------------------
    @GetMapping("/agregar")
    public String mostrarAgregar(@ModelAttribute Oferta oferta, Model model) {
        model.addAttribute("areas", servicioAreas.listar());
        return "ofertas/agregar";
    }

    // ----------------------------------------------------------
    // PROCESAR AGREGAR
    // ----------------------------------------------------------
    @PostMapping("/agregar")
    public String procesarAgregar(@ModelAttribute @Valid Oferta oferta,
                                  BindingResult result,
                                  Model model,
                                  RedirectAttributes attributes) {
        model.addAttribute("areas", servicioAreas.listar());

        if (result.hasErrors()) {
            return "ofertas/agregar";
        }

        try {
            servicioOfertas.agregar(oferta);
            attributes.addFlashAttribute("mensaje", "Oferta agregada con éxito.");
            return "redirect:/ofertas";
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
            return "ofertas/agregar";
        }
    }


    // ----------------------------------------------------------
    // MOSTRAR FORMULARIO DE MODIFICAR
    // ----------------------------------------------------------
    @GetMapping("/modificar")
    public String mostrarModificar(Integer id, Model model) {
        model.addAttribute("areas", servicioAreas.listar());
        Oferta oferta = servicioOfertas.obtener(id);

<<<<<<< HEAD
=======
        if (oferta != null) {
            model.addAttribute("oferta", oferta);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró la oferta con el ID " + id + ".");
        }

        return "ofertas/modificar";
    }

    // ----------------------------------------------------------
    // PROCESAR MODIFICAR
    // ----------------------------------------------------------
    @PostMapping("/modificar")
    public String procesarModificar(@ModelAttribute @Valid Oferta oferta,
                                    BindingResult result,
                                    Model model,
                                    RedirectAttributes attributes) {
        model.addAttribute("areas", servicioAreas.listar());

        if (result.hasErrors()) {
            return "ofertas/modificar";
        }

        try {
            servicioOfertas.modificar(oferta);
            attributes.addFlashAttribute("mensaje", "Oferta modificada con éxito.");
            return "redirect:/ofertas";
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
            return "ofertas/modificar";
        }
    }


    // ----------------------------------------------------------
    // MOSTRAR CONFIRMACIÓN DE ELIMINAR
    // ----------------------------------------------------------
    @GetMapping("/eliminar")
    public String mostrarEliminar(Integer id, Model model) {
        Oferta oferta = servicioOfertas.obtener(id);

        if (oferta != null) {
            model.addAttribute("oferta", oferta);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró la oferta con el ID " + id + ".");
        }

        return "ofertas/eliminar";
    }

    // ----------------------------------------------------------
    // PROCESAR ELIMINAR
    // ----------------------------------------------------------
    @PostMapping("/eliminar")
    public String procesarEliminar(Integer id, Model model, RedirectAttributes attributes) {
        try {
            servicioOfertas.eliminar(id);
            attributes.addFlashAttribute("mensaje", "Oferta eliminada con éxito.");
            return "redirect:/ofertas";
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
            return "ofertas/eliminar";
        }
    }


    // ----------------------------------------------------------
    // NUEVO: LISTAR POSTULANTES DE UNA OFERTA
    // ----------------------------------------------------------
    @GetMapping("/postulantes/{idOferta}")
    public String mostrarPostulantes(@PathVariable Integer idOferta, Model model) {
        try {
            List<Postulacion> postulaciones = servicioOfertas.listarPostulacionesPorOferta(idOferta);
            model.addAttribute("postulaciones", postulaciones);
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
        }
        return "ofertas/postulantes";
    }


    // ----------------------------------------------------------
    // NUEVO: LISTAR OFERTAS VIGENTES POR POSTULANTE
    // ----------------------------------------------------------
    @GetMapping("/vigentes")
    public String mostrarVigentes(@RequestParam(required = false) String usuario,
                                  @RequestParam(defaultValue = "false") boolean soloNoPostuladas,
                                  Model model) {
        try {
            List<Oferta> ofertas = servicioOfertas.listarVigentesPorPostulante(usuario, soloNoPostuladas);
            model.addAttribute("ofertas", ofertas);
            model.addAttribute("usuario", usuario);
            model.addAttribute("soloNoPostuladas", soloNoPostuladas);
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
        }
        return "ofertas/vigentes";
    }

}
>>>>>>> 03a910bcd582454fdc6c68f7e796591e5b602a68
