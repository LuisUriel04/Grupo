package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;

import uy.edu.bios.ejemplos.obligatorio2025.modelo.Consultor;


public interface IServiciosConsultores {

    

 void agregar(Consultor consultor) throws ExcepcionBIOSWork;

 Consultor obtener(String usuario) throws ExcepcionBIOSWork;
  
  void modificar(Consultor postulante) throws ExcepcionBIOSWork;

  void eliminar(String usuario) throws ExcepcionBIOSWork;
 
  List<Consultor> buscarPorUsuario(String criterio);
 
 List<Consultor> Listar();

}


