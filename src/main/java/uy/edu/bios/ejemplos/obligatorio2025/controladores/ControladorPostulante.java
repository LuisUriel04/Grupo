package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulante;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioPostulantes;

@Controller
@RequestMapping("/postulantes")
public class ControladorPostulante {
    
    @Autowired
    private IServicioPostulantes servicioPostulantes;

    @GetMapping("/registro")
    public String mostrarFormulario(Model model){
        model.addAttribute("postulante", new Postulante(null, null, null, null, null, null));
        
        return "postulantes/formRegistro";
    }

    @PostMapping("/registro")
    public String procesarRegistro(@ModelAttribute @Valid Postulante postulante, BindingResult result, Model model){
        
        if (result.hasErrors()) {
            return "postulantes/formRegistro";
        }
        
        try{
            servicioPostulantes.agregar(postulante);
            model.addAttribute("mensaje", "Postulante " + postulante.getUsuario() + " registrado correctamente.");
        } catch(ExcepcionBIOSWork e){
            model.addAttribute("mensaje", "Error al registrar el postulante: " + e.getMessage());
            return "postulantes/formRegistro";
        }
        
        return "postulantes/resultadoRegistro"; 
    }
}