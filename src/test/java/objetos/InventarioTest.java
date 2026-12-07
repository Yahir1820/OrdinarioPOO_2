package objetos;

import combate.Equipo;
import combate.Mazmorra;
import excepciones.CapacidadExcedidaException;
import org.junit.jupiter.api.Test;
import personajes.Mago;
import personajes.Orco;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InventarioTest {

    @Test
    void rechazaExcesoYDejaCaerObjetosAlMorir() {
        Mago mago = new Mago("Kaden", 40, 1, 5, 10, 20);
        Equipo equipo = new Equipo("Orden de Kanterbury");
        equipo.agregarMiembro(mago);
        Mazmorra mazmorra = new Mazmorra("Cripta", equipo, List.of(new Orco("Orco", 50, 1, 10)));

        Arma baculo = new Arma("Báculo", 3, 5);
        Pocion pocion = new Pocion("Poción", 2, 20);
        Arma escudo = new Arma("Escudo Torre", 1, 2);

        mago.getInventario().agregar(List.of(baculo, pocion));
        assertThrows(CapacidadExcedidaException.class, () -> mago.getInventario().agregar(escudo));

        mago.recibirDano(40);
        assertFalse(mago.estaVivo());
        assertNull(mago.getInventario());
        assertEquals(2, mazmorra.getObjetosEnSuelo().size());
        assertTrue(mazmorra.getObjetosEnSuelo().containsAll(List.of(baculo, pocion)));
    }
}
