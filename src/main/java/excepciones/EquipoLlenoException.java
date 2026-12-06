package excepciones;

/**
 * Excepción lanzada cuando se intenta agregar un cuarto jugador a un equipo que ya alcanzó su límite máximo de 3 integrantes
 */
public class EquipoLlenoException extends RuntimeException {
    public EquipoLlenoException(String mensaje) {
        super(mensaje);
    }
}
