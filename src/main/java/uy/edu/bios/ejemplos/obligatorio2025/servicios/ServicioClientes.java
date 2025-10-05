package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionNoExiste;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionYaExiste;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioClientes;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.especificaciones.EspecificacionesCliente;



@Service
@Primary

public class ServicioClientes implements IServicioClientes {

    
    @Autowired

    private IRepositorioClientes repositorioClientes;
    
    
    @Override
    public List<Cliente> buscar(String criterio) {
        return repositorioClientes.findAll(EspecificacionesCliente.buscar(criterio));
       
    }
   @Override
public Cliente buscar(Long rut) {
    
    //return repositorioClientes.findById(rut).orElse(null); 

    return repositorioClientes.findByRut(rut).orElse(null); 
}


    @Override
    public void agregar(Cliente cliente) throws ExcepcionBIOSWork {
       
        Cliente clienteExistente = repositorioClientes.findById(cliente.getRut()).orElse(null);
   
      if (clienteExistente !=null){

  throw new ExcepcionYaExiste ("El Cliente Ya Existe.");

      }
        repositorioClientes.save(cliente);
   
    }

    @Override
public void modificar(Cliente cliente) throws ExcepcionBIOSWork {
    
    
    Cliente clienteExistente = repositorioClientes.findById(cliente.getRut()).orElse(null);
    
    
    
    if (clienteExistente == null) {
        throw new ExcepcionNoExiste("El cliente no existe, no se puede modificar.");
    }
    
    // 3. Lógica para la URL: Si el cliente enviado NO tiene URL,
    // se le asigna la URL que ya tenía en la base de datos.
    // Si el cliente SI trae una URL nueva, simplemente se modifica con el 'save'.
    
    // Verificamos si la URL del objeto 'cliente' (el que se quiere modificar) es nula o está vacía.
    String urlNueva = cliente.getUrl();
    
    if (urlNueva == null || urlNueva.isBlank()) { 
       
        cliente.setUrl(clienteExistente.getUrl());  // Si NO trae URL, le asignamos la URL existente (la de la base de datos)
    }
    
  
    repositorioClientes.save(cliente);   //  Guardar los cambios 
}
    

   @Override
public void eliminar(Long rut) throws ExcepcionBIOSWork {
    
    
    Cliente clienteExistente = repositorioClientes.findById(rut).orElse(null); //  Busca el cliente por su RUT. orElse(null) devuelve 'null' si no se encuentra.
    
    
   
    if (clienteExistente == null) {  //  Verifica si el cliente EXISTE (es decir, NO es null).

        
        
        throw new ExcepcionNoExiste("El cliente con RUT " + rut + " no existe y no se puede eliminar.");

    }
    
    
    repositorioClientes.deleteById(rut);

}
    @Override
    public void bajaLogica(Long rut) throws ExcepcionBIOSWork {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'bajaLogica'");
    }
    
}
