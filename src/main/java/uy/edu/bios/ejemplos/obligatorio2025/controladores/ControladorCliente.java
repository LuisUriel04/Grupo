package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioClientes;


@Controller
@RequestMapping("/clientes")
public class ControladorCliente {

    @Autowired
    private IServicioClientes servicioClientes;


     
    
     @GetMapping
    public String mostrarIndex(String criterio, Model model) {
        List<Cliente> clientes = servicioClientes.buscar(criterio);

        model.addAttribute("clientes", clientes);

        return "clientes/indexCliente";
            
        //return "clientes/testCliente";
    
    }

    
    
    
    
    
    @GetMapping("/agregar")
    public String mostrarFormulario(Model model) {
      
       
        model.addAttribute("cliente", new Cliente());
        
        return "clientes/agregarCliente";
    }

 @PostMapping("/agregar")
public String procesarFormulario( @ModelAttribute @Valid Cliente cliente, 
    BindingResult result, 
    Model model,
    RedirectAttributes redirectAttributes) {  
   
    
    if (result.hasErrors()) {
        return "clientes/agregarCliente";
    }

    try {
        servicioClientes.agregar(cliente); 
        
        // Uso de RedirectAttributes para pasar el mensaje después de la redirección
        redirectAttributes.addFlashAttribute(
            "mensaje", 
            "Cliente agregado correctamente: " + cliente.getNombre()
        );
        
        // Redirección al GET para implementar el patrón PRG
        return "redirect:/clientes/agregar"; 
    
    } catch (ExcepcionBIOSWork e) {
        
        // Si hay un error de negocio, se queda en la vista y se añade al Model
        model.addAttribute("mensaje", "Error al agregar cliente: " + e.getMessage());
        
        return "clientes/agregarCliente"; 
    }
}

@GetMapping("/detalle/{rut}")
public String detalleCliente(@PathVariable("rut") Long rut, Model model) {
       
      Cliente cliente= servicioClientes.buscar(rut);

        if (cliente != null) {
            model.addAttribute("cliente", cliente);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró el cliente con el rut" + rut + ".");
        }

        return "clientes/detalleCliente"; 
}

@GetMapping("/modificar")
public String mostrarFormularioEditar(@RequestParam("rut") Long rut, Model model) {
   
    Cliente cliente = servicioClientes.buscar(rut);
    
    if (cliente == null) {
       
        model.addAttribute("mensaje", "Cliente no encontrado");
        
        return "redirect:/clientes";
    }
    model.addAttribute("cliente", cliente);
    
    return "clientes/modificarCliente";
}

@PostMapping("/modificar")
    public String procesarFormularioEditar(@ModelAttribute @Valid Cliente cliente, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "clientes/modificarCliente";
        }

        try {
            servicioClientes.modificar(cliente);
            return "redirect:/clientes";
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "Error al modificar cliente: " + e.getMessage());
            return "clientes/modificarCliente";
        }
    }

    // ELIMINAR CLIENTE
    @GetMapping("/eliminar")
    public String eliminarCliente(@RequestParam("rut") Long rut, Model model) {
        try {
            servicioClientes.eliminar(rut);
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "Error al eliminar cliente: " + e.getMessage());
        }
        return "redirect:/clientes";
    }
}