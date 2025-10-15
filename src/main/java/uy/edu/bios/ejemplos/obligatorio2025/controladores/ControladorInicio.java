package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioOfertas;

@Controller
@RequestMapping("/")
public class ControladorInicio {

    // 🔑 CLAVE: Inyectar el servicio para obtener la lista de ofertas
    @Autowired
    private IServicioOfertas servicioOfertas; 

    @GetMapping
    public String mostrarInicio(Model model) {
        
        try {
            
            List<Oferta> ofertasDisponibles = servicioOfertas.buscar("");
            
            
            model.addAttribute("ofertas", ofertasDisponibles);
            
           
            return "inicio/index"; 
            
        } catch (Exception e) {
            
            model.addAttribute("mensaje", "Error al cargar las ofertas: " + e.getMessage());
            model.addAttribute("ofertas", new java.util.ArrayList<Oferta>());
              return "inicio/index";
        }
    }

}


