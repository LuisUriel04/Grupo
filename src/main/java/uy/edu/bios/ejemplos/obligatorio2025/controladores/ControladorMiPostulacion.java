package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioMiPostulacion;

@Controller
@RequestMapping("/mioferta")
public class ControladorMiPostulacion {

    @Autowired
    private IServicioMiPostulacion servicioMiOferta;

   @GetMapping
    public String mostrarIndex(Model model) {
        // La plantilla usará este nombre: 'ofertasSeleccionadas'
        model.addAttribute("ofertasSeleccionadas", servicioMiOferta.getPostulacionesSeleccionadas());
        return "mi-oferta/index";
    }
   
@PostMapping("/anadirOferta") 
public String agregarOferta(Integer id) {
    servicioMiOferta.anadirUnaOferta(id);
    return "redirect:/mioferta";
}

    @PostMapping("/quitarUnaOferta")
    public String quitarUnaOferta(Integer id) {
        servicioMiOferta.quitarUnaOferta(id);
        return "redirect:/mioferta";
    }

    @PostMapping("/vaciar")
    public String vaciarOferta() {
        servicioMiOferta.vaciarOferta();
        return "redirect:/mioferta";
    }

    
     @PostMapping("/postular")
public String realizar(Principal principal, Model model, RedirectAttributes attributes) {
    try {
        if (principal == null || principal instanceof AnonymousAuthenticationToken) {
            throw new ExcepcionBIOSWork("Ingresá a tu cuenta para postularte");
        }

        servicioMiOferta.postular(principal.getName());
        attributes.addFlashAttribute("mensaje", "Tu postulación fue realizada con éxito.");

        // CAMBIO CLAVE: Redirige a la página principal, que es segura.
        return "redirect:/";
    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
        
        // Si hay error, vuelve al carrito, asegurando que el modelo tenga la lista
        model.addAttribute("ofertasSeleccionadas", servicioMiOferta.getPostulacionesSeleccionadas()); 
        return "mi-oferta/index";
    }
}
    
    
    
    @GetMapping("/postuladas")
    public String mostrarOfertasPostuladas(Model model) {
       
        String nombreUsuario = SecurityContextHolder.getContext().getAuthentication().getName();

       
        model.addAttribute("ofertasPostuladas", servicioMiOferta.getOfertasPostuladas(nombreUsuario)); 
        
        return "mi-oferta/index"; 
    }

   
   
   
    }

