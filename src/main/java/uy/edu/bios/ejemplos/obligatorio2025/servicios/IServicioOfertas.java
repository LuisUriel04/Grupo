package uy.edu.bios.ejemplos.obligatorio2025.servicios;

import java.util.List;

import uy.edu.bios.ejemplos.obligatorio2025.excepciones.ExcepcionBIOSWork;
import uy.edu.bios.ejemplos.obligatorio2025.modelo.Oferta;

public interface IServicioOfertas {

    /**
     * Lista todas las ofertas disponibles.
     * @return Una lista de objetos Oferta.
     */
    List<Oferta> Listar();

    /**
     * Busca ofertas por un criterio (ej. título, área).
     * @param criterio El criterio de búsqueda.
     * @return Una lista de ofertas que coinciden con el criterio.
     */
    List<Oferta> Buscar(String criterio);

    /**
     * Obtiene una oferta específica por su identificador.
     * @param id El ID de la oferta a obtener.
     * @return El objeto Oferta o null si no se encuentra.
     */
    Oferta obtener(Integer id);

    /**
     * Agrega una nueva oferta.
     * @param oferta El objeto Oferta a agregar.
     * @throws ExcepcionBIOSWork Si ocurre un error de negocio o validación.
     */
    void agregar(Oferta oferta) throws ExcepcionBIOSWork;

    /**
     * Modifica una oferta existente.
     * @param oferta El objeto Oferta con los datos modificados.
     * @throws ExcepcionBIOSWork Si ocurre un error de negocio o si la oferta no existe.
     */
    void modificar(Oferta oferta) throws ExcepcionBIOSWork;

    /**
     * Elimina una oferta por su identificador.
     * @param id El ID de la oferta a eliminar.
     * @throws ExcepcionBIOSWork Si ocurre un error de negocio o si la oferta no existe.
     */
    void eliminar(Integer id) throws ExcepcionBIOSWork;
    List<Oferta> listarVigentesPorPostulante(String nombreUsuarioPostulante, boolean mostrarSoloNoPostuladas);

}