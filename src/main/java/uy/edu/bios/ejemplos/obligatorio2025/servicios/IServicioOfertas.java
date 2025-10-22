package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulacion;


public interface IServicioOfertas {

   List<Oferta> listar();
     

     List<Oferta> listarPorArea(String nombre); 
    

     List<Oferta> buscarPorTitulo(String criterioNombre);
    
     //List<Oferta> buscar(String criterio);

   
    Oferta obtener(Integer id);

   
    void agregar(Oferta oferta) throws ExcepcionBIOSWork;

   
    void modificar(Oferta oferta) throws ExcepcionBIOSWork;

   
    void eliminar(Integer id) throws ExcepcionBIOSWork;

   List<Oferta> listarPorCliente(String usuario); // lista usuario logueado

// Listar las postulaciones de una oferta (vista del cliente)
    List<Postulacion> listarPostulacionesPorOferta(Integer idOferta) throws ExcepcionBIOSWork;

    // Listar ofertas vigentes por postulante (vista del postulante)
    /* List<Oferta> listarVigentesPorPostulante(String nombreUsuarioPostulante, boolean mostrarSoloNoPostuladas)
            throws ExcepcionBIOSWork; */

//void postularseAOferta(Integer idOferta) throws ExcepcionBIOSWork;
List<Oferta> listarVigentesPorPostulante(String nombreUsuarioPostulante, 
                                          boolean mostrarSoloNoPostuladas, 
                                          String nombreArea) throws ExcepcionBIOSWork;


      
}

