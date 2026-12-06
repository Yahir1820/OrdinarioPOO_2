package personajes;

/**
 * Superclase abstracta para los enemigos
 * No tienen inventario ni pertenecen a equipos
 */
public abstract class Enemigo extends Personaje {

    public Enemigo(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel);
    }
}

