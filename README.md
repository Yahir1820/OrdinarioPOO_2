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
![UML_ExamenPOO.png](documentos/UML_ExamenPOO.png)
