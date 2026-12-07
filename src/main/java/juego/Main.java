package juego;

import combate.Equipo;
import combate.Mazmorra;
import combate.RegistroCombate;
import excepciones.CapacidadExcedidaException;
import excepciones.EquipoLlenoException;
import objetos.Arma;
import objetos.Pocion;
import personajes.Arquero;
import personajes.Dragon;
import personajes.Guerrero;
import personajes.Jugador;
import personajes.Mago;
import personajes.Orco;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== CRÓNICAS DE ÉBANO ===\n");

        // jugadores, objetos e inventario
        Guerrero guerrero = new Guerrero("Caballero 'Guardian de Kanterbury'", 150, 3, 10, 22);
        Mago mago = new Mago("Kaden 'Doctor de la Peste'", 50, 2, 8, 18, 30);
        Arquero arquero = new Arquero("Gabriela 'Arcángel'", 95, 3, 9, 20, 5);

        Arma espada = new Arma("Espada Libera", 5, 12);
        Arma baculo = new Arma("Báculo Arrepentimiento", 3, 8);
        Arma arco = new Arma("Arco Magnificat", 3, 10);
        Pocion pocionMenor = new Pocion("Poción Menor", 2, 30);
        Pocion pocionMayor = new Pocion("Poción Mayor", 2, 50);

        guerrero.getInventario().agregar(List.of(espada, pocionMenor));
        guerrero.usarObjeto(espada);

        mago.getInventario().agregar(List.of(baculo, pocionMayor));
        mago.usarObjeto(baculo);

        arquero.getInventario().agregar(arco);
        arquero.usarObjeto(arco);

        System.out.println("[1] Inventarios cargados:");
        for (Jugador j : List.of(guerrero, mago, arquero)) {
            System.out.println("  - " + j.getNombre() + ": " + j.getInventario().listarContenido());
        }

        try {
            guerrero.getInventario().agregar(new Arma("Martillo Colosal", 6, 25));
        } catch (CapacidadExcedidaException e) {
            System.out.println("\n-> Excepción capturada: " + e.getMessage());
        }

        // equipo y mazmorra
        System.out.println("\n[2] Equipo y mazmorra:");
        Equipo equipo = new Equipo("Orden de Kanterbury");
        equipo.agregarMiembro(guerrero);
        equipo.agregarMiembro(mago);
        equipo.agregarMiembro(arquero);
        System.out.println(equipo.getNombre());
        System.out.println(equipo.getMiembros());

        Orco orco = new Orco("Jefe Orco", 90, 2, 16);
        Dragon dragon = new Dragon("Dragón Ancestral", 260, 5, 18);
        Mazmorra mazmorra = new Mazmorra("Caverna de Ceniza", equipo, List.of(orco, dragon));
        System.out.println(mazmorra.getNombre());
        System.out.println(mazmorra.getEnemigos());

        try {
            equipo.agregarMiembro(new Guerrero("Princesa Futura 'Princesa de Kanterbury'", 120, 2, 10, 18));
        } catch (EquipoLlenoException e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }

        // combate por rondas y uso de poción
        System.out.println("\n[3] Combate en '" + mazmorra.getNombre() + "':");
        mazmorra.ejecutarRonda();
        System.out.println("  Tras Ronda 1 -> " + mago.getNombre() + " HP: "
                + mago.getVidaActual() + "/" + mago.getVidaMaxima());

        if (mago.estaVivo() && mago.getInventario().listarContenido().contains(pocionMayor)) {
            mago.usarObjeto(pocionMayor);
            System.out.println("  " + mago.getNombre() + " usó " + pocionMayor.getNombre()
                    + " -> HP: " + mago.getVidaActual() + "/" + mago.getVidaMaxima());
        }

        mazmorra.simularHastaFinal();

        // resultados tras finalizar
        System.out.println("\n[4] Fin de la mazmorra:");
        System.out.println("  ¿" + mago.getNombre() + " vivo?: " + mago.estaVivo());
        System.out.println("  Inventario de " + mago.getNombre() + ": " + mago.getInventario());
        System.out.println("  Objetos en el suelo: " + mazmorra.getObjetosEnSuelo());

        // disolución de equipo y reasignación de sobrevivientes
        System.out.println("\n[5] Disolución de equipo:");
        System.out.println("  Miembros en '" + equipo.getNombre() + "': " + equipo.getMiembros().size());
        System.out.println("  Equipo de " + guerrero.getNombre() + ": " + guerrero.getEquipo());

        Equipo nuevoEquipo = new Equipo("Vanguardia del Alba");
        System.out.println("  Sobrevivientes en '" + nuevoEquipo.getNombre() + "':");
        for (Jugador j : List.of(guerrero, mago, arquero)) {
            if (j.estaVivo()) {
                nuevoEquipo.agregarMiembro(j);
                System.out.println("  - " + j.getNombre());
            }
        }

        // historial completo
        System.out.println("\n[6] Historial de combates:");
        for (RegistroCombate registro : mazmorra.getHistorial()) {
            System.out.println("  " + registro);
        }
    }
}