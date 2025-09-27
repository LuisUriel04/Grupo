package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;


@Service
public class ServicioClientesEnMemoria implements IServicioClientes {

     

    private List<Cliente> clientes;

    public ServicioClientesEnMemoria(){
        // Inicializa la lista de clientes
        clientes = new ArrayList<>();
 
        clientes.add(new Cliente("Pepe", "aaa111", 21100000L, "Mitre", null));
clientes.add(new Cliente("Ana", "bbb111", 21100001L, "Cuore", null));
clientes.add(new Cliente("Jose", "ccc111", 21100002L, "Linux", null));
clientes.add(new Cliente("Silvia", "ddd111", 21100003L, "Beta", null));
clientes.add(new Cliente("Paula", "eee111", 21100004L, "Alfa", null));

    }


 
 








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
