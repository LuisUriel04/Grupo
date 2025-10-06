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
        return repositorioClientes.findByRut(rut).orElse(null);
    }

    @Override
    public void agregar(Cliente cliente) throws ExcepcionBIOSWork {
        Cliente clienteExistente = repositorioClientes.findByRut(cliente.getRut()).orElse(null);
        if (clienteExistente != null){
            throw new ExcepcionYaExiste("El Cliente Ya Existe.");
        }
        repositorioClientes.save(cliente);
    }

    @Override
    public void modificar(Cliente cliente) throws ExcepcionBIOSWork {
        Cliente clienteExistente = repositorioClientes.findByRut(cliente.getRut()).orElse(null);
        if (clienteExistente == null) {
            throw new ExcepcionNoExiste("El cliente no existe, no se puede modificar.");
        }
        
        String urlNueva = cliente.getUrl();
        if (urlNueva == null || urlNueva.isBlank()) {
            cliente.setUrl(clienteExistente.getUrl());
        }
        
        repositorioClientes.save(cliente);
    }


  @Override
public void eliminar(Long rut) throws ExcepcionBIOSWork {
    Cliente clienteExistente = repositorioClientes.findByRut(rut).orElse(null);

    if (clienteExistente == null) {
        throw new ExcepcionNoExiste("El cliente con RUT " + rut + " no existe y no se puede eliminar.");
    }

    repositorioClientes.delete(clienteExistente);
}

    @Override
    public void bajaLogica(Long rut) throws ExcepcionBIOSWork {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'bajaLogica'");
    }
    
}
