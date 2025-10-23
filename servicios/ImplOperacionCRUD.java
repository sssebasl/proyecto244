package co.edu.poli.actividad3.servicios;

import co.edu.poli.actividad3.modelo.Moneda;
import java.util.Arrays;

/**
 * Implementación de {@link OperacionCRUD} para manejar operaciones CRUD sobre monedas
 * utilizando un arreglo dinámico.
 * 
 * Esta clase permite crear, buscar, actualizar, eliminar y listar monedas,
 * además de contar el número de monedas almacenadas y limpiar el arreglo.
 * 
 * El arreglo se expande automáticamente en bloques de 5 cuando está lleno.
 * 
 * @author [Sebastian Ladino Villamil]
 */
public class ImplOperacionCRUD implements OperacionCRUD {

    /**
     * Arreglo donde se almacenan las monedas.
     * Inicialmente con capacidad para 5 monedas.
     */
    private static Moneda[] monedas = new Moneda[5];  // Tamaño inicial

    /**
     * Crea y agrega una moneda al arreglo si no existe ya una con el mismo serial.
     * Si el arreglo está lleno, se expande en bloques de 5 posiciones.
     * 
     * @param moneda Moneda a agregar.
     */
    @Override
    public void crear(Moneda moneda) {
        if (buscar(moneda.getSerial()) != null) {
            System.out.println("Ya existe una moneda con el serial: " + moneda.getSerial());
            return;
        }

        boolean insertado = false;

        for (int i = 0; i < monedas.length; i++) {
            if (monedas[i] == null) {
                monedas[i] = moneda;
                insertado = true;
                break;
            }
        }

        if (!insertado) {
            monedas = Arrays.copyOf(monedas, monedas.length + 5);
            monedas[monedas.length - 5] = moneda;
        }

        System.out.println("Moneda agregada: " + moneda.getSerial());
    }

    /**
     * Busca una moneda en el arreglo por su serial.
     * 
     * @param serial Serial de la moneda a buscar.
     * @return La moneda encontrada, o {@code null} si no existe.
     */
    @Override
    public Moneda buscar(String serial) {
        for (Moneda m : monedas) {
            if (m != null && m.getSerial().equals(serial)) {
                return m;
            }
        }
        return null;
    }

    /**
     * Actualiza una moneda existente identificada por su serial con una nueva moneda.
     * 
     * @param serial Serial de la moneda a actualizar.
     * @param nuevaMoneda Objeto moneda con los datos actualizados.
     */
    @Override
    public void actualizar(String serial, Moneda nuevaMoneda) {
        for (int i = 0; i < monedas.length; i++) {
            if (monedas[i] != null && monedas[i].getSerial().equals(serial)) {
                monedas[i] = nuevaMoneda;
                System.out.println("Moneda actualizada: " + serial);
                return;
            }
        }
        System.out.println("No se encontró la moneda con serial: " + serial);
    }

    /**
     * Elimina una moneda identificada por su serial.
     * 
     * @param serial Serial de la moneda a eliminar.
     * @return {@code true} si la moneda fue eliminada, {@code false} si no se encontró.
     */
    @Override
    public boolean eliminar(String serial) {
        for (int i = 0; i < monedas.length; i++) {
            if (monedas[i] != null && monedas[i].getSerial().equals(serial)) {
                monedas[i] = null;
                System.out.println("Moneda eliminada: " + serial);
                return true;
            }
        }
        System.out.println("No se encontró la moneda con serial: " + serial);
        return false;
    }

    /**
     * Retorna el arreglo completo de monedas (incluyendo posibles posiciones {@code null}).
     * 
     * @return Arreglo de monedas.
     */
    @Override
    public Moneda[] listar() {
        return monedas;
    }

    /**
     * Cuenta el número de monedas almacenadas (excluye posiciones {@code null}).
     * 
     * @return Número de monedas almacenadas.
     */
    @Override
    public int count() {
        int contador = 0;
        for (Moneda moneda : monedas) {
            if (moneda != null) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * Limpia el arreglo estableciendo todas las posiciones a {@code null}.
     */
    @Override
    public void clear() {
        for (int i = 0; i < monedas.length; i++) {
            monedas[i] = null;
        }
    }
}
