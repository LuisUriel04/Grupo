package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Area;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioAreas;

@Controller
@RequestMapping("/areas")
public class ControladorArea {

    @Autowired
    private IServicioAreas servicioAreas;

    // LISTA (GET /areas)
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("areas", servicioAreas.listar());
        return "areas/listaAreas";
    }

    // AGREGAR (GET /areas/agregar)
    @GetMapping("/agregar")
    public String mostrarAgregar(@ModelAttribute Area area, Model model) {
        model.addAttribute("areas", servicioAreas.listar());
        return "areas/agregarAreas";
    }

    // AGREGAR (POST /areas/agregar)
    @PostMapping("/agregar")
    public String procesarAgregar(@ModelAttribute @Valid Area area, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "areas/agregarAreas";
        }
        try {
            servicioAreas.agregar(area);
            model.addAttribute("mensaje", "Área agregada correctamente: " + area.getNombre());
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "Error al agregar el área: " + e.getMessage());
            return "areas/agregarArea";
        }
        return "areas/agregarArea";
    }

    // DETALLE (GET /areas/{nombre})
    @GetMapping("/{nombre}")
    public String mostrarArea(@PathVariable("nombre") String nombre, Model model) {
        Area area = servicioAreas.obtener(nombre);
        if (area != null) {
            model.addAttribute("area", area);
        } else {
            model.addAttribute("mensaje", "Error, no se encontró un área con el nombre: " + nombre);
        }
        return "areas/detalles";
    }

    // MODIFICAR (GET /areas/modificar?nombre=...)
    @GetMapping("/modificar")
    public String mostrarModificar(@RequestParam("nombre") String nombre, Model model) {
        Area area = servicioAreas.obtener(nombre);
        if (area != null) {
            model.addAttribute("area", area);
        } else {
            model.addAttribute("mensaje", "Error, no se encontró un área con el nombre: " + nombre);
        }
        return "areas/modificarArea";
    }

    // MODIFICAR (POST /areas/modificar)
    @PostMapping("/modificar")
    public String procesarModificar(@ModelAttribute @Valid Area area, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "areas/modificarArea";
        }
        try {
            servicioAreas.modificar(area);
            model.addAttribute("mensaje", "Se modificó el área correctamente.");
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "Error, no se pudo modificar el área: " + e.getMessage());
            return "areas/modificarArea";
        }
        return "areas/modificarArea";
    }

    // ELIMINAR (GET /areas/eliminar?nombre=...)
    @GetMapping("/eliminar")
    public String mostrarEliminar(@RequestParam("nombre") String nombre, Model model) {
        Area area = servicioAreas.obtener(nombre);
        if (area != null) {
            model.addAttribute("area", area);
        } else {
            model.addAttribute("mensaje", "Error, no se encontró el área con el nombre: " + nombre);
        }
        return "areas/eliminarArea";
    }

    // ELIMINAR (POST /areas/eliminar)
    @PostMapping("/eliminar")
    public String procesarEliminar(@RequestParam("nombre") String nombre, Model model) {
        try {
            servicioAreas.eliminar(nombre);
            model.addAttribute("mensaje", "Se eliminó el área con éxito.");
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "Error, no se pudo eliminar el área: " + e.getMessage());
        }
        return "areas/eliminarArea";
    }
}

