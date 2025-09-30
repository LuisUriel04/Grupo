package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionNoExiste;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionYaExiste;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Consultor;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioConsultores;

@Service 
@Primary
public class ServicioConsultores  implements IServiciosConsultores {

    @Autowired

    private IRepositorioConsultores repositorioConsultores;
    
    
    @Override
    public List<Consultor> Listar() {
        
        return repositorioConsultores.findAll();
    }

    @Override
    public List<Consultor> Buscar(String usuario) {
        
       return repositorioConsultores.findByUsuarioContaining(usuario); 
    }

    @Override
    public Consultor obtener(String usuario) {
        return repositorioConsultores.findById(usuario).orElse(null);
    }

    @Override
    public void agregar(Consultor consultor) throws ExcepcionBIOSWork {
       
       Consultor consultorExistente = repositorioConsultores.findById(consultor.getUsuario()).orElse(null);
       
        if(consultorExistente !=null){
           
            throw new ExcepcionYaExiste("El Consultor Ya existe.");

        }
   
        repositorioConsultores.save(consultor);
    }

    @Override
    public void modificar(Consultor consultor) throws ExcepcionBIOSWork {
       
        Consultor consultorExistente = repositorioConsultores.findById(consultor.getUsuario()).orElse(null);
   
      if (consultorExistente ==null){

     throw new ExcepcionNoExiste("El Consultor Ya existe.");

      }

       repositorioConsultores.save(consultor);
    
    
    
    }

    @Override
    public void eliminar(String usuario) throws ExcepcionBIOSWork {
        
    Consultor consultorExistente = repositorioConsultores.findById(usuario).orElse(null);
   
      if (consultorExistente ==null){

     throw new ExcepcionNoExiste("El Consultor Ya existe.");
  
  
  
    }
    repositorioConsultores.deleteById(usuario);
}

}
