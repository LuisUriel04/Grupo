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
    public void agregar(Postulante postulante) throws ExcepcionBIOSWork {
        
     Postulante postulanteExistente = repositorioPostulantes.findById(postulante.getCi()).orElse(null);
       
        if(postulanteExistente !=null){
           
            throw new ExcepcionYaExiste("El Postulante Ya existe.");

        }
   

    }

   @Override
public Postulante obtener(String usuario) throws ExcepcionNoExiste { 
    
    return repositorioPostulantes.findById(usuario)
        .orElseThrow(() -> new ExcepcionNoExiste("No se encontró el Postulante con el usuario: " + usuario));
}
    
}
