package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionNoExiste;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionYaExiste;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulante;

import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioPostulantes;


@Service 
@Primary

public class ServicioPostulantes implements IServicioPostulantes{

    
     @Autowired

    private IRepositorioPostulantes repositorioPostulantes;
    
    
    
     @Override
    public Postulante buscarPorUsuario(String usuario) {
        
        // Devuelve el objeto Postulante o null si no se encuentra.
        return repositorioPostulantes.findByUsuario(usuario).orElse(null);
    }
    
    
    @Override
    public void agregar(Postulante postulante) throws ExcepcionBIOSWork {
        
        
        if(repositorioPostulantes.findById(postulante.getCi()).isPresent()){
            throw new ExcepcionBIOSWork("El Postulante ya existe (CI duplicada).");
        }
        
        
        if (repositorioPostulantes.findByUsuario(postulante.getUsuario()).isPresent()) {
            throw new ExcepcionBIOSWork("El nombre de usuario " + postulante.getUsuario() + " ya está en uso.");
        }
        
        // **OPCIONAL pero RECOMENDADO: Codificar la contraseña**
        // postulante.setPassword(passwordEncoder.encode(postulante.getPassword())); 
        
        repositorioPostulantes.save(postulante);
    }

    // ----------------------------------------------------------------------------------
    // Implementación de obtener(String ci)
    // ----------------------------------------------------------------------------------
    @Override
    public Postulante obtener(String ci) throws ExcepcionBIOSWork { 
        
        return repositorioPostulantes.findById(ci)
             .orElseThrow(() -> new ExcepcionBIOSWork("No se encontró el Postulante con CI: " + ci));
    }
    
    // ----------------------------------------------------------------------------------
    // Implementación de modificar(Postulante postulante)
    // ----------------------------------------------------------------------------------
    @Override
    public void modificar(Postulante postulante) throws ExcepcionBIOSWork {
        
        // 1. Buscar el postulante existente por su CI (clave primaria)
        Postulante postulanteExistente = repositorioPostulantes.findById(postulante.getCi())
            .orElseThrow(() -> new ExcepcionBIOSWork("No se puede modificar, el Postulante con CI " + postulante.getCi() + " no existe."));

        // 2. Aplicar los campos modificables
        postulanteExistente.setNombreComp(postulante.getNombreComp());
        postulanteExistente.setFechaNac(postulante.getFechaNac());
        postulanteExistente.setDepartamento(postulante.getDepartamento());
        // Otros campos a modificar...
        
        // 3. Manejo de la contraseña (solo actualizar si se proporcionó una nueva)
        if (postulante.getPassword() != null && !postulante.getPassword().isEmpty()) {
            // **OPCIONAL pero RECOMENDADO: Codificar la nueva contraseña**
            // postulanteExistente.setPassword(passwordEncoder.encode(postulante.getPassword()));
            postulanteExistente.setPassword(postulante.getPassword());
        }

        // NOTA: El campo 'usuario' (nombre de usuario) NO se modifica, 
        // ya que lo cargamos del objeto existente y está fijo por requisito.

        repositorioPostulantes.save(postulanteExistente);
    }

    // ----------------------------------------------------------------------------------
    // Implementación de eliminar(String ci)
    // ----------------------------------------------------------------------------------
    @Override
    public void eliminar(String ci) throws ExcepcionBIOSWork {
        
        // 1. Verificar si el postulante existe antes de intentar eliminarlo
        Postulante postulanteAEliminar = repositorioPostulantes.findById(ci)
            .orElseThrow(() -> new ExcepcionBIOSWork("No se puede eliminar, el Postulante con CI " + ci + " no existe."));
            
        // 2. ELIMINACIÓN EN CASCADA:
        // Si usaste 'CascadeType.REMOVE' o 'orphanRemoval=true' en tu entidad 
        // Postulante para la lista de Postulaciones, la base de datos se encarga de esto.
        // Si no, DEBES llamar primero al repositorio de Postulaciones para eliminar las postulaciones 
        // asociadas a esta CI antes de eliminar el Postulante.
        
        // Ejemplo si tuvieras que hacerlo manualmente:
        // repositorioPostulaciones.deleteByPostulanteCi(ci);
        
        // 3. Eliminar el postulante
        repositorioPostulantes.delete(postulanteAEliminar);
    }
}