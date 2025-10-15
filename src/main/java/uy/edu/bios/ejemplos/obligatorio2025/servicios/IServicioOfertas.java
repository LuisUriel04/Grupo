package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;

public interface IServicioOfertas {

    
    List<Oferta> Listar();
     

     List<Oferta> ListarPorArea(String nombre); 
    
    List<Oferta> Buscar(String criterio);

   
    Oferta obtener(Integer id);

   
    void agregar(Oferta oferta) throws ExcepcionBIOSWork;

   
    void modificar(Oferta oferta) throws ExcepcionBIOSWork;

   
    void eliminar(Integer id) throws ExcepcionBIOSWork;

   List<Oferta> listarPorCliente(String usuario); // lista usuario logueado

}