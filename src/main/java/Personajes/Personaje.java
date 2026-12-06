package Personajes;

/**
 * Superclase abstracta que unifica a Personaje y Enemigo bajo un contrato polimórfico común.
 */
public abstract class Personaje {
    protected  String nombre;
    protected int vidaActual;
    protected int vidaMaxima;
    protected int nivel;

    public Personaje(String nombre, int vidaMaxima, int nivel) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (vidaMaxima <= 0 || nivel <= 0) {
            throw new IllegalArgumentException("La vida máxima y el nivel deben ser mayores a 0");
        }
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.nivel = nivel;
    }

    /**
     * Reduce la vida actual sin permitir valores negativos
     * @param dano cantidad de daño recibido
     */
    public void recibirDano(int dano) {
        if (dano <= 0 || !estaVivo()) {
            return;
        }
        this.vidaActual -= dano;
        if (this.vidaActual < 0) {
            this.vidaActual = 0;
        }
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

    public boolean estaVivo() {
        return this.vidaActual > 0;
    }

    /**
     * Ataca a otro Personaje usando el daño calculado propio de la subclase
     * @param objetivo Personaje que recibe el ataque
     * @return daño efectivo infligido.
     */
    public int atacar(Personaje objetivo) {
        return atacar(objetivo, 0);
    }

    /**
     * Sobrecarga de atacar(Personaje) que aplica un modificador adicional de daño
     * @param objetivo  Personaje que recibe el ataque
     * @param bonusDano daño extra sumado si el ataque base es mayor a 0
     * @return daño efectivo infligido.
     */
    public int atacar(Personaje objetivo, int bonusDano) {
        if (!this.estaVivo() || objetivo == null || !objetivo.estaVivo()) {
            return 0;
        }
        int danoBase = calcularAtaque();
        int danoTotal = 0;
        if (danoBase > 0) {
            danoTotal = danoBase + bonusDano;
            if (danoTotal < 0) {
                danoTotal = 0;
            }
        }
        objetivo.recibirDano(danoTotal);
        return danoTotal;
    }

    /**
     * Calcula el valor de ataque según las reglas específicas de cada subtipo
     * @return puntos de ataque generados.
     */
    public abstract int calcularAtaque();

    public String getNombre() {
        return nombre;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getNivel() {
        return nivel;
    }
}