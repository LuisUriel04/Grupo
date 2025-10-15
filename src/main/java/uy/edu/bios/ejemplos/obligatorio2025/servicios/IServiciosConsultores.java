package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Consultor;


public interface IServiciosConsultores {

    /* List<Consultor> Listar();
    List<Consultor> Buscar(String usuario);
    Consultor obtener(String usuario);
    void agregar(Consultor consultor) throws ExcepcionBIOSWork;
    
    void modificar(Consultor consultor) throws ExcepcionBIOSWork;
    void eliminar(String usuario) throws ExcepcionBIOSWork; */

 void agregar(Consultor consultor) throws ExcepcionBIOSWork;

 Consultor obtener(String usuario) throws ExcepcionBIOSWork;
  
  void modificar(Consultor postulante) throws ExcepcionBIOSWork;

  void eliminar(String usuario) throws ExcepcionBIOSWork;

List<Consultor> Listar();

}


