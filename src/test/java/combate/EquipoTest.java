package combate;

import excepciones.EquipoLlenoException;
import org.junit.jupiter.api.Test;
import personajes.Guerrero;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EquipoTest {

    @Test
    void limitaMiembrosPermiteCambioYSeDisuelve() {
        Equipo equipoA = new Equipo("Equipo 1");
        Equipo equipoB = new Equipo("Equipo 2");

        Guerrero g1 = new Guerrero("G1", 100, 1, 10, 10);
        Guerrero g2 = new Guerrero("G2", 100, 1, 10, 10);
        Guerrero g3 = new Guerrero("G3", 100, 1, 10, 10);
        Guerrero g4 = new Guerrero("G4", 100, 1, 10, 10);

        equipoA.agregarMiembro(g1);
        equipoA.agregarMiembro(g2);
        equipoA.agregarMiembro(g3);
        assertThrows(EquipoLlenoException.class, () -> equipoA.agregarMiembro(g4));

        equipoB.agregarMiembro(g1);
        assertEquals(2, equipoA.getMiembros().size());
        assertEquals(equipoB, g1.getEquipo());

        equipoB.disolver();
        assertTrue(equipoB.getMiembros().isEmpty());
        assertNull(g1.getEquipo());
        assertTrue(g1.estaVivo());
    }
}
