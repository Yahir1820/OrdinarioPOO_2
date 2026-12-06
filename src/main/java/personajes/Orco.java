package personajes;

public class Orco extends Enemigo {
    private int fuerzaBruta;

    public Orco(String nombre, int vidaMaxima, int nivel, int fuerzaBruta) {
        super(nombre, vidaMaxima, nivel);
        setFuerzaBruta(fuerzaBruta);
    }

    @Override
    public int calcularAtaque() {
        return fuerzaBruta + nivel;
    }

    public int getFuerzaBruta() {
        return fuerzaBruta;
    }

    public void setFuerzaBruta(int fuerzaBruta) {
        if (fuerzaBruta < 0) {
            throw new IllegalArgumentException("La fuerza bruta no puede ser menor que 0");
        }
        this.fuerzaBruta = fuerzaBruta;
    }
}
