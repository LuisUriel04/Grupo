
package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;

public interface IServicioClientes {
    

void agregar(Cliente cliente) throws ExcepcionBIOSWork;
List<Cliente> buscar(String criterio);
void modificar(Cliente cliente) throws ExcepcionBIOSWork;
Cliente buscarPorNombre(String usuario); 
void eliminar(String nombre) throws ExcepcionBIOSWork; // si no tiene ofertas -> baja física

   //Cliente obtenerPorUsuario(String usuario);
 



}
