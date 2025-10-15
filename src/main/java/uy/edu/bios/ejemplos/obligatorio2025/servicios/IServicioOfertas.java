package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Postulacion;

public interface IServicioOfertas {

    // Listar todas las ofertas
    List<Oferta> listar();

    // Buscar ofertas por criterio (ej: título)
    List<Oferta> buscar(String criterio);

    // Obtener una oferta por ID
    Oferta obtener(Integer id);

    // Agregar una nueva oferta
    void agregar(Oferta oferta) throws ExcepcionBIOSWork;

    // Modificar una oferta existente
    void modificar(Oferta oferta) throws ExcepcionBIOSWork;

    // Eliminar una oferta por ID
    void eliminar(Integer id) throws ExcepcionBIOSWork;

    // Listar las postulaciones de una oferta (vista del cliente)
    List<Postulacion> listarPostulacionesPorOferta(Integer idOferta) throws ExcepcionBIOSWork;

    // Listar ofertas vigentes por postulante (vista del postulante)
    List<Oferta> listarVigentesPorPostulante(String nombreUsuarioPostulante, boolean mostrarSoloNoPostuladas)
            throws ExcepcionBIOSWork;
}
