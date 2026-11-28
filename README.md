# Evaluación 2 – Programación Orientada a Objetos (Java)

Prueba de POO del programa **Desarrolla+ Colombia** (ADA + MercadoLibre). Tres problemas independientes que se
desarrollaron en **Eclipse IDE** y se versionaron con **Git/GitHub**.

## Contenido

| Problema | Paquete | Clases | Conceptos aplicados |
|----------|---------|--------|---------------------|
| A. Reservas de un coworking | `evaluacion_2.ej1` | `Sala`, `Reserva`, `Coworking`, `MainCoworking` | TAD, constructores, `this`, relación entre clases, `ArrayList`, métodos con validación |
| B. Tarjeta de transporte | `evaluacion_2.ej2` | `Viaje`, `TarjetaTransporte`, `MainTarjeta` | Encapsulamiento, get/set con reglas, métodos `private`, copia defensiva |
| C. Arena de combate | `evaluacion_2.ej3` | `Personaje`, `Guerrero`, `Mago`, `Arquero`, `Arena`, `MainArena` | Herencia, clase abstracta, sobrescritura, sobrecarga, polimorfismo |

Los `main` de cada problema vienen dados por el enunciado y su lógica no se modifica.

## Estructura del repositorio

```
evaluacion-2/
├── .gitignore
├── README.md
└── src/
    └── evaluacion_2/
        ├── ej1/   Sala, Reserva, Coworking, MainCoworking
        ├── ej2/   Viaje, TarjetaTransporte, MainTarjeta
        └── ej3/   Personaje, Guerrero, Mago, Arquero, Arena, MainArena
```

El repositorio solo guarda el código fuente (`src`). Los archivos propios de Eclipse
(`.project`, `.classpath`, `.settings/`, `bin/`) están en el `.gitignore`, así que se
generan en cada equipo.

## Requisitos

- JDK 17 o superior (se probó con JDK 21).
- Eclipse IDE for Java Developers (incluye EGit, el soporte de Git).
- Cuenta de GitHub.

## Abrir el proyecto en Eclipse

1. **Clonar el repositorio**
   - `Window > Perspective > Open Perspective > Other... > Git`.
   - En *Git Repositories* elegir **Clone a Git repository**.
   - URI: `https://github.com/Ehx-i/evaluacion-2.git` y finalizar.
2. **Crear el proyecto Java sobre la carpeta clonada**
   - `File > New > Java Project`.
   - Nombre: `evaluacion-2`.
   - Desmarcar **Use default location** y apuntar a la carpeta donde se clonó el repositorio.
   - Verificar que Eclipse detecte `src` como carpeta de código fuente y finalizar.
   - Eclipse crea `.project` y `.classpath`, que el `.gitignore` deja fuera del repositorio.
3. **Comprobar el JRE**: `clic derecho en el proyecto > Properties > Java Build Path > Libraries`
   debe mostrar un JRE 17 o superior.

## Ejecutar cada problema

Clic derecho sobre el `Main` correspondiente > `Run As > Java Application`.

| Problema | Clase a ejecutar |
|----------|------------------|
| A | `evaluacion_2.ej1.MainCoworking` |
| B | `evaluacion_2.ej2.MainTarjeta` |
| C | `evaluacion_2.ej3.MainArena` |

Luego comparar la consola con la **salida esperada** del enunciado.

### Separador decimal en el problema A

Con Eclipse en español de Colombia, el reporte puede mostrar `33,3%` en lugar de `33.3%`.
Es solo la configuración regional, no un error del código. Para ver la salida idéntica al
enunciado sin tocar el `main`:

1. `Run > Run Configurations...`, elegir `MainCoworking`.
2. Pestaña **Arguments**, en *VM arguments* escribir:
   `-Duser.language=en -Duser.country=US`
3. `Apply` y `Run`.

## Flujo de trabajo con Git en Eclipse

El trabajo se hizo en una rama aparte y se integró a `main` con un Pull Request.

1. **Crear rama**: `clic derecho en el proyecto > Team > Switch To > New Branch...` (rama `manu`).
2. **Confirmar cambios (commit)**:
   - `Window > Show View > Git Staging`.
   - Pasar los archivos de *Unstaged* a *Staged*.
   - Escribir un mensaje claro y pulsar **Commit**.
3. **Subir (push)**: `Team > Push Branch 'manu'`.
4. **Integrar**: abrir un Pull Request en GitHub de `manu` hacia `main` y hacer *Merge*.
5. **Actualizar `main` local**: `Team > Switch To > main` y luego `Team > Pull`.

### Historial de commits

| Commit | Contenido |
|--------|-----------|
| `inicializando` | `.gitignore` y archivo base |
| `ejercicio 1` | `Sala`, `Reserva`, `Coworking`, `MainCoworking` |
| `ejercicio 2` | `Viaje`, `TarjetaTransporte`, `MainTarjeta` |
| `ejercicio 3` | `Personaje`, `Guerrero`, `Mago`, `Arquero`, `Arena`, `MainArena` |
| Merge PR #1 | Integración de la rama `manu` en `main` |

El desarrollo se integró por problema: un commit por ejercicio, en la rama `manu`, y luego se
fusionó a `main` con un Pull Request.

### Convención de mensajes recomendada

Formato `tipo(alcance): descripción corta`:

- `feat(ej1): agrega Sala y Reserva con TAD`
- `feat(ej2): agrega TarjetaTransporte con pregunta escrita`
- `fix(ej3): corrige daño del Guerrero con escudo`
- `docs: actualiza README`

### Recomendación para próximos trabajos

Aunque aquí se hizo un commit por ejercicio, en trabajos futuros conviene un historial más
granular:

- Un commit al terminar cada clase o cada grupo pequeño de clases, por ejemplo
  `feat(ej2): agrega TarjetaTransporte`.
- Mensajes cortos y descriptivos con el formato `tipo(alcance): descripción`.
- Revisar la vista **Git Staging** antes de cada commit para incluir solo lo necesario.
- No reescribir el historial (rebase o force push) en un repositorio que ya se entregó.

## Decisiones de diseño

- **Encapsulamiento**: todos los atributos son `private`; solo las constantes son `public static final`.
- **Problema A**: `reservar` valida en el orden del enunciado (sala, horario, capacidad, cruce) y solo agrega la reserva si ninguna existente se cruza. `salaMasRentable` reutiliza `ingresosSala` y desempata con la primera agregada.
- **Problema B**: no existen `setSaldo`, `setCodigo`, `setViajes` ni `setEmergenciaUsada`; el saldo solo cambia con `recargar` y `pagarViaje`. `getViajes()` devuelve una copia, y un viaje rechazado no se registra.
- **Problema C**: `Arena` resuelve el combate solo con `atacar` sobre `Personaje`, sin `instanceof`, sin comparar `getTipo()` y sin casting. El bloque de turno se reutiliza para ambos equipos con `turno(atacantes, defensores)` y `buscarPrimerVivo`.

## Notas

- Los textos de consola no llevan tildes, como pide el enunciado.
- `Personaje.recibirDanio` devuelve el daño completo aunque supere la vida restante; la vida nunca baja de 0.
