package objetos;

import personajes.Jugador;

/**
 * Clase abstracta base para los objetos del videojuego
 */
public abstract class Objeto {
    protected String nombre;
    protected int peso;

    public Objeto(String nombre, int peso) {
        setNombre(nombre);
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso del objeto debe ser positivo");
        }
        this.peso = peso;
    }

    /**
     * Aplica el efecto del objeto sobre el jugador indicado
     * @param objetivo jugador que usa o recibe el efecto del objeto
     */
    public abstract void usar(Jugador objetivo);

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del objeto no puede estar vacio");
        }
        this.nombre = nombre;
    }

    public int getPeso() {
        return peso;
    }

    @Override
    public String toString() {
        return nombre + "[peso: " + peso + "]";
    }
}
