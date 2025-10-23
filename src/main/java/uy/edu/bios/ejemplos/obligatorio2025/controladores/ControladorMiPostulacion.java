package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import java.security.Principal;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioMiPostulacion;


@Controller
@RequestMapping("/mioferta")
public class ControladorMiPostulacion {

    @Autowired
    private IServicioMiPostulacion servicioMiOferta;

    
 
      @GetMapping
    public String mostrarIndex(Model model) {
       
        model.addAttribute("ofertasSeleccionadas", servicioMiOferta.getPostulacionesSeleccionadas());
        return "mi-oferta/index";
    }  
   
    
    

    @PostMapping("/anadirOferta") 
    public String agregarOferta(Integer id, RedirectAttributes redirectAttributes) {
        try {
            servicioMiOferta.anadirUnaOferta(id);
        } catch (ExcepcionBIOSWork e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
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

    @PostMapping("/postularCarrito") 
    public String realizar(Principal principal, Model model, RedirectAttributes attributes) {
        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBIOSWork("Ingresá a tu cuenta para postularte");
            }

            List<Oferta> ofertasSeleccionadas = servicioMiOferta.getPostulacionesSeleccionadas();
            if (ofertasSeleccionadas.isEmpty()) {
                throw new ExcepcionBIOSWork("No tienes ofertas seleccionadas para postular.");
            }

            servicioMiOferta.postular(principal.getName());

            attributes.addFlashAttribute("mensaje", "Tu postulación fue realizada con éxito.");
            return "redirect:/";
           //return "redirect:/ofertas/postulaciones";


        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "¡!ERROR!!!! " + e.getMessage());
            model.addAttribute("ofertasSeleccionadas", servicioMiOferta.getPostulacionesSeleccionadas());
            return "mi-oferta/index";
        }
    } 

    @PostMapping("/postularIndividual") 
    public String postularIndividual(
            @RequestParam("idOferta") Integer idOferta,
            Principal principal,
            RedirectAttributes attributes) {

        // 1. Verificar autenticación
        if (principal == null || principal instanceof AnonymousAuthenticationToken) {
            attributes.addFlashAttribute("error", "Debes iniciar sesión para postularte.");
            return "redirect:/ofertas/postulaciones"; // Volver al listado
        }

        try {
            String nombreUsuario = principal.getName();
            
            // 2. Ejecutar la postulación individual (debes tener este método en el servicio).
            servicioMiOferta.postularAunaOferta(nombreUsuario, idOferta); 

            attributes.addFlashAttribute("mensaje", "Te has postulado con éxito a la oferta.");
            
            // Redirigir de nuevo a la vista que muestra las ofertas vigentes
            return "redirect:/ofertas/postulaciones"; 

        } catch (ExcepcionBIOSWork e) {
            attributes.addFlashAttribute("error", "Error al postular: " + e.getMessage());
            return "redirect:/ofertas/postulaciones"; 
        } catch (Exception e) {
            attributes.addFlashAttribute("error", "Error interno al procesar la postulación: " + e.getMessage());
            return "redirect:/ofertas/postulaciones"; 
        }
    }



    @PostMapping("/cancelar") 
 
   public String cancelarPostulacion(
            @RequestParam("idOferta") Integer idOferta,
            RedirectAttributes attributes,
            Principal principal) {

        try {
            String nombreUsuario = principal.getName(); 
            servicioMiOferta.cancelarPostulacion(nombreUsuario, idOferta); 
            attributes.addFlashAttribute("mensaje", " Postulación cancelada.");
            return "redirect:/mioferta"; 

        } catch (Exception e) {
            attributes.addFlashAttribute("error", " Error al cancelar la postulación: " + e.getMessage());
            return "redirect:/mioferta"; 
        } 
    
}
       


}











