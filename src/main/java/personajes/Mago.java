package personajes;

public class Mago extends Jugador {
    private static final int COSTO_HECHIZO = 10;
    private final int poderMagico;
    private int manaActual;
    private final int manaMaximo;

    public Mago(String nombre, int vidaMaxima, int nivel, int capacidadInventario, int poderMagico, int manaMaximo) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        if (poderMagico < 0) {
            throw new IllegalArgumentException("El poder magico no puede ser menor que 0");
        }
        if (manaMaximo < 0) {
            throw new IllegalArgumentException("El mana maximo no puede ser menor que 0");
        }
        this.poderMagico = poderMagico;
        this.manaMaximo = manaMaximo;
        this.manaActual = manaMaximo;
    }

    @Override
    public int calcularAtaque() {
        if (manaActual < COSTO_HECHIZO) {
            return 0;
        }
        manaActual -= COSTO_HECHIZO;
        return (2 * poderMagico) + nivel + getDanoArma();
    }

    public int getPoderMagico() {
        return poderMagico;
    }

    public int getManaActual() {
        return manaActual;
    }

    public int getManaMaximo() {
        return manaMaximo;
    }
}
