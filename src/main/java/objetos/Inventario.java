package objetos;

import excepciones.CapacidadExcedidaException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Contenedor de objetos con límite de peso
 * relación de agregación con Objeto
 */
public class Inventario {
    private int capacidadMaxima;
    private final List<Objeto> objetos;

    public Inventario(int capacidadMaxima) {
        this.objetos = new ArrayList<>();
        setCapacidadMaxima(capacidadMaxima);
    }

    /**
     * Agrega un objeto individual verificando que no se supere el peso máximo
     * Metodo sobrecargado de agregar(List)
     * @param objeto objeto a guardar
     * @throws CapacidadExcedidaException si el peso total excede la capacidad maxima
     */
    public void agregar(Objeto objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException("No se puede agregar un objeto nulo");
        }
        int pesoNuevo = getPesoActual() + objeto.getPeso();
        if (pesoNuevo > capacidadMaxima) {
            throw new CapacidadExcedidaException("Capacidad excedida al intentar guardar " + objeto.getNombre()
                                    + " ( " + objeto.getPeso() + "). Peso actual: "
                                    + getPesoActual() + "/" + capacidadMaxima);
        }
        objetos.add(objeto);
    }

    /**
     * Sobrecarga de agregar(Objeto) que permite agregar una lista completa de objetos
     * si uno excede la capacidad, no se agrega ninguno
     * @param nuevosObjetos lista de objetos a almacenar
     */
    public void agregar(List<Objeto> nuevosObjetos) {
        if (nuevosObjetos == null) {
            throw new IllegalArgumentException("La lista de objetos no puede ser nula");
        }
        int pesoNuevos = 0;
        for (Objeto objeto : nuevosObjetos) {
            if (objeto == null) {
                throw new IllegalArgumentException("La lista no puede contener objetos nulos");
            }
            pesoNuevos += objeto.getPeso();
        }
        if (getPesoActual() + pesoNuevos > capacidadMaxima) {
            throw new CapacidadExcedidaException("Los nuevos objetos (" + pesoNuevos + ") exceden la capacidad disponible ("
                                    + getPesoActual() + "/" + capacidadMaxima + ")");
        }
        objetos.addAll(nuevosObjetos);
    }

    public boolean quitar(Objeto objeto) {
        return objetos.remove(objeto);
    }

    public int getPesoActual() {
        int pesoTotal = 0;

        for (Objeto objeto : objetos) {
            pesoTotal += objeto.getPeso();
        }

        return pesoTotal;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        if (capacidadMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad máxima debe ser mayor a 0");
        }
        if (capacidadMaxima < getPesoActual()) {
            throw new IllegalArgumentException(
                    "La capacidad maxima no puede ser menor que el peso actual del inventario"
            );
        }
        this.capacidadMaxima = capacidadMaxima;
    }

    public List<Objeto> listarContenido() {
        return Collections.unmodifiableList(objetos);
    }

    /**
     * Extrae todos los objetos antes de destruir el inventario al morir el jugador
     * @return lista con los objetos contenidos
     */
    public List<Objeto> extraerTodosAlDestruir() {
        List<Objeto> caidos = new ArrayList<>(objetos);
        objetos.clear();
        return caidos;
    }
}
