package personajes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AtaqueTest {

    @Test
    void ataquesYAgotaRecursos() {
        Guerrero guerrero = new Guerrero("Caballero", 100, 3, 10, 20);
        Mago mago = new Mago("Kaden", 60, 2, 8, 15, 10);
        Arquero arquero = new Arquero("Gabriela", 80, 4, 8, 18, 1);
        Orco orco = new Orco("Orco", 100, 2, 15);
        Dragon dragon = new Dragon("Dragón", 200, 5, 25);

        assertTrue(dragon.calcularAtaque() > orco.calcularAtaque());

        assertEquals(26, guerrero.atacar(dragon));
        assertEquals(32, mago.atacar(dragon));
        assertEquals(0, mago.atacar(dragon));
        assertEquals(22, arquero.atacar(dragon));
        assertEquals(0, arquero.atacar(dragon));
    }
}
