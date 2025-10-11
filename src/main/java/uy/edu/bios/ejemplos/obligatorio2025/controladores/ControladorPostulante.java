package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import jakarta.validation.Valid;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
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



    // Mostrar formulario de registro y carga de archivo
    @GetMapping("/agregar")
    public String mostrarFormulario(Model model) {
       
        model.addAttribute("postulante", new Postulante(null, null, null, null, null, null,false));


        // Mostrar archivos subidos en la carpeta de destino
        File carpetaDestino = new File("C:/ArchivosSubidos");
        String[] archivos = carpetaDestino.list();
        model.addAttribute("archivos", archivos);

        return "postulantes/agregarPostulante";
    }

    // Procesar el registro y carga del archivo
    @PostMapping("/agregar")
    public String procesarRegistro(@ModelAttribute @Valid Postulante postulante, 
                                   BindingResult result,
                                   @RequestParam("archivo") MultipartFile archivo,
                                   RedirectAttributes attributes, 
                                   Model model) {

        // Validación de datos del postulante
        if (result.hasErrors()) {
            return "postulantes/agregarPostulante";
        }

        // Validar el archivo (si existe)
        if (archivo.isEmpty()) {
            result.rejectValue("archivo", "file.required", "No se seleccionó ningún archivo.");
            return "postulantes/agregarPostulante";
        }

        // Procesar la carga del archivo si existe
        if (!archivo.isEmpty()) {
            File carpetaDestino = new File("C:/ArchivosSubidos");
            File archivoDestino = new File(carpetaDestino, archivo.getOriginalFilename());
            
            try {
                archivo.transferTo(archivoDestino);
                attributes.addFlashAttribute("mensaje", "Archivo subido correctamente!");
            } catch (Exception e) {
                attributes.addFlashAttribute("mensaje", "Error al subir el archivo.");
            }
        }

        // Procesar el registro del postulante
        try {
            servicioPostulantes.agregar(postulante);
            model.addAttribute("mensaje", "Postulante " + postulante.getUsuario() + " registrado correctamente.");
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "Error al registrar el postulante: " + e.getMessage());
             return "postulantes/agregarPostulante";
        }

        return "redirect:/postulantes/agregar";
    }

// 1. Mostrar el formulario con los datos actuales
@GetMapping("/perfil") // Usamos /perfil para la ruta de edición personal
public String mostrarFormularioModificacion(Model model) {
    // **NOTA:** Necesitas un mecanismo para obtener el usuario autenticado (e.g., Spring Security o una variable de sesión)
    String usuarioAutenticado = "usuario_logueado"; // <-- Reemplazar con el usuario real
    
    Postulante postulante = servicioPostulantes.buscarPorUsuario(usuarioAutenticado); 
    
    model.addAttribute("postulante", postulante);
    return "postulantes/modificarPostulante";
}

// 2. Procesar la actualización
@PostMapping("/modificar")
public String procesarModificacion(@ModelAttribute Postulante postulante, RedirectAttributes attributes) {
    try {
        // En el servicio, solo se deben actualizar los campos permitidos (evitando cambiar el 'usuario')
        servicioPostulantes.modificar(postulante); 
        attributes.addFlashAttribute("mensaje", "Perfil de " + postulante.getUsuario() + " actualizado correctamente.");
    } catch (Exception e) {
        attributes.addFlashAttribute("mensaje", "Error al actualizar el perfil: " + e.getMessage());
    }
    // Redirigir al formulario de perfil para que vean el resultado
    return "redirect:/postulantes/perfil"; 
}
// 1. (Opcional) Mostrar una página de confirmación antes de eliminar
@GetMapping("/eliminar")
public String mostrarConfirmacionEliminacion() {
    // Si no quieres una plantilla de confirmación, sáltate este paso.
    return "postulantes/confirmarEliminacion"; 
}

// 2. Ejecutar la eliminación
@PostMapping("/eliminar/confirmar")
public String eliminarCuenta(RedirectAttributes attributes) {
    // **NOTA:** Necesitas obtener el usuario que está realizando la acción.
    String usuarioAutenticado = "usuario_logueado"; // <-- Reemplazar con el usuario real
    
    try {
        // El servicio debe asegurar que se eliminen:
        // 1. Todas las Postulaciones asociadas a este Postulante.
        // 2. El registro del Postulante.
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