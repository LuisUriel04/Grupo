package uy.edu.bios.ejemplos.obligatorio2025.controladores;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulacion;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioAreas;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.IServicioOfertas;

@Controller
@RequestMapping("/ofertas")
public class ControladorOferta {

    @Autowired
    private IServicioOfertas servicioOfertas;

    @Autowired
    private IServicioAreas servicioAreas;


    // ----------------------------------------------------------
    // LISTAR TODAS LAS OFERTAS
    // ----------------------------------------------------------
@GetMapping
public String listar(Model model) {
    model.addAttribute("ofertas", servicioOfertas.listar());
    return "ofertas/listaOfertas"; // 👈 usa tu vista actual
}
    // ----------------------------------------------------------
    // MOSTRAR DETALLE DE UNA OFERTA
    // ----------------------------------------------------------
    @GetMapping("/{id}")
    public String mostrarDetalle(@PathVariable("id") Integer id, Model model) {
        Oferta oferta = servicioOfertas.obtener(id);

        if (oferta != null) {
            model.addAttribute("oferta", oferta);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró la oferta con el ID " + id + ".");
        }

        return "ofertas/detalle";
    }


    // ----------------------------------------------------------
    // MOSTRAR FORMULARIO DE AGREGAR
    // ----------------------------------------------------------
    @GetMapping("/agregar")
    public String mostrarAgregar(@ModelAttribute Oferta oferta, Model model) {
        model.addAttribute("areas", servicioAreas.listar());
        return "ofertas/agregar";
    }

    // ----------------------------------------------------------
    // PROCESAR AGREGAR
    // ----------------------------------------------------------
    @PostMapping("/agregar")
    public String procesarAgregar(@ModelAttribute @Valid Oferta oferta,
                                  BindingResult result,
                                  Model model,
                                  RedirectAttributes attributes) {
        model.addAttribute("areas", servicioAreas.listar());

        if (result.hasErrors()) {
            return "ofertas/agregar";
        }

        try {
            servicioOfertas.agregar(oferta);
            attributes.addFlashAttribute("mensaje", "Oferta agregada con éxito.");
            return "redirect:/ofertas";
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
            return "ofertas/agregar";
        }
    }


    // ----------------------------------------------------------
    // MOSTRAR FORMULARIO DE MODIFICAR
    // ----------------------------------------------------------
    @GetMapping("/modificar")
    public String mostrarModificar(Integer id, Model model) {
        model.addAttribute("areas", servicioAreas.listar());
        Oferta oferta = servicioOfertas.obtener(id);

        if (oferta != null) {
            model.addAttribute("oferta", oferta);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró la oferta con el ID " + id + ".");
        }

        return "ofertas/modificar";
    }

    // ----------------------------------------------------------
    // PROCESAR MODIFICAR
    // ----------------------------------------------------------
    @PostMapping("/modificar")
    public String procesarModificar(@ModelAttribute @Valid Oferta oferta,
                                    BindingResult result,
                                    Model model,
                                    RedirectAttributes attributes) {
        model.addAttribute("areas", servicioAreas.listar());

        if (result.hasErrors()) {
            return "ofertas/modificar";
        }

        try {
            servicioOfertas.modificar(oferta);
            attributes.addFlashAttribute("mensaje", "Oferta modificada con éxito.");
            return "redirect:/ofertas";
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
            return "ofertas/modificar";
        }
    }


    // ----------------------------------------------------------
    // MOSTRAR CONFIRMACIÓN DE ELIMINAR
    // ----------------------------------------------------------
    @GetMapping("/eliminar")
    public String mostrarEliminar(Integer id, Model model) {
        Oferta oferta = servicioOfertas.obtener(id);

        if (oferta != null) {
            model.addAttribute("oferta", oferta);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró la oferta con el ID " + id + ".");
        }

        return "ofertas/eliminar";
    }

    // ----------------------------------------------------------
    // PROCESAR ELIMINAR
    // ----------------------------------------------------------
    @PostMapping("/eliminar")
    public String procesarEliminar(Integer id, Model model, RedirectAttributes attributes) {
        try {
            servicioOfertas.eliminar(id);
            attributes.addFlashAttribute("mensaje", "Oferta eliminada con éxito.");
            return "redirect:/ofertas";
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
            return "ofertas/eliminar";
        }
    }


    // ----------------------------------------------------------
    // NUEVO: LISTAR POSTULANTES DE UNA OFERTA
    // ----------------------------------------------------------
    @GetMapping("/postulantes/{idOferta}")
    public String mostrarPostulantes(@PathVariable Integer idOferta, Model model) {
        try {
            List<Postulacion> postulaciones = servicioOfertas.listarPostulacionesPorOferta(idOferta);
            model.addAttribute("postulaciones", postulaciones);
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
        }
        return "ofertas/postulantes";
    }


    // ----------------------------------------------------------
    // NUEVO: LISTAR OFERTAS VIGENTES POR POSTULANTE
    // ----------------------------------------------------------
    @GetMapping("/vigentes")
    public String mostrarVigentes(@RequestParam(required = false) String usuario,
                                  @RequestParam(defaultValue = "false") boolean soloNoPostuladas,
                                  Model model) {
        try {
            List<Oferta> ofertas = servicioOfertas.listarVigentesPorPostulante(usuario, soloNoPostuladas);
            model.addAttribute("ofertas", ofertas);
            model.addAttribute("usuario", usuario);
            model.addAttribute("soloNoPostuladas", soloNoPostuladas);
        } catch (ExcepcionBIOSWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
        }
        return "ofertas/vigentes";
    }

}
