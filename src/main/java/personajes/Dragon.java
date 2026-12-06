package personajes;

public class Dragon extends Enemigo {
    private int poderFuego;

    public Dragon(String nombre, int vidaMaxima, int nivel, int poderFuego) {
        super(nombre, vidaMaxima, nivel);
        setPoderFuego(poderFuego);
    }

    @Override
    public int calcularAtaque() {
        return (poderFuego * 2) + nivel;
    }

    public int getPoderFuego() {
        return poderFuego;
    }

    public void setPoderFuego(int poderFuego) {
        if (poderFuego < 0) {
            throw new IllegalArgumentException("El poder de fuego no puede ser menor que 0");
        }
        this.poderFuego = poderFuego;
    }
}
