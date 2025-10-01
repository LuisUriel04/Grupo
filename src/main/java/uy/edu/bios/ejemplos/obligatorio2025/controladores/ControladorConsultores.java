package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Consultor;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServiciosConsultores;

@Controller

@RequestMapping("/consultores")
public class ControladorConsultores {
    
    
    
    @Autowired
    private IServiciosConsultores serviciosConsultores;

    @GetMapping("/agregar")
    public String mostrarAgregar(@ModelAttribute Consultor consultor, Model model){
        model.addAttribute("consultores", serviciosConsultores.Listar());

        return "consultores/agregarConsultor";
    }

    @PostMapping("/agregar")
    public String procesarAgregar(@ModelAttribute @Valid Consultor consultor, BindingResult result, Model model){
        
        if (result.hasErrors()) {
            return "consultores/agregarConsultor";
        }
        try{
            serviciosConsultores.agregar(consultor);
            model.addAttribute("mensaje", "Consultor agregado correctamente: " + consultor.getUsuario());
        } catch(ExcepcionBIOSWork e){
            model.addAttribute("mensaje", "Error al agregar el consultor" + e.getMessage());
            return "consultores/agregarConsultor";
        }
        return "consultores/agregarConsultor";
    }

    @GetMapping("/{usuario}")
    public String mostrarConsultor(@PathVariable("usuario") String usuario, Model model){

        Consultor consultor = serviciosConsultores.obtener(usuario);

        if(consultor != null){
            model.addAttribute("consultor", consultor);
        } else{
            model.addAttribute("mensaje", "Error, no se encontro un consultyor con el usuario: " + usuario);
        }

        return "consultores/detalles";
    }

    @GetMapping("/modificar")
    public String mostrarModificar(String usuario, Model model){
        Consultor consultor = serviciosConsultores.obtener(usuario);

        if(consultor != null){
            model.addAttribute("consultor", consultor);
        } else{
            model.addAttribute("mensaje", "Error, no se encontro un consultyor con el usuario: " + usuario);
        }

        return "consultores/modificarConsultor";
    }

    @PostMapping("/modificar")
    public String procesarModificar(@ModelAttribute @Valid Consultor consultor,BindingResult result, Model model){

        if(result.hasErrors()){
            return "consultores/modificarConsultor";
        }

        try{
            serviciosConsultores.modificar(consultor);

            model.addAttribute("mensaje", "Se modifico al consultor correctamente");
        }catch(ExcepcionBIOSWork e){

            model.addAttribute("mensaje", "Error, no se pudo modificar al consultor: " + e.getMessage());
            return "consultores/modificarConsultor";
        }
        return "consultores/modificarConsultor";
    }

    @GetMapping("/eliminar")
    public String mostrarEliminar(String usuario, Model model){
        Consultor consultor = serviciosConsultores.obtener(usuario);

        if(consultor != null){
            model.addAttribute("consultor", consultor);
        } else {
            model.addAttribute("mensaje", "Error, no se encontro el consultor con el usuario: " + usuario);
        }

        return "consultores/eliminarConsultor";
    }

    @PostMapping("/eliminar")
    public String procesarEliminar(String usuario, Model model){
        try{
            serviciosConsultores.eliminar(usuario);

            model.addAttribute("mensaje", "Se elimino el consultor con exito");
        }catch(ExcepcionBIOSWork e){
            model.addAttribute("mensaje","Error, no se pudo eliminar al consultor: " + e.getMessage());
        }

        return "consultores/eliminarConsultor";
    }

@GetMapping 
public String listarConsultores(Model model) {
    model.addAttribute("consultores", serviciosConsultores.Listar());
    return "consultores/listaConsultores"; 
}


}
