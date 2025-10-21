package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBajaLogica;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionNoExiste;
import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionYaExiste;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Rol;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.IRepositorioClientes;
import uy.edu.bios.ejemplos.obligatorio2025.repositorio.especificaciones.EspecificacionesCliente;


@Service

public class ServicioClientes implements IServicioClientes {

    @Autowired
    private IRepositorioClientes repositorioClientes;
    
    @Override
    public List<Cliente> buscar(String criterio) {
        return repositorioClientes.findAll(EspecificacionesCliente.buscar(criterio));
    }

    @Override
    public Cliente buscarPorNombre(String usuario) {
        return repositorioClientes.findByUsuario(usuario).orElse(null);
    }

    @Override
    public void agregar(Cliente cliente) throws ExcepcionBIOSWork {
       
       cliente.setActivo(true);
       
        Cliente clienteExistente = repositorioClientes.findByUsuario(cliente.getUsuario()).orElse(null);
        if (clienteExistente != null){
            throw new ExcepcionYaExiste("El Cliente Ya Existe.");
        }
        
        cliente.getRoles().add(new Rol("cliente"));
        
        
        repositorioClientes.save(cliente);
    }

    @Override
    public void modificar(Cliente cliente) throws ExcepcionBIOSWork {
      cliente.setActivo(true);

      Cliente clienteExiste = repositorioClientes.findByUsuario(cliente.getUsuario()).orElse(null);
        
       if (clienteExiste == null) {
            throw new ExcepcionNoExiste("El cliente no existe.");
        }

        cliente.getRoles().clear();

        for (Rol r : clienteExiste.getRoles()) {
            cliente.getRoles().add(r);
        }

        
     


        repositorioClientes.save(cliente);
    }
 
@Override
public void eliminar(String usuario) throws ExcepcionBIOSWork {
    Cliente clienteExistente = repositorioClientes.findById(usuario).orElse(null);

    if (clienteExistente == null) {
        throw new ExcepcionNoExiste("El Cliente a eliminar no existe.");
    }

    try {
        repositorioClientes.deleteById(usuario);
    } catch (DataIntegrityViolationException e) {
        throw new ExcepcionBajaLogica("El Cliente ya tiene ofertas publicadas.");
    }
}

 




    
  /*   @Override
public Cliente obtenerPorUsuario(String usuario) {
    return repositorioClientes.findByUsuario(usuario).orElse(null);
} */


}
