package uy.edu.bios.ejemplos.obligatorio2025.controladores;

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
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioAreas;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioOfertas;



 @Controller
@RequestMapping("/ofertas")
public class ControladorOferta {

    @Autowired
    private IServicioOfertas servicioOfertas;

    
    @Autowired
    private IServicioAreas servicioAreas; 

    
    private void cargarAreasEnModelo(Model model) {
        
        model.addAttribute("areasDisponibles", servicioAreas.listar()); 
    }

    @GetMapping("/detalle/{id}")
public String detalleOferta(@PathVariable("id") Integer id, Model model) {
    Oferta oferta = servicioOfertas.obtener(id);
    if (oferta == null) {
        model.addAttribute("error", "No se encontró la oferta seleccionada.");
        return "redirect:/ofertas/listaOfertasPostulante";
    }
    model.addAttribute("oferta", oferta);
    return "ofertas/detalle";
}


    @GetMapping("/agregar")
    public String mostrarAgregar(@ModelAttribute Oferta oferta, Model model){
        
        cargarAreasEnModelo(model); 
        return "ofertas/formAgregar";
    }

    @PostMapping("/agregar")
    public String procesarAgregar(@ModelAttribute @Valid Oferta oferta, BindingResult result, Model model){
        if (result.hasErrors()) {
            
            cargarAreasEnModelo(model);
            return "ofertas/formAgregar";
        }
        
        try{
          
            servicioOfertas.agregar(oferta);
            model.addAttribute("mensaje", "Oferta agregada correctamente: " + oferta.getTitulo());
        } catch(ExcepcionBIOSWork e){
            model.addAttribute("mensaje", "Error al agregar la oferta: " + e.getMessage());
            
            cargarAreasEnModelo(model);
            return "ofertas/formAgregar";
        }
        return "redirect:/ofertas";
    }

    @GetMapping("/modificar/{id}")
    public String mostrarModificar(@PathVariable("id") Integer id, Model model){
        Oferta oferta = servicioOfertas.obtener(id);
        if(oferta == null){
            model.addAttribute("mensaje", "Error, no se encontró la oferta con el ID: " + id);
            return "redirect:/ofertas";
        }
        model.addAttribute("oferta", oferta);
        
        cargarAreasEnModelo(model);
        return "ofertas/formModificar";
    }

    @PostMapping("/modificar")
    public String procesarModificar(@ModelAttribute @Valid Oferta oferta, BindingResult result, Model model){
        if(result.hasErrors()) {
           
            cargarAreasEnModelo(model);
            return "ofertas/formModificar";
        }
        
        try{
            servicioOfertas.modificar(oferta);
            model.addAttribute("mensaje", "La Oferta ID " + oferta.getId() + " fue modificada correctamente.");
        }catch(ExcepcionBIOSWork e){
            model.addAttribute("mensaje", "Error, no se pudo modificar la oferta: " + e.getMessage());
            
            cargarAreasEnModelo(model);
            return "ofertas/formModificar";
        }
        return "redirect:/ofertas";
   
    }



@GetMapping({"", "/", "/listar", "/listaOfertas"})
public String listarOfertas(Model model){
   
    try {
        List<Oferta> listaOfertas = servicioOfertas.Listar();
        model.addAttribute("ofertas", listaOfertas);
        return "ofertas/listaOfertas"; 
    } catch (Exception e) {
        
        model.addAttribute("mensaje", "Error al cargar las ofertas: " + e.getMessage());
        model.addAttribute("ofertas", new ArrayList<Oferta>());
        return "ofertas/listaOfertas";
    }
}





}