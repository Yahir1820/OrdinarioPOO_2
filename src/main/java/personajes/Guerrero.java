package personajes;

public class Guerrero extends Jugador {
    private final int fuerza;

    public Guerrero(String nombre, int vidaMaxima, int nivel, int capacidadInventario, int fuerza) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);

        if (fuerza < 0) {
            throw new IllegalArgumentException("La fuerza no puede ser menor que 0");
        }
        this.fuerza = fuerza;
    }

    @Override
    public int calcularAtaque() {
        return fuerza + (2 * nivel) + getDanoArma();
    }

    public int getFuerza() {
        return fuerza;
    }
}
