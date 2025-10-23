package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulacion;

public interface IServicioMiPostulacion {
    


    Postulacion getPostulacion();

    void anadirUnaOferta(Integer id)throws ExcepcionBIOSWork;

    

    void quitarUnaOferta(Integer id);

    void quitarOferta(Integer id);
    
    void vaciarOferta();

    void postular(String ci) throws ExcepcionBIOSWork;
    
    List<Oferta> getPostulacionesSeleccionadas();

    List<Oferta> getOfertasPostuladas(String usuario);
   

    void cancelarPostulacion(String nombreUsuario, Integer idOferta) throws ExcepcionBIOSWork;

   void postularAunaOferta(String nombreUsuario, Integer idOferta) throws ExcepcionBIOSWork; 
}









