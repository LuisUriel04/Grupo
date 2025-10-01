package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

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

    
    @GetMapping("/agregar")
    public String mostrarFormulario(Model model) {
      
       // model.addAttribute("cliente", new Cliente("", "", 0L, "", ""));
        model.addAttribute("cliente", new Cliente());
        return "clientes/agregarCliente";
    }

  @PostMapping("/agregar")
public String procesarFormulario( @ModelAttribute @Valid Cliente cliente, BindingResult result, Model model) {
    
    if (result.hasErrors()) {
        
        return "clientes/agregarCliente";
    }

    try {
        servicioClientes.agregar(cliente); 
        model.addAttribute("mensaje", "Cliente agregado correctamente: " + cliente.getNombre());
    
    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "Error al agregar cliente: " + e.getMessage());
        return "clientes/agregarCliente"; 
    }

    return "clientes/resultadoCliente";
}


@GetMapping 
public String listarClientes(Model model) {
   
    return "clientes/listadoCliente"; 
}


}


    
