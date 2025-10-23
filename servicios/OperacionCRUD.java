package co.edu.poli.actividad3.servicios;

import co.edu.poli.actividad3.modelo.Moneda;

/**
 * Interfaz que define las operaciones CRUD (Crear, Leer, Actualizar, Eliminar)
 * para gestionar objetos de tipo {@link Moneda}.
 * <p>
 * Implementaciones de esta interfaz deben proveer mecanismos para
 * almacenar, buscar, modificar y eliminar monedas, así como listar
 * y contar las monedas almacenadas.
 * </p>
 * 
 * @author [Sebastian Ladino Villamil]
 */
public interface OperacionCRUD {

    /**
     * Agrega una nueva moneda al almacenamiento.
     * 
     * @param moneda La instancia de {@link Moneda} que se desea agregar.
     */
    void crear(Moneda moneda);

    /**
     * Busca una moneda en el almacenamiento a partir de su serial único.
     * 
     * @param serial Serial identificador de la moneda.
     * @return La moneda encontrada si existe; {@code null} si no se encuentra.
     */
    Moneda buscar(String serial);

    /**
     * Actualiza una moneda existente con nuevos datos.
     * 
     * @param serial Serial identificador de la moneda que se desea actualizar.
     * @param nuevaMoneda Nueva instancia con los datos actualizados.
     */
    void actualizar(String serial, Moneda nuevaMoneda);

    /**
     * Elimina una moneda del almacenamiento identificada por su serial.
     * 
     * @param serial Serial identificador de la moneda a eliminar.
     * @return {@code true} si la moneda fue eliminada exitosamente;
     *         {@code false} si no se encontró la moneda.
     */
    boolean eliminar(String serial);

    /**
     * Devuelve un arreglo con todas las monedas almacenadas.
     * 
     * @return Arreglo de {@link Moneda} que puede contener elementos {@code null}
     *         en posiciones vacías.
     */
    Moneda[] listar();

    /**
     * Retorna la cantidad de monedas almacenadas actualmente.
     * 
     * @return Número entero con la cantidad de monedas almacenadas.
     */
    int count();

    /**
     * Limpia/elimina todas las monedas almacenadas.
     */
    void clear();
}
