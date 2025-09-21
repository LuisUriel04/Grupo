package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import org.springframework.stereotype.Service;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;


@Service
public class ServiciosClientesEnMemoria implements IServiciosClientes {

    @Override
    public void agregar(Cliente cliente) throws ExcepcionBIOSWork {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'agregar'");
    }

    @Override
    public void modificar(Cliente cliente) throws ExcepcionBIOSWork {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'modificar'");
    }

    @Override
    public void eliminar(Long rut) throws ExcepcionBIOSWork {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminar'");
    }

    @Override
    public void bajaLogica(Long rut) throws ExcepcionBIOSWork {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'bajaLogica'");
    }
    



    
}
