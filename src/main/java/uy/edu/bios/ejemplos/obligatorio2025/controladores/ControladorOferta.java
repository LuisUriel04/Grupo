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
}

}









    

    
    




