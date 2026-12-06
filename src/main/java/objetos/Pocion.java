package objetos;

import personajes.Jugador;

/**
 * poción curativa que restaura vida y se consume tras su uso
 */
public class Pocion extends Objeto {
    private int puntosCuracion;

    public Pocion(String nombre, int peso, int puntosCuracion) {
        super(nombre, peso);
        if (puntosCuracion <= 0) {
            throw new IllegalArgumentException("La curación debe ser mayor a 0");
        }
        this.puntosCuracion = puntosCuracion;
    }

    @Override
    public void usar(Jugador objetivo) {
        if (objetivo == null || !objetivo.estaVivo()) {
            throw new IllegalStateException("No se puede usar una poción en un jugador eliminado");
        }
        objetivo.curar(puntosCuracion);
        if (objetivo.getInventario() != null) {
            objetivo.getInventario().quitar(this);
        }
    }

    public int getPuntosCuracion() {
        return puntosCuracion;
    }

    @Override
    public String toString() {
        return nombre + " [Poción | puntos de curación: " + puntosCuracion + " HP | peso: " + peso + "]";
    }
}
