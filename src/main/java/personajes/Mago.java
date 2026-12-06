package personajes;

public class Mago extends Jugador {
    private static final int COSTO_HECHIZO = 10;
    private int poderMagico;
    private int manaActual;
    private int manaMaximo;

    public Mago(String nombre, int vidaMaxima, int nivel, int capacidadInventario, int poderMagico, int manaMaximo) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        setPoderMagico(poderMagico);
        setManaMaximo(manaMaximo);
        this.manaActual = this.manaMaximo;
    }

    @Override
    public int calcularAtaque() {
        if (manaActual < COSTO_HECHIZO) {
            return 0;
        }
        manaActual -= COSTO_HECHIZO;
        return (2 * poderMagico) + getNivel() + getDanoArma();
    }

    public int getPoderMagico() {
        return poderMagico;
    }

    public void setPoderMagico(int poderMagico) {
        if (poderMagico < 0) {
            throw new IllegalArgumentException("El poder magico no puede ser menor que 0");
        }
        this.poderMagico = poderMagico;
    }
    public int getManaActual() {
        return manaActual;
    }

    public int getManaMaximo() {
        return manaMaximo;
    }

    public void setManaMaximo(int manaMaximo) {
        if (manaMaximo < 0) {
            throw new IllegalArgumentException("El maná máximo no puede ser menor que 0");
        }
        this.manaMaximo = manaMaximo;
        if (manaActual > manaMaximo) {
            manaActual = manaMaximo;
        }
    }
}
