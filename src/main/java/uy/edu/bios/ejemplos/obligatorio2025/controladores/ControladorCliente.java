package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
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
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Consultor;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioClientes;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServiciosConsultores;


@Controller
@RequestMapping("/clientes")
public class ControladorCliente {

    @Autowired
    private IServicioClientes servicioClientes;


     @Autowired
    private IServiciosConsultores servicioConsultores;
    
 


     @GetMapping
    public String mostrarIndex(String criterio, Model model) {
        List<Cliente> clientes = servicioClientes.buscar(criterio);

        model.addAttribute("clientes", clientes);

        return "clientes/indexCliente";
            
       
    
    }

    @Autowired
private PasswordEncoder passwordEncoder;

@GetMapping("/agregar")
public String mostrarFormulario(Model model) {
    model.addAttribute("cliente", new Cliente());
    return "clientes/agregarCliente";
}

@PostMapping("/agregar")
public String procesarFormulario(
        @ModelAttribute @Valid Cliente cliente,
        BindingResult result,
        Model model,
        RedirectAttributes redirectAttributes) {

    if (result.hasErrors()) {
        return "clientes/agregarCliente";
    }

    try {
        String nombreUsuarioConsultor = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        Consultor consultor = servicioConsultores.obtener(nombreUsuarioConsultor);

        if (consultor == null) {
            throw new ExcepcionBIOSWork("Error de seguridad: Usuario logueado no encontrado como Consultor.");
        }

        
        cliente.setPassword(passwordEncoder.encode(cliente.getPassword()));// encripta pass

        cliente.setConsultor(consultor);

        servicioClientes.agregar(cliente);

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Cliente agregado correctamente: " + cliente.getNombre()
        );

        return "redirect:/clientes/agregar";

    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "Error al agregar cliente: " + e.getMessage());
        return "clientes/agregarCliente";
    }

    }
    
    
   
 

@GetMapping("/detalle/{usuario}")
public String detalleCliente(@PathVariable("usuario") String usuario, Model model) {
       
      Cliente cliente= servicioClientes.buscarPorNombre(usuario);

        if (cliente != null) {
            model.addAttribute("cliente", cliente);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró el cliente con el usuario" + usuario + ".");
        }

        return "clientes/detalleCliente"; 
}

@GetMapping("/modificar")
public String mostrarFormularioEditar(@RequestParam("usuario") String usuario, Model model) {
   
    Cliente cliente = servicioClientes.buscarPorNombre(usuario);
    
    if (cliente == null) {
       
        model.addAttribute("mensaje", "Cliente no encontrado");
        
        return "redirect:/indexCliente";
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

    
     @GetMapping("/eliminar")
    public String eliminarCliente( String usuario, Model model) {
        try {
            servicioClientes.eliminar(usuario);
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "Error al eliminar cliente: " + e.getMessage());
        }
        return "redirect:/detalleCliente";
    } 

@PostMapping("/eliminar")
public String procesarEliminar(@RequestParam("usuario") String usuario,
                               Model model,
                               RedirectAttributes attributes) {
    try {
        servicioClientes.eliminar(usuario);
        attributes.addFlashAttribute("mensaje", "Cliente eliminado con éxito.");
        return "redirect:/clientes";
    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "¡ERROR!!!! " + e.getMessage());
        return "clientes/eliminarCliente";
    }
}




}