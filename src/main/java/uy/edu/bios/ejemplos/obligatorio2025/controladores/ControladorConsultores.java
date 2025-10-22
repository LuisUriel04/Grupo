package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestMapping;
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



  @Autowired
private PasswordEncoder passwordEncoder;

   

     @GetMapping
    public String mostrarIndex(String criterio, Model model) {
        List<Consultor> consultor = serviciosConsultores.buscarPorUsuario(criterio);

        model.addAttribute("consultores", consultor);

        return "consultores/listaConsultores"; 
            
       
    
    }







@GetMapping("/agregar")
    public String mostrarAgregar(@ModelAttribute Consultor consultor, Model model){
        
        model.addAttribute("consultores", serviciosConsultores.Listar()); 
        return "consultores/formAgregar";
    }

   @PostMapping("/agregar")
public String procesarAgregar(@ModelAttribute @Valid Consultor consultor, BindingResult result, Model model){
    
    if (result.hasErrors()) {
        return "consultores/formAgregar";
    }
    
    try{
        
        String encodedPassword = passwordEncoder.encode(consultor.getPassword());
        consultor.setPassword(encodedPassword);  

        serviciosConsultores.agregar(consultor);  

        model.addAttribute("mensaje", "Consultor agregado correctamente: " + consultor.getUsuario());
    } catch(ExcepcionBIOSWork e){
        model.addAttribute("mensaje", "Error al agregar el consultor: " + e.getMessage());
        return "consultores/formAgregar"; 
    }
    
    return "redirect:/consultores"; 
}

    
    @GetMapping("/{usuario}")
    public String mostrarConsultor(@PathVariable("usuario") String usuario, Model model) throws ExcepcionBIOSWork { 

        Consultor consultor = serviciosConsultores.obtener(usuario);

        if(consultor != null){
            model.addAttribute("consultor", consultor);
        } else{
           
            model.addAttribute("mensaje", "Error, no se encontró un consultor con el usuario: " + usuario); // Corregido typo
        }

        return "consultores/detalles";
    }

    
    @GetMapping("/modificar")
    public String mostrarModificar(String usuario, Model model) throws ExcepcionBIOSWork { 
        Consultor consultor = serviciosConsultores.obtener(usuario);

        if(consultor != null){
            model.addAttribute("consultor", consultor);
        } else{
            model.addAttribute("mensaje", "Error, no se encontró un consultor con el usuario: " + usuario); // Corregido typo
        }

        return "consultores/formModificar";
    }

    @PostMapping("/modificar")
    public String procesarModificar(@ModelAttribute @Valid Consultor consultor,BindingResult result, Model model){

        if(result.hasErrors()){
            return "consultores/formModificar";
        }

        try{
            serviciosConsultores.modificar(consultor);

            model.addAttribute("mensaje", "Se modificó al consultor correctamente");
        }catch(ExcepcionBIOSWork e){

            model.addAttribute("mensaje", "Error, no se pudo modificar al consultor: " + e.getMessage());
            return "consultores/formModificar";
        }
        
        return "redirect:/consultores"; 
    }

    
    @GetMapping("/eliminar")
    public String mostrarEliminar(String usuario, Model model) throws ExcepcionBIOSWork {
        Consultor consultor = serviciosConsultores.obtener(usuario);

        if(consultor != null){
            model.addAttribute("consultor", consultor);
        } else {
            model.addAttribute("mensaje", "Error, no se encontró el consultor con el usuario: " + usuario);
        }

        return "consultores/formEliminar";
    }

    @PostMapping("/eliminar")
    public String procesarEliminar(String usuario, Model model){
        try{
            serviciosConsultores.eliminar(usuario);

            model.addAttribute("mensaje", "Se eliminó el consultor con éxito");
            
            return "redirect:/consultores"; 
        }catch(ExcepcionBIOSWork e){
            model.addAttribute("mensaje","Error, no se pudo eliminar al consultor: " + e.getMessage());
            
            return "consultores/formEliminar"; 
        }
    }

    /* @GetMapping 
    public String listarConsultores(Model model) {
       
        model.addAttribute("consultores", serviciosConsultores.Listar());
        return "consultores/listaConsultores"; 
    } */

// En ConsultorController.java

// Asegúrate de que tu Repositorio extienda JpaSpecificationExecutor
// public interface IConsultorRepository extends JpaRepository<Consultor, Long>, JpaSpecificationExecutor<Consultor> {}


/* @GetMapping
    public String listarConsultores(
        // 💡 Recibe el parámetro 'usuario' de la URL. Es opcional (required = false).
        @RequestParam(value = "usuario", required = false) String criterioBusqueda, 
        Model model) {
        
        List<Consultor> consultores;
        
        // El servicio debe manejar la lógica: si criterioBusqueda es nulo/vacío, lista todos.
        consultores = serviciosConsultores.buscarPorUsuario(criterioBusqueda);
        
        // Agrega la lista de consultores (filtrada o completa) al modelo
        model.addAttribute("consultores", consultores);
        
        // Retorna el nombre de la plantilla de listado
        return "consultores/listado"; 
    } */

   
}


