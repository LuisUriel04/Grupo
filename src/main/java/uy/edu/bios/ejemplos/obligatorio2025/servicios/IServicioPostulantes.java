package uy.edu.bios.ejemplos.obligatorio2025.servicios;





import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulante;

public interface IServicioPostulantes {

    void agregar(Postulante postulante) throws ExcepcionBIOSWork;

 Postulante obtener(String ci) throws ExcepcionBIOSWork;
  Postulante buscarPorUsuario(String ci);
  void modificar(Postulante postulante) throws ExcepcionBIOSWork;

  void eliminar(String ci) throws ExcepcionBIOSWork;

}
