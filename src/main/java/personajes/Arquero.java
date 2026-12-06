package personajes;

public class Arquero extends Jugador {
    private int punteria;
    private int flechas;

    public Arquero(String nombre, int vidaMaxima, int nivel, int capacidadInventario, int punteria, int flechas) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        setPunteria(punteria);
        setFlechas(flechas);
    }

    @Override
    public int calcularAtaque() {
        if (flechas <= 0) {
            return 0;
        }
        flechas--;
        return punteria + nivel + getDanoArma();
    }

    public int getPunteria() {
        return punteria;
    }

    public void setPunteria(int punteria) {
        if (punteria < 0) {
            throw new IllegalArgumentException("La punteria no puede ser menor que 0");
        }
        this.punteria = punteria;
    }

    public int getFlechas() {
        return flechas;
    }

    public void setFlechas(int flechas) {
        if (flechas < 0) {
            this.flechas = 0;
        } else if (flechas > 100) {
            this.flechas = 100;
        } else {
            this.flechas = flechas;
        }
    }
}
