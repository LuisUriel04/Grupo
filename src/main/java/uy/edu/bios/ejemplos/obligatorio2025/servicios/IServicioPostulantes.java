package uy.edu.bios.ejemplos.obligatorio2025.servicios;





import java.util.List;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulacion;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulante;

public interface IServicioPostulantes {

    void agregar(Postulante postulante) throws ExcepcionBIOSWork;

 Postulante obtener(String ci) throws ExcepcionBIOSWork;
  
  void modificar(Postulante postulante) throws ExcepcionBIOSWork;

  void eliminar(String ci) throws ExcepcionBIOSWork;


}
