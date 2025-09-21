package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Cliente;

public interface IServiciosClientes {
    

void agregar(Cliente cliente) throws ExcepcionBIOSWork;
void modificar(Cliente cliente) throws ExcepcionBIOSWork;
void eliminar(Long rut) throws ExcepcionBIOSWork; // si no tiene ofertas -> baja física
void bajaLogica(Long rut) throws ExcepcionBIOSWork; // si tiene ofertas -> baja lógica    
    



}
