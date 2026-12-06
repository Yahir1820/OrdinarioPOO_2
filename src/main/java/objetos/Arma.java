package objetos;

import personajes.Jugador;


/**
 * arma con un valor de daño base que puede ser equipada por un jugador
 */
public class Arma extends Objeto {
    private final int danoBase;

    public Arma(String nombre, int peso, int danoBase) {
        super(nombre, peso);
        if (danoBase < 0) {
            throw new IllegalArgumentException("El daño base no puede ser negativo");
        }
        this.danoBase = danoBase;
    }


    @Override
    public void usar(Jugador objetivo) {
        if (objetivo == null || !objetivo.estaVivo()) {
            throw new IllegalStateException("Solo un jugador vivo puede equipar un arma");
        }
        objetivo.equiparArma(this);
    }

    public int getDanoBase() {
        return danoBase;
    }

    @Override
    public String toString() {
        return nombre + " [Arma | daño: " + danoBase + " | peso: " + peso + "]";
    }
}
