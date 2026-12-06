package personajes;

public class Dragon extends Enemigo {
    private final int poderFuego;

    public Dragon(String nombre, int vidaMaxima, int nivel, int poderFuego) {
        super(nombre, vidaMaxima, nivel);

        if (poderFuego < 0) {
            throw new IllegalArgumentException("El poder de fuego no puede ser menor que 0");
        }
        this.poderFuego = poderFuego;
    }

    @Override
    public int calcularAtaque() {
        return (poderFuego * 2) + nivel;
    }
}
