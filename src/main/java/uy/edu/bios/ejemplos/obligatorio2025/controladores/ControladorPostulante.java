package uy.edu.bios.ejemplos.obligatorio2025.controladores;



import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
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
    // Mostrar archivos subidos en la carpeta de destino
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
    
    if (result.hasErrors()) {
       
        model.addAttribute("postulante", postulante);
       
        
        File carpetaDestino = new File("C:/ArchivosSubidos");
        String[] archivos = carpetaDestino.list();
        model.addAttribute("archivos", archivos);
       
        return "postulantes/agregarPostulante";
    }
    
    if (archivo == null || archivo.isEmpty()) {
        // Re-agregar el postulante al modelo
        model.addAttribute("postulante", postulante);
        model.addAttribute("error", "No se seleccionó ningún archivo (CV).");
       
        
        File carpetaDestino = new File("C:/ArchivosSubidos");
        String[] archivos = carpetaDestino.list();
        model.addAttribute("archivos", archivos);
       
        return "postulantes/agregarPostulante";
    }
   
    
    try {
        
        File carpetaDestino = new File("C:/ArchivosSubidos");
        if (!carpetaDestino.exists()) {
            carpetaDestino.mkdirs();
        }
        File archivoDestino = new File(carpetaDestino, archivo.getOriginalFilename());
        archivo.transferTo(archivoDestino);
        
       
        postulante.setPassword(passwordEncoder.encode(postulante.getPassword())); //ENCRIPTA LA CONTRASEÑA
       
        
        servicioPostulantes.agregar(postulante);
       
        attributes.addFlashAttribute("mensaje", "Postulante " + postulante.getUsuario() + " registrado correctamente y archivo subido.");
       
    } catch (ExcepcionBIOSWork e) {
        
        model.addAttribute("postulante", postulante);
        model.addAttribute("error", "Error al registrar el postulante: " + e.getMessage());
       
        
        File carpetaDestino = new File("C:/ArchivosSubidos");
        String[] archivos = carpetaDestino.list();
        model.addAttribute("archivos", archivos);
       
        return "postulantes/agregarPostulante";
       
    } catch (Exception e) {
        
        model.addAttribute("postulante", postulante);
        model.addAttribute("error", "Error al subir el archivo: " + e.getMessage());
       
        
        File carpetaDestino = new File("C:/ArchivosSubidos");
        String[] archivos = carpetaDestino.list();
        model.addAttribute("archivos", archivos);
       
        return "postulantes/agregarPostulante";
    }
   
    return "redirect:/postulantes/agregar";
}



 
// 1. Mostrar el formulario con los datos actuales
/* @GetMapping("/perfil") // Usamos /perfil para la ruta de edición personal
public String mostrarFormularioModificacion(Model model) {
    // **NOTA:** Necesitas un mecanismo para obtener el usuario autenticado (e.g., Spring Security o una variable de sesión)
    String usuarioAutenticado = "usuario_logueado"; // <-- Reemplazar con el usuario real
    
    Postulante postulante = servicioPostulantes.obtener(usuarioAutenticado); 
    
    model.addAttribute("postulante", postulante);
    return "postulantes/modificarPostulante";
} */


@PostMapping("/modificar")
public String procesarModificacion(@ModelAttribute Postulante postulante, RedirectAttributes attributes) {
    try {
       
        servicioPostulantes.modificar(postulante); 
        attributes.addFlashAttribute("mensaje", "Perfil de " + postulante.getUsuario() + " actualizado correctamente.");
    } catch (Exception e) {
        attributes.addFlashAttribute("mensaje", "Error al actualizar el perfil: " + e.getMessage());
    }
    
    return "redirect:/postulantes/perfil"; 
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