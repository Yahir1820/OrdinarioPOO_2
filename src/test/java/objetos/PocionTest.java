package objetos;

import org.junit.jupiter.api.Test;
import personajes.Guerrero;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class PocionTest {

    @Test
    void curaHastaElMaximoYSeConsume() {
        Guerrero guerrero = new Guerrero("Craig", 100, 1, 10, 10);
        Pocion pocion = new Pocion("Poción Grande", 2, 80);
        guerrero.getInventario().agregar(pocion);

        guerrero.recibirDano(30);
        assertEquals(70, guerrero.getVidaActual());

        guerrero.usarObjeto(pocion);
        assertEquals(100, guerrero.getVidaActual());
        assertFalse(guerrero.getInventario().listarContenido().contains(pocion));
    }
}
