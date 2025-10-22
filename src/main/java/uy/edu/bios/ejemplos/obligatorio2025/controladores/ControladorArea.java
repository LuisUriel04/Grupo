package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Area;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Consultor;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioAreas;

@Controller
@RequestMapping("/areas")
public class ControladorArea {

    @Autowired
    private IServicioAreas servicioAreas;

    /* 
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("areas", servicioAreas.listar());
        return "areas/listaAreas";
    } */

    @GetMapping
    public String mostrarIndex(String criterio, Model model) {
        List<Area> area = servicioAreas.buscarPorNombre(criterio);

        model.addAttribute("areas",area);

        return "areas/listaAreas";
            
       
    
    }




    @GetMapping("/agregar")
    public String mostrarAgregar(@ModelAttribute Area area, Model model) {
        model.addAttribute("areas", servicioAreas.listar());
        return "areas/agregarAreas";
    }

    
    @PostMapping("/agregar")
    public String procesarAgregar(@ModelAttribute @Valid Area area, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "areas/agregarAreas";
        }
        try {
            servicioAreas.agregar(area);
            model.addAttribute("mensaje", "Area agregada correctamente: " + area.getNombre());
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "Error al agregar el area: " + e.getMessage());
            return "areas/agregarAreas";
        }
        return "areas/agregarAreas";
    }

    
    @GetMapping("/ver/{id}")
    public String mostrarArea(@PathVariable("id") Long id, Model model) {
        Area area = servicioAreas.obtenerPorId(id);
        if (area != null) {
            model.addAttribute("area", area);
        } else {
            model.addAttribute("mensaje", "Error, no se encontró un area con el id: " + id);
        }
        return "areas/detalles";
    }

  @GetMapping("/modificar/{id}")
public String mostrarModificar(@PathVariable Long id, Model model) throws ExcepcionBIOSWork {
    Area area = servicioAreas.obtenerPorId(id);

    if (area == null) {
        model.addAttribute("mensaje", "Error, no se encontró el area con el Id: " + id);
        return "redirect:/areas";
    }

    model.addAttribute("area", area);
    return "areas/modificarArea";
}




    @PostMapping("/modificar")
public String procesarModificar(@ModelAttribute @Valid Area area, BindingResult result, Model model){
    if(result.hasErrors()){
        return "areas/modificarArea";
    }

    try{
        servicioAreas.modificar(area);
        model.addAttribute("mensaje", "Se modificó el Area correctamente");
    } catch(ExcepcionBIOSWork e){
        model.addAttribute("mensaje", "Error, no se pudo modificar el Area: " + e.getMessage());
        return "areas/modificarArea";
    }

    return "redirect:/areas"; 
}


    @GetMapping("/eliminar")
    public String mostrarEliminar(Long id, Model model) {
        Area area = servicioAreas.obtenerPorId(id);
        if (area != null) {
            model.addAttribute("area", area);
        } else {
            model.addAttribute("mensaje", "Error, no se encontró el área con ID: " + id);
        }
        return "areas/eliminarArea";
    }

    
    @PostMapping("/eliminar")
public String procesarEliminar(Long id, Model model, RedirectAttributes attributes) {
    try {
        servicioAreas.eliminar(id);
        
        attributes.addFlashAttribute("mensaje", "Se eliminó el área con éxito.");
        return "redirect:/areas";
    } catch (ExcepcionBIOSWork e) {
        
        model.addAttribute("mensaje", "Error al eliminar el área: " + e.getMessage());
        return "areas/eliminarArea";
    }
}
}
   

    
    

