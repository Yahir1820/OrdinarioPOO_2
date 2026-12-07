package personajes;

/**
 * Superclase abstracta que unifica a Personaje y Enemigo bajo un contrato polimórfico común
 */
public abstract class Personaje {
    protected String nombre;
    protected int vidaActual;
    protected int vidaMaxima;
    protected int nivel;

    public Personaje(String nombre, int vidaMaxima, int nivel) {
        setNombre(nombre);
        setVidaMaxima(vidaMaxima);
        this.vidaActual = vidaMaxima;
        setNivel(nivel);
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

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public void setVidaMaxima(int vidaMaxima) {
        if (vidaMaxima <= 0) {
            throw new IllegalArgumentException("La vida máxima debe ser mayor a 0");
        }
        this.vidaMaxima = vidaMaxima;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        if (nivel <= 0) {
            throw new IllegalArgumentException("El nivel debe ser mayor a 0");
        }
        this.nivel = nivel;
    }

    @Override
    public String toString() {
        return nombre;
    }
}