
package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;

public interface IServicioClientes {
    

void agregar(Cliente cliente) throws ExcepcionBIOSWork;
List<Cliente> buscar(String criterio);
void modificar(Cliente cliente) throws ExcepcionBIOSWork;
Cliente buscar(Long rut); 
void eliminar(Long rut) throws ExcepcionBIOSWork; // si no tiene ofertas -> baja física
void bajaLogica(Long rut) throws ExcepcionBIOSWork; // si tiene ofertas -> baja lógica    
   Cliente obtenerPorUsuario(String usuario);
 



}
