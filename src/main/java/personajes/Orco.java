package personajes;

public class Orco extends Enemigo {
    private final int fuerzaBruta;

    public Orco(String nombre, int vidaMaxima, int nivel, int fuerzaBruta) {
        super(nombre, vidaMaxima, nivel);

        if (fuerzaBruta < 0) {
            throw new IllegalArgumentException("La fuerza bruta no puede ser menor que 0");
        }
        this.fuerzaBruta = fuerzaBruta;
    }

    @Override
    public int calcularAtaque() {
        return fuerzaBruta + nivel;
    }
}
