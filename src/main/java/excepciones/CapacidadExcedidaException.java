package excepciones;

/**
 * Excepción lanzada cuando se intenta agregar un objeto que supera la capacidad maxima de peso del inventario
 */
public class CapacidadExcedidaException extends RuntimeException {
    public CapacidadExcedidaException(String mensaje) {
        super(mensaje);
    }
}
