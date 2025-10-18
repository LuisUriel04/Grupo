package uy.edu.bios.ejemplos.obligatorio2025.controladores;



import java.io.File;
import java.io.IOException;
import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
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
    
    model.addAttribute("postulante", new Postulante()); 
    
   
    
    File carpetaDestino = new File("C:/ArchivosSubidos");
    String[] archivos = carpetaDestino.list();
    model.addAttribute("archivos", archivos);
    return "postulantes/agregarPostulante";
}







@PostMapping("/agregar")
public String procesarRegistro(
        @ModelAttribute @Valid Postulante postulante,
        BindingResult result,
        MultipartFile archivo,
        Model model,
        RedirectAttributes attributes) {

    // Recargar archivos ya existentes (sin crear carpeta)
    File carpetaDestino = new File("C:/ArchivosSubidos");
    String[] archivos = carpetaDestino.exists() ? carpetaDestino.list() : new String[0];
    model.addAttribute("archivos", archivos);

    if (result.hasErrors()) {
        model.addAttribute("postulante", postulante);
        return "postulantes/agregarPostulante";
    }

    try {
        if (postulante.getRepetirPass() == null || !postulante.getRepetirPass().equals(postulante.getPassword())) {
            throw new ExcepcionBIOSWork("Las contraseñas ingresadas no coinciden.");
        }

        postulante.setPassword(passwordEncoder.encode(postulante.getPassword()));

        String mensajeArchivo = "";

        if (archivo != null && !archivo.isEmpty()) {
            if (carpetaDestino.exists()) {
                File archivoDestino = new File(carpetaDestino, archivo.getOriginalFilename());
                archivo.transferTo(archivoDestino);
              
              postulante.setTieneArchivo(true);
                
              mensajeArchivo = " y archivo subido.";
           
            } else {
              
                mensajeArchivo = " (no se encontró la carpeta para guardar el archivo).";
            }
        } else {
           
            mensajeArchivo = " (sin CV adjunto).";
        }

        servicioPostulantes.agregar(postulante);

        attributes.addFlashAttribute("mensaje",
                "Postulante " + postulante.getUsuario() + " registrado correctamente" + mensajeArchivo);

        return "redirect:/postulantes/agregar";

    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("postulante", postulante);
        model.addAttribute("error", "¡ERROR! " + e.getMessage());
        return "postulantes/agregarPostulante";

    } catch (MaxUploadSizeExceededException | IOException e) {
        attributes.addFlashAttribute("mensaje", "Postulante registrado. ¡ADVERTENCIA! No se pudo subir el archivo.");
        return "redirect:/postulantes/agregar";
    }
}


@GetMapping("/perfil") 
public String mostrarPerfil(Principal principal, Model model) {
    try {
        if (principal == null || principal instanceof AnonymousAuthenticationToken) {
         
            throw new ExcepcionBIOSWork("Debes ingresar a tu cuenta para poder ver tu información."); 
        }

      
        String ciUsuario = principal.getName();
        
        // 2. Obtener el postulante
        Postulante postulante = servicioPostulantes.obtener(ciUsuario);

        model.addAttribute("postulante", postulante);
        
        
        model.addAttribute("contrasenaFalsa", postulante.getPassword());

        return "postulantes/index"; // vista modificar y ver el postulantee
        
    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

        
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
public String mostrarEliminarCuenta() {
    return "postulantes/eliminarPostulante"; // la vista HTML para confirmar eliminación
}

@PostMapping("/eliminar")
public String procesarEliminarCuenta(HttpServletRequest request, Model model, RedirectAttributes attributes) {
    try {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication instanceof AnonymousAuthenticationToken) {
            throw new ExcepcionBIOSWork("Debes ingresar a tu cuenta para poder eliminarla.");
        }

        // Llamamos al servicio para eliminar al postulante por su nombre de usuario
        servicioPostulantes.eliminar(authentication.getName());

        // Cerramos sesión
        new SecurityContextLogoutHandler().logout(request, null, null);
        SecurityContextHolder.getContext().setAuthentication(null);

        attributes.addFlashAttribute("mensaje", "Cuenta eliminada con éxito.");
        return "redirect:/"; // redirige al home
    } catch (ExcepcionBIOSWork e) {
        model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
        return "postulantes/eliminarPostulante";
    }
}

  }
  
  
  
  
  
  
  
  
  
  
  
  
  