package combate;


import excepciones.EquipoLlenoException;
import personajes.Jugador;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Agrupa hasta 3 jugadores para entrar en una mazmorra
 */
public class Equipo {
    public static final int MAX_INTEGRANTES = 3;
    private String nombre;
    private final List<Jugador> miembros;

    public Equipo(String nombre) {
        setNombre(nombre);
        this.miembros = new ArrayList<>();
    }

    /**
     * Agrega un jugador al equipo si aún no es miembro
     * Si el jugador pertenece a otro equipo, lo remueve de ese equipo
     * actualiza la referencia del jugador para que apunte a este equipo
     * @param jugador jugador que se agregará
     * @throws IllegalArgumentException si jugador es null
     * @throws EquipoLlenoException si el equipo ya alcanzó el máximo de integrantes
     */
    public void agregarMiembro(Jugador jugador) {
        if (jugador == null) {
            throw new IllegalArgumentException("El jugador no puede ser nulo");
        }
        if (miembros.contains(jugador)) {
            return;
        }
        if (miembros.size() >= MAX_INTEGRANTES) {
            throw new EquipoLlenoException(
                    "El equipo '" + nombre + "' ya tiene el máximo de " + MAX_INTEGRANTES + " jugadores."
            );
        }
        if (jugador.getEquipo() != null) {
            jugador.getEquipo().removerMiembro(jugador);
        }
        miembros.add(jugador);
        jugador.setEquipo(this);
    }

    /**
     * Remueve un jugador de un equipo
     * @param jugador jugador que se va a remover
     */
    public void removerMiembro(Jugador jugador) {
        if (miembros.remove(jugador)) {
            jugador.setEquipo(null);
        }
    }

    /**
     * Disuelve el equipo
     */
    public void disolver() {
        for (Jugador miembro : miembros) {
            miembro.setEquipo(null);
        }
        miembros.clear();
    }

    /**
     * Indica si el equipo tiene al menos un jugador vivo
     * @return true si algún miembro está vivo o false si ninguno lo está
     */
    public boolean tieneVivos() {
        for (Jugador jugador : miembros) {
            if (jugador.estaVivo()) {
                return true;
            }
        }
        return false;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del equipo no puede estar vacio");
        }
        this.nombre = nombre;
    }

    public List<Jugador> getMiembros() {
        return Collections.unmodifiableList(miembros);
    }
}