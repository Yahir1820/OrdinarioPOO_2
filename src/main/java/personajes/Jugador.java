package personajes;

import combate.Equipo;
import combate.Mazmorra;
import objetos.Arma;
import objetos.Inventario;
import objetos.Objeto;

import java.util.List;

/**
 * Clase abstracta que representa a un héroe controlado por el jugador
 * Posee una relación de composición con Inventario
 */
public abstract class Jugador extends Personaje {
    private Inventario inventario;
    private Equipo equipo;
    private Arma armaEquipada;
    private Mazmorra mazmorraActual;

    public Jugador(String nombre, int vidaMaxima, int nivel, int capacidadInventario) {
        super(nombre, vidaMaxima, nivel);
        this.inventario = new Inventario(capacidadInventario);
    }

    /**
     * Restaura puntos de vida sin superar la vida máxima
     * @param cantidad puntos de vida a restaurar
     */
    public void curar(int cantidad) {
        if (cantidad <= 0 || !estaVivo()) {
            return;
        }
        this.vidaActual += cantidad;
        if (this.vidaActual > this.vidaMaxima) {
            this.vidaActual = this.vidaMaxima;
        }
    }

    @Override
    public void recibirDano(int dano) {
        boolean estabaVivo = estaVivo();
        super.recibirDano(dano);

        if (estabaVivo && !estaVivo()) {
            destruirInventario();
        }
    }

    private void destruirInventario() {
        if (this.inventario != null) {
            List<Objeto> objetosCaidos = this.inventario.extraerTodosAlDestruir();
            if (this.mazmorraActual != null) {
                this.mazmorraActual.soltarObjetos(objetosCaidos);
            }
            this.inventario = null;
            this.armaEquipada = null;
        }
    }

    public void usarObjeto(Objeto objeto) {
        if (!estaVivo() || inventario == null) {
            throw new IllegalStateException("Un jugador eliminado no puede usar objetos");
        }
        if (!inventario.listarContenido().contains(objeto)) {
            throw new IllegalArgumentException("El objeto no se encuentra en el inventario de " + nombre);
        }
        objeto.usar(this);
    }

    public void equiparArma(Arma arma) {
        if (arma == null) {
            throw new IllegalArgumentException("El arma no puede ser nula");
        }
        if (!estaVivo() || inventario == null) {
            throw new IllegalStateException("Un jugador eliminado no puede equipar armas");
        }
        if (!inventario.listarContenido().contains(arma)) {
            throw new IllegalArgumentException("El arma debe estar en el inventario del jugador");
        }
        this.armaEquipada = arma;
    }

    protected int getDanoArma() {
        if (armaEquipada != null) {
            return armaEquipada.getDanoBase();
        } else {
            return 0;
        }
    }

    public Inventario getInventario() {
        return inventario;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public Arma getArmaEquipada() {
        return armaEquipada;
    }

    public void setMazmorraActual(Mazmorra mazmorraActual) {
        this.mazmorraActual = mazmorraActual;
    }
}
