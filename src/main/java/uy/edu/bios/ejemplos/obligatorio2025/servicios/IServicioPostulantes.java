package uy.edu.bios.ejemplos.obligatorio2025.servicios;



import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulante;

public interface IServicioPostulantes {

    void agregar(Postulante postulante) throws ExcepcionBIOSWork;

    Postulante obtener(String usuario) throws ExcepcionBIOSWork;; 
}
