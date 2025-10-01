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

    // Mostrar formulario de alta de cliente
    @GetMapping("/agregar")
    public String mostrarFormulario(Model model) {
      
        model.addAttribute("cliente", new Cliente("", "", 0L, "", ""));

        return "clientes/formCliente"; // templates/clientes/formCliente.html
    }

  @PostMapping("/agregar")
public String procesarFormulario( @ModelAttribute @Valid Cliente cliente, BindingResult result, Model model) {
    
    if (result.hasErrors()) {
        // Si Hay errores de validación → volvemos al formulario
        return "clientes/formCliente";
    }

    try {
        servicioClientes.agregar(cliente); // llamo al servicio que lanza ExcepcionBIOSWork
        model.addAttribute("mensaje", "Cliente agregado correctamente: " + cliente.getNombre());
    
    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "Error al agregar cliente: " + e.getMessage());
        return "clientes/formCliente"; // volvemos al formulario mostrando el error
    }

    return "clientes/resultadoCliente";
}
}

    
