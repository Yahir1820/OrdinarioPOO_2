package combate;

import org.junit.jupiter.api.Test;
import personajes.Guerrero;
import personajes.Orco;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class MazmorraTest {

    @Test
    void registraElAtaqueEnElHistorial() {
        Equipo equipo = new Equipo("Orden de Kanterbury");
        Guerrero guerrero = new Guerrero("Oghma", 150, 3, 10, 25);
        equipo.agregarMiembro(guerrero);

        Orco orco = new Orco("Jefe Orco", 30, 1, 10);
        Mazmorra mazmorra = new Mazmorra("Caverna de Ceniza", equipo, List.of(orco));
        mazmorra.simularHastaFinal();

        List<RegistroCombate> historial = mazmorra.getHistorial();
        assertFalse(historial.isEmpty());

        RegistroCombate primerAtaque = historial.get(0);
        assertEquals("Oghma", primerAtaque.atacante());
        assertEquals("Jefe Orco", primerAtaque.objetivo());
        assertEquals(31, primerAtaque.dano());
        assertEquals(0, primerAtaque.vidaRestanteObjetivo());
    }
}
