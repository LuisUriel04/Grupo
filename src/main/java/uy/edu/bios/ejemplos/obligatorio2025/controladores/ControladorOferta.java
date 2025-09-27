package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import java.util.List;

import jakarta.validation.Valid; // Nota: Usamos jakarta.validation.Valid (o javax.validation.Valid)
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioOfertas;

@Controller
@RequestMapping("/ofertas") // Mapeo base para todos los endpoints de ofertas
public class ControladorOferta {
    
    @Autowired
    private IServicioOfertas servicioOfertas;

    // --- AGREGAR (CREATE) ---

    @GetMapping("/agregar")
    public String mostrarAgregar(@ModelAttribute Oferta oferta, Model model){
        return "ofertas/formAgregar";
    }

    @PostMapping("/agregar")
    public String procesarAgregar(@ModelAttribute @Valid Oferta oferta, BindingResult result, Model model){
        
        if (result.hasErrors()) {
            return "ofertas/formAgregar";
        }
        try{
            servicioOfertas.agregar(oferta);
            model.addAttribute("mensaje", "Oferta agregada correctamente: " + oferta.getTitulo());
        } catch(ExcepcionBIOSWork e){
            model.addAttribute("mensaje", "Error al agregar la oferta: " + e.getMessage());
            return "ofertas/formAgregar";
        }
        return "redirect:/ofertas/listar"; 
    }

   

    @GetMapping("/listar")
    public String listarOfertas(Model model){
        List<Oferta> listaOfertas = servicioOfertas.Listar();
        model.addAttribute("ofertas", listaOfertas);
        return "ofertas/listarOfertas";
    }

    @GetMapping("/{id}")
    public String obtenerOferta(@PathVariable("id") Integer id, Model model){

        Oferta oferta = servicioOfertas.obtener(id);

        if(oferta != null){
            model.addAttribute("oferta", oferta);
        } else{
            model.addAttribute("mensaje", "Error, no se encontró una oferta con el ID: " + id);
        }

        return "ofertas/detalles";
    }

    
    @GetMapping("/modificar/{id}")
    public String mostrarModificar(@PathVariable("id") Integer id, Model model){
        Oferta oferta = servicioOfertas.obtener(id);

        if(oferta != null){
            model.addAttribute("oferta", oferta); // Pre-carga el formulario con los datos
        } else{
            model.addAttribute("mensaje", "Error, no se encontró una oferta con el ID: " + id);
            return "redirect:/ofertas/listar"; // Redirige al listado si no existe
        }

        return "ofertas/formModificar";
    }

    @PostMapping("/modificar")
    public String procesarModificar(@ModelAttribute @Valid Oferta oferta, BindingResult result, Model model){

        if(result.hasErrors()){
            return "ofertas/formModificar";
        }

        try{
            servicioOfertas.modificar(oferta);
            model.addAttribute("mensaje", "La Oferta ID " + oferta.getId() + " fue modificada correctamente.");
        }catch(ExcepcionBIOSWork e){
            model.addAttribute("mensaje", "Error, no se pudo modificar la oferta: " + e.getMessage());
            return "ofertas/formModificar";
        }
        
        return "redirect:/ofertas/listar";
    }
    
    // --- ELIMINAR (DELETE) ---

    @GetMapping("/eliminar/{id}")
    public String mostrarEliminar(@PathVariable("id") Integer id, Model model){
        Oferta oferta = servicioOfertas.obtener(id);

        if(oferta != null){
            model.addAttribute("oferta", oferta); // Muestra los detalles antes de confirmar
        } else {
            model.addAttribute("mensaje", "Error, no se encontró la oferta con el ID: " + id);
            return "redirect:/ofertas/listar";
        }

        return "ofertas/formEliminar";
    }

    @PostMapping("/eliminar/{id}")
    public String procesarEliminar(@PathVariable("id") Integer id, Model model){
        try{
            servicioOfertas.eliminar(id);
            model.addAttribute("mensaje", "Se eliminó la oferta con ID: " + id + " con éxito.");
        }catch(ExcepcionBIOSWork e){
            model.addAttribute("mensaje", "Error, no se pudo eliminar la oferta: " + e.getMessage());
            return "ofertas/formEliminar"; // Vuelve a la página de confirmación con el error
        }

        return "ofertas/resultadoEliminar"; // O redirige al listado
    }
}