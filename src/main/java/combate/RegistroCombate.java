package combate;

/**
 * Registro del historial de ataques dentro de una mazmorra
 */
public record RegistroCombate(
        int ronda,
        String atacante,
        String objetivo,
        int dano,
        int vidaRestanteObjetivo
) {
    public String getResumen() {
        return String.format("[Ronda %d] %s atacó a %s causando %d de daño (Vida restante de %s: %d)",
                ronda, atacante, objetivo, dano, objetivo, vidaRestanteObjetivo);
    }

    @Override
    public String toString() {
        return getResumen();
    }
}
