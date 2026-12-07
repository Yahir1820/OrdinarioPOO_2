package combate;

import personajes.Enemigo;
import personajes.Jugador;
import objetos.Objeto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Escenario de combate por rondas entre un Equipo y una lista de Enemigos
 */
public class Mazmorra {
    private final String nombre;
    private final Equipo equipo;
    private final List<Enemigo> enemigos;
    private final List<Objeto> objetosEnSuelo;
    private final List<RegistroCombate> historial;
    private int rondaActual;
    private boolean finalizada;

    public Mazmorra(String nombre, Equipo equipo, List<Enemigo> enemigos) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la mazmorra no puede estar vacío");
        }
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo no puede ser nulo");
        }
        if (enemigos == null || enemigos.isEmpty()) {
            throw new IllegalArgumentException("La mazmorra requiere al menos un enemigo");
        }

        for (Enemigo enemigo : enemigos) {
            if (enemigo == null) {
                throw new IllegalArgumentException("La lista no puede contener enemigos nulos");
            }
        }

        this.nombre = nombre;
        this.equipo = equipo;
        this.enemigos = new ArrayList<>(enemigos);
        this.objetosEnSuelo = new ArrayList<>();
        this.historial = new ArrayList<>();
        this.rondaActual = 0;
        this.finalizada = false;

        for (Jugador jugador : equipo.getMiembros()) {
            jugador.setMazmorraActual(this);
        }
    }

    /**
     * Ejecuta una única ronda de combate: primero atacan los jugadores vivos y luego los enemigos vivos
     * @return true si el combate continúa o false si ya finalizó
     */
    public boolean ejecutarRonda() {
        if (finalizada) {
            return false;
        }
        rondaActual++;

        for (Jugador j : equipo.getMiembros()) {
            if (!j.estaVivo()) continue;
            Enemigo objetivo = primerEnemigoVivo();
            if (objetivo == null) break;

            int dano = j.atacar(objetivo);
            historial.add(new RegistroCombate(
                    rondaActual, j.getNombre(), objetivo.getNombre(), dano, objetivo.getVidaActual()
            ));
        }

        for (Enemigo e : enemigos) {
            if (!e.estaVivo()) continue;
            Jugador objetivo = jugadorDebilitado();
            if (objetivo == null) break;

            int dano = e.atacar(objetivo);
            historial.add(new RegistroCombate(
                    rondaActual, e.getNombre(), objetivo.getNombre(), dano, objetivo.getVidaActual()
            ));
        }

        if (!equipo.tieneVivos() || !hayEnemigosVivos()) {
            finalizarMazmorra();
            return false;
        }
        return true;
    }

    /**
     * Ejecuta rondas sucesivas hasta que muera todo el equipo o todos los enemigos
     */
    public void simularHastaFinal() {
        while (ejecutarRonda()) {
        }
    }

    /**
     * Agrega al suelo los objetos recibidos
     * @param objetos lista de objetos que se dejarán en el suelo
     */
    public void soltarObjetos(List<Objeto> objetos) {
        if (objetos != null) {
            objetosEnSuelo.addAll(objetos);
        }
    }

    /**
     * Marca la mazmorra como finalizada y disuelve el equipo asociado
     */
    private void finalizarMazmorra() {
        this.finalizada = true;
        for (Jugador jugador : equipo.getMiembros()) {
            jugador.setMazmorraActual(null);
        }
        equipo.disolver();
    }

    /**
     * Busca el primer enemigo vivo de la lista
     * @return el primer enemigo vivo encontrado null si no hay ninguno
     */
    private Enemigo primerEnemigoVivo() {
        for (Enemigo enemigo : enemigos) {
            if (enemigo.estaVivo()) {
                return enemigo;
            }
        }
        return null;
    }

    /**
     * Busca al jugador vivo con menos puntos de vida en el equipo
     * @return el jugador vivo con menos vida, o null si no hay jugadores vivos
     */
    private Jugador jugadorDebilitado() {
        Jugador masHerido = null;
        for (Jugador jugador : equipo.getMiembros()) {
            if (jugador.estaVivo() && (masHerido == null
                    || jugador.getVidaActual() < masHerido.getVidaActual())) {
                masHerido = jugador;
            }
        }
        return masHerido;
    }

    /**
     * Indica si queda al menos un enemigo vivo
     * @return true si hay algún enemigo vivo o false si todos están derrotados
     */
    public boolean hayEnemigosVivos() {
        boolean hayEnemigosVivos = false;
        for (Enemigo enemigo : enemigos) {
            if (enemigo.estaVivo()) {
                hayEnemigosVivos = true;
                break;
            }
        }
        return hayEnemigosVivos;
    }

    public List<RegistroCombate> getHistorial() {
        return Collections.unmodifiableList(historial);
    }

    public List<Objeto> getObjetosEnSuelo() {
        return Collections.unmodifiableList(objetosEnSuelo);
    }

    public boolean isFinalizada() {
        return finalizada;
    }

    public String getNombre() {
        return nombre;
    }

    public List<Enemigo> getEnemigos() {
        return Collections.unmodifiableList(enemigos);
    }
}
