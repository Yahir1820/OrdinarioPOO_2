# Examen POO - Ordinario
## Segunda Oportunidad

Nombre: Alan Yahir Tejeda Jiménez  
Matricula: S25018113

--- 

## Sección 1: Análisis de problemática

### a) Clasificación de términos

| Término | Clase / Atributo / Método | Justificación (si es ambiguo) |
|---|---|---|
| Jugador | Clase (abstracta)| puede ser la clase abstracta padre de Jugador y Enemigo (aunque no se meciona que así sea en la lectura)|
| Nombre | Atributo | |
| Daño | Atributo / método| puede ser el atributo de daño del arma o el método de recibirDaño()|
| Equipo | Clase |  |
| Poción | Clase |  |
| Mazmorra | Clase | |
| Fuerza | Atributo |  |
| Historial | Clase / Atributo| pueder ser una clase propia o un atributo de Mazmorra |
| Enemigo | Clase (abstracta) |  |
| Capacidad | Atributo| |

### b) Jerarquía entre Personaje y Enemigo
Sí, propondría la clase abstracta Personaje como padre de Jugador y Enemigo, quedando Jugador y Enemigo igual como abstracto para que sean padres de las clases de los tipos de Jugadores (guerrero, mago y arquero) y de Enemigos (orco y dragón).   
El criterio de herencia sería "es un", ya que un Jugador **es un** Personaje, al igual que Enemigo **es un** Personaje, además tanto Jugador como Enemigo comparten los atributos de **nombre**, **vidaActual**, **vidaMaxima**, **nivel** y los métodos de `recibirDano()` y `estaVivo()`. 

### c) Ambigüedad del enunciado
1. Ambigüedad 1: La lectura indica que al morir un personaje su inventario desaparece y "los objetos que contenía caen al suelo del mapa", pero no especifica que haya un Mapa o que pasa después con esos objetos.
2. Ambiguedad 2: Menciona que las armas tienen un daño base, pero en las fórmulas de ataque solo se mencionan fuerza, maná/poder mágico y puntería/flechas.

## Sección 2: Diagrama UML
![UML_ExamenPOO_CronicasEbano.png](docs/uml/UML_ExamenPOO_CronicasEbano.png)


## Sección 3: Implementación en Java

### Estructura

```text
ExamenPOO_SegundaOportunidad/
├── README.md
├── docs/
│   ├── capturas/
│   ├── uml/
└── src/
    ├── main/java/
    │   ├── combate/
    │   │   ├── Equipo.java
    │   │   ├── Mazmorra.java
    │   │   └── RegistroCombate.java
    │   ├── excepciones/
    │   │   ├── CapacidadExcedidaException.java
    │   │   └── EquipoLlenoException.java
    │   ├── juego/
    │   │   └── Main.java
    │   ├── objetos/
    │   │   ├── Arma.java
    │   │   ├── Inventario.java
    │   │   ├── Objeto.java
    │   │   └── Pocion.java
    │   └── personajes/
    │       ├── Arquero.java
    │       ├── Dragon.java
    │       ├── Enemigo.java
    │       ├── Guerrero.java
    │       ├── Jugador.java
    │       ├── Mago.java
    │       ├── Orco.java
    │       └── Personaje.java
    └── test/java/
        ├── combate/
        │   ├── EquipoTest.java
        │   └── MazmorraTest.java
        ├── objetos/
        │   ├── InventarioTest.java
        │   └── PocionTest.java
        └── personajes/
            └── AtaqueTest.java
```

### Decisiones de diseño 
- **Herencia:** `Jugador` y `Enemigo` comparten atributos y comportamiento mediante `Personaje`, que permite combate polimórfico.
- **Encapsulamiento:** Solo `Jugador` puede curarse; las entidades validan sus atributos mediante setters.
- **Composición:** Cada jugador crea su inventario. Al morir, lo pierde, desequipa su arma y deja caer sus objetos en la mazmorra.
- **Agregación:** Los objetos existen independientemente del inventario y la mazmorra.
- **Equipo:** Admite hasta tres jugadores. Cambiar de equipo los mueve; disolverlo libera a sus integrantes.
- **Mazmorra:** Asocia un equipo y enemigos, y guarda un historial inmutable de combate. Sus listas públicas son de solo lectura.
- **Polimorfismo:** `Arma` y `Pocion` implementan `Objeto.usar(Jugador)` con efectos distintos.
- Los jugadores derrotados permanecen en el equipo hasta que se disuelve, pero no pueden combatir ni usar objetos.


### Sobrecargas de método
- `Personaje.atacar(Personaje objetivo)` y `Personaje.atacar(Personaje objetivo, int bonusDano)` (permite atacar con daño normal o aplicando un modificador de daño adicional).
- `Inventario.agregar(Objeto objeto)` y `Inventario.agregar(List<Objeto> nuevosObjetos)` (permite guardar un objeto individual o un lote completo verificando que el peso total no exceda la capacidad máxima).

### Reglas de la mazmorra (partida)

En cada ronda (`ejecutarRonda()`), primero cada `Jugador` vivo ataca al primer `Enemigo` vivo de la lista (`primerEnemigoVivo()`), y después cada `Enemigo` vivo ataca al `Jugador` vivo con menos puntos de vida (`jugadorDebilitado()`). Cada acción ofensiva se registra en el historial.

La mazmorra termina (`finalizarMazmorra()`) cuando mueren todos los enemigos (`!hayEnemigosVivos()`) o cuando muere todo el equipo (`!equipo.tieneVivos()`). Al finalizar, se desvincula la mazmorra de los jugadores y se disuelve el equipo (`equipo.disolver()`) sin eliminar a los jugadores sobrevivientes.

### Pruebas unitarias
#### Prueba unitaria 1: Ataque de cada subtipo y agotamiento de recursos (`ataquesYAgotaRecursos`)
Verifica las fórmulas de ataque de `Guerrero`, `Mago`, `Arquero`, `Orco` y `Dragon`, comprobando que el Dragón cause más daño que el Orco y que el Mago y el Arquero devuelvan `0` de daño cuando se quedan sin maná o sin flechas.
![prueba_unitaria_1.png](docs/capturas/prueba_unitaria_1.png)

#### Prueba unitaria 2: Control de vida mínima/máxima y consumo de poción (`curarHastaElMaximoYSeConsume`)
Comprueba que `recibirDano` nunca deje la vida por debajo de `0`, y que al usar una `Pocion` la vida no supere `vidaMaxima` y el objeto se elimine del inventario.
![prueba_unitaria_2.png](docs/capturas/prueba_unitaria_2.png)

#### Prueba unitaria 3: Capacidad máxima de inventario y caída de objetos al morir (`rechazaExcesoYDejaCaerObjetosAlMorir`)
Valida que el `Inventario` lance `CapacidadExcedidaException` al superar el peso máximo y que, cuando un `Jugador` muere, su inventario pase a `null` mientras sus objetos caen al suelo de la `Mazmorra`.
![prueba_unitaria_3.png](docs/capturas/prueba_unitaria_3.png)

#### Prueba unitaria 4: Límite de integrantes, cambio y disolución de equipo (`limitaMiembrosPermiteCambioYSeDisuelve`)
Verifica que `Equipo` rechace al cuarto jugador con `EquipoLlenoException`, permita cambiar a un miembro de equipo automáticamente y conserve vivos a los jugadores al disolverse.
![prueba_unitaria_4.png](docs/capturas/prueba_unitaria_4.png)

#### Prueba unitaria 5: Registro del historial de combates (`registraElAtaqueEnElHistorial`)
Comprueba que la `Mazmorra` ejecute el combate y almacene en `RegistroCombate` el atacante, el objetivo, el daño infligido y la vida restante.
![prueba_unitaria_5.png](docs/capturas/prueba_unitaria_5.png)

### Consola

### 1. Cargar personajes, objetos y excepción de capacidad
![consola_1](docs/capturas/consola_1.png)

#### 2. Equipo, Mazmorra y excepción de equipo máximo
![consola_2](docs/capturas/consola_2.png)

#### 3. Combate en Mazmorra
![consola_3](docs/capturas/consola_3.png)

#### 4. Fin de Mazmorra
![consola_4](docs/capturas/consola_4.png)

#### 5. Disolución de equipo y reasignación de sobrevivientes
![consola_5](docs/capturas/consola_5.png)

#### 6. Historial de combates
![consola_6](docs/capturas/consola_6.png)


## Video

[Video examen](https://uvmx-my.sharepoint.com/:v:/g/personal/zs25018113_estudiantes_uv_mx/IQAqVwPtS6GDTJmoPuwnjb38AfPZbBf4QOLnymfmyUECSrg?e=Pc2Yz9)