package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioAreas;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioOfertas;

@Controller
@RequestMapping("/")
public class ControladorInicio {

    @Autowired
    private IServicioOfertas servicioOfertas; 
    
    @Autowired 
    private IServicioAreas servicioAreas; 

    @GetMapping
    public String mostrarInicio(@RequestParam(required = false) String nombre, Model model) {
        
        List<Oferta> ofertasDisponibles;
        
        
        if (nombre != null && !nombre.isEmpty() && !nombre.equals("0")) { 
            
            
            ofertasDisponibles = servicioOfertas.listarPorArea(nombre); 
            
        } else {
           
            ofertasDisponibles = servicioOfertas.listar();
        }

        
        model.addAttribute("ofertas", ofertasDisponibles);
        
        
        model.addAttribute("areasDisponibles", servicioAreas.listar()); 
        
        
        model.addAttribute("areaSeleccionada", nombre != null ? nombre : "0"); 
        
     
        return "inicio/index";
    }
}

