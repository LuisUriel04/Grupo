package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import jakarta.validation.Valid;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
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

    @Autowired
    private IServicioPostulantes servicioPostulantes;

    // Mostrar formulario de registro y carga de archivo
    @GetMapping("/registro")
    public String mostrarFormulario(Model model) {
       
        model.addAttribute("postulante", new Postulante(null, null, null, null, null, null));


        // Mostrar archivos subidos en la carpeta de destino
        File carpetaDestino = new File("C:/ArchivosSubidos");
        String[] archivos = carpetaDestino.list();
        model.addAttribute("archivos", archivos);

        return "postulantes/agregarPostulante";
    }

    // Procesar el registro y carga del archivo
    @PostMapping("/registro")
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
            return "postulantes/formRegistro";
        }

        return "postulantes/resultadoRegistro";
    }
}