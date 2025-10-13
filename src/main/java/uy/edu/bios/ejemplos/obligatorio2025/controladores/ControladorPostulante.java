package uy.edu.bios.ejemplos.obligatorio2025.controladores;



import java.io.File;
import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;


import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulante;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioPostulantes;


 @Controller
@RequestMapping("/postulantes")
public class ControladorPostulante {

     
    
    @Value("${bwk.ruta-imagenes-clientes}") 
    private String rutaImagenesProductos;

    @Autowired
    private IServicioPostulantes servicioPostulantes;

    @GetMapping({"", "/"})
    public String irARegistro() {
        return "redirect:/postulantes/agregar"; 
    }

    
    @Autowired
private PasswordEncoder passwordEncoder;

@GetMapping("/agregar")
public String mostrarFormulario(Model model) {
    model.addAttribute("postulante", new Postulante(null, null, null, null, null, null, false));
    
    File carpetaDestino = new File("C:/ArchivosSubidos");
    String[] archivos = carpetaDestino.list();
    model.addAttribute("archivos", archivos);
    return "postulantes/agregarPostulante";
}
@PostMapping("/agregar")
public String procesarRegistro(
        @ModelAttribute @Valid Postulante postulante,
        BindingResult result,
        @RequestParam(value = "archivo", required = false) MultipartFile archivo,
        RedirectAttributes attributes,
        Model model) {
    
    // Función para recargar la lista de archivos, evitando repetirla
    Runnable recargarArchivos = () -> {
        File carpetaDestino = new File("C:/ArchivosSubidos");
        String[] archivos = carpetaDestino.list();
        model.addAttribute("archivos", archivos);
    };

    
    if (result.hasErrors()) {
        model.addAttribute("postulante", postulante);
        recargarArchivos.run();
        return "postulantes/agregarPostulante";
    }
    
    
    try {
        
        
        if (postulante.getRepetirPass() == null || !postulante.getRepetirPass().equals(postulante.getPassword())) {
             throw new ExcepcionBIOSWork("Las contraseñas ingresadas no coinciden.");
        }
        
        
        postulante.setPassword(passwordEncoder.encode(postulante.getPassword())); 
        
        String mensajeArchivo = "";
        
        
        if (archivo != null && !archivo.isEmpty()) {
            
            File carpetaDestino = new File("C:/ArchivosSubidos");
            if (!carpetaDestino.exists()) {
                carpetaDestino.mkdirs();
            }
            File archivoDestino = new File(carpetaDestino, archivo.getOriginalFilename());
            archivo.transferTo(archivoDestino);
            
            mensajeArchivo = " y archivo subido.";
        } else {
            mensajeArchivo = " (sin CV adjunto).";
        }
        
        
        servicioPostulantes.agregar(postulante);
        
        attributes.addFlashAttribute("mensaje", 
                "Postulante " + postulante.getUsuario() + " registrado correctamente" + mensajeArchivo);
        
    } catch (ExcepcionBIOSWork e) {
        // Manejo de errores de negocio (contraseñas, CI duplicada, etc.)
        model.addAttribute("postulante", postulante);
        model.addAttribute("error", "¡ERROR! " + e.getMessage()); // Mostrar el mensaje de error de la excepción
        
        
        
        recargarArchivos.run();
        
        return "postulantes/agregarPostulante";
        
    } catch (Exception e) {
        // Manejo de otros errores (I/O al subir archivo, etc.)
        model.addAttribute("postulante", postulante);
        model.addAttribute("error", "Error inesperado: " + e.getMessage());
        
        recargarArchivos.run();
        
        return "postulantes/agregarPostulante";
    }
    
    return "redirect:/postulantes/agregar";
}


@GetMapping("/perfil") 
public String mostrarPerfil(Principal principal, Model model) {
    try {
        if (principal == null || principal instanceof AnonymousAuthenticationToken) {
            // Utilizamos la excepción del proyecto para el control de negocio
            throw new ExcepcionBIOSWork("Debes ingresar a tu cuenta para poder ver tu información."); 
        }

        // 1. Obtener la CI/Usuario del logueado
        String ciUsuario = principal.getName();
        
        // 2. Obtener el postulante
        Postulante postulante = servicioPostulantes.obtener(ciUsuario);

        model.addAttribute("postulante", postulante);
        
        // 3. Crear la "Contraseña Falsa" (el valor encriptado original)
        // Esto permite que el formulario se envíe con un valor sin cambiar la password
        model.addAttribute("contrasenaFalsa", postulante.getPassword());

        return "postulantes/index"; // Vista para modificar y ver
        
    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

        // Si hay error (ej. Postulante no encontrado), mostramos el error en la vista
        return "postulantes/index"; 
    }
}


@PostMapping("/modificar")
public String procesarModificacion(
        Principal principal,
        @ModelAttribute @Valid Postulante postulanteModificado,
        BindingResult result,
        @RequestParam("contrasenaFalsa") String contrasenaFalsa, // Valor encriptado original de la BD
        Model model,
        RedirectAttributes attributes) {
    
   
    if (result.hasErrors()) {
        model.addAttribute("postulante", postulanteModificado);
        
        model.addAttribute("contrasenaFalsa", contrasenaFalsa); 
        return "postulantes/index";
    }

    try {
       
        if (principal == null || principal instanceof AnonymousAuthenticationToken) {
            throw new ExcepcionBIOSWork("Debes ingresar a tu cuenta para poder modificarla.");
        }

       
        postulanteModificado.setUsuario(principal.getName()); 
        
        
        if (postulanteModificado.getPassword() != null && !postulanteModificado.getPassword().isEmpty()) {
            if (postulanteModificado.getRepetirPass() == null || !postulanteModificado.getRepetirPass().equals(postulanteModificado.getPassword())) {
                
                model.addAttribute("contrasenaFalsa", contrasenaFalsa); 
                throw new ExcepcionBIOSWork("Las contraseñas no coinciden.");
            }
        }
        
        
        if (postulanteModificado.getPassword().equals(contrasenaFalsa)) { 
            
            
            postulanteModificado.setPassword(contrasenaFalsa);
            
        } else {
            
            postulanteModificado.setPassword(passwordEncoder.encode(postulanteModificado.getPassword()));
        }

        
        servicioPostulantes.modificar(postulanteModificado);

        attributes.addFlashAttribute("mensaje", "Perfil de " + postulanteModificado.getUsuario() + " actualizado correctamente.");

       
        return "redirect:/postulantes/perfil"; 
        
    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
        
       
        model.addAttribute("postulante", postulanteModificado);
        model.addAttribute("contrasenaFalsa", contrasenaFalsa);
        
        return "postulantes/index";
    }
}







@GetMapping("/eliminar")
public String mostrarConfirmacionEliminacion() {
    
    return "postulantes/confirmarEliminacion"; 
}


@PostMapping("/eliminar/confirmar")
public String eliminarCuenta(RedirectAttributes attributes) {
    
    String usuarioAutenticado = "usuario_logueado"; 
    
    try {
        
        servicioPostulantes.eliminar(usuarioAutenticado); 
        
        attributes.addFlashAttribute("mensaje", "Tu cuenta ha sido eliminada exitosamente.");
        
        // Cierra la sesión y redirige a la página principal o de login
        return "redirect:/login?logout"; 
    } catch (Exception e) {
        attributes.addFlashAttribute("error", "Error al eliminar la cuenta: " + e.getMessage());
        return "redirect:/postulantes/perfil"; 
    }
}

}