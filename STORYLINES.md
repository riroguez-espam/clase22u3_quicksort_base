# Storylines — QuickSort (Pivote Final vs. Central) en `src/`

**Idea central:** El mismo arreglo ordenado `[1..8]` pasa de `28` comparaciones a `13` solo cambiando qué elemento se mueve al final antes de particionar con Lomuto.

---

## Opción 1 (Recomendada): La Línea de Ensamble de Lomuto
*Por qué se recomienda:* sigue paso a paso un arreglo real por toda la tubería de `src/` (`ParticionadorLomuto` → `QuickSortPivotes` → `MetricasQuickSort`) y hace visible por qué el pivote central evita el peor caso.

- **Dispositivo y forma:** *El objeto es la explicación* en *una sola toma continua* sobre una mesa de trazado técnica (de `ParticionadorLomuto.java` a `QuickSortPivotes.java` y la consola de `Main.java`).
- **Primeros 2 segundos:** El arreglo `[18, 7, 25, 4, 15, 10]` cae en bloques numerados sobre la mesa mientras el último bloque (`10`) se marca como pivote y `i = -1` aparece a la izquierda.
- **Beats:** `Hook (arreglo [18,7,25,4,15,10] con pivote 10) → Tensión (puntero j recorre e intercambia hasta dejar 10 en índice 2) → Revelación (QuickSortPivotes reutiliza particionar() recursivamente) → Prueba (arreglo ordenado [1..8] con pivote final: 28 comparaciones) → Payoff (pivote central intercambia medio↔der antes de particionar: 13 comparaciones) → Cierre (salida real de Main.java con MetricasQuickSort)`.
- **Look:** Fondo gris pizarra claro (`#F4F6F8`), tipografía técnica geométrica (`Inter` / `JetBrains Mono`), bloques de arreglo con borde limpio y acento azul cobalto (`#1D4ED8`) solo para el pivote activo y la métrica ganadora.
- **Sonido:** Sin locución; títulos grandes y datos reales de `src/` con base rítmica minimalista (si hay fuente de audio) o entrega silenciosa verificada.

---

## Opción 2: Duelo de Pivotes en Pantalla Dividida
- **Dispositivo y forma:** *Antes y después* en *pantalla dividida que colapsa en una*, enfrentando arriba `ordenarPivoteFinal` y abajo `ordenarPivoteCentral` sobre el mismo arreglo `[1, 2, 3, 4, 5, 6, 7, 8]`.
- **Primeros 2 segundos:** La pantalla se parte en dos carriles paralelos con `[1..8]`; ambos llaman a `particionar()` al mismo tiempo, pero el carril inferior intercambia primero `medio (4)` con `der (8)`.
- **Beats:** `Hook (carriles paralelos con [1..8]) → Tensión (pivote final se degrada nivel a nivel hasta 28 comp) → Revelación (el intercambio previo arr[medio] ↔ arr[der] equilibra el árbol) → Prueba (comparación en vivo de aleatorio [38..10] vs ordenado [1..8]) → Payoff (colapso a pantalla única mostrando 28 vs 13 comparaciones) → Cierre (resumen de MetricasQuickSort)`.
- **Look:** Dos bandas contrastadas (blanco `#FFFFFF` vs gris frío `#EEF2F6`), código fuente real de `QuickSortPivotes.java` como marco y barras de progreso proporcionales a `comparaciones` e `intercambios`.
- **Sonido:** Sin locución; ritmo marcado en los intercambios (`swap`) y remate al colapsar los carriles.

---

## Opción 3: El Retorno de `Main.java` (Del Resultado al Código)
- **Dispositivo y forma:** *El resultado primero* con *cadena de objeto a objeto*: empieza en la salida impresa por `Main.java` y retrocede dentro de cada método para explicar de dónde salió cada número.
- **Primeros 2 segundos:** La terminal muestra las 5 líneas exactas de `java -cp out Main` y hace zoom directo sobre `pivoteIdx=2 -> [7, 4, 10, 18, 15, 25]`.
- **Beats:** `Hook (salida real de Main.java) → Tensión (¿por qué pivoteIdx=2 y por qué 28 vs 13?) → Revelación (apertura de ParticionadorLomuto.particionar) → Prueba (traza animada de i, j y comparaciones++ / intercambiar()) → Payoff (salto a QuickSortPivotes y MetricasQuickSort.resumen()) → Cierre (todas las métricas verificadas)`.
- **Look:** Estética de editor/terminal limpia (fondo `#0F172A` solo en consola, transición a lienzo claro `#F8FAFC` para el código), resaltado de sintaxis fiel a Java y tarjetas de retorno `MetricasQuickSort`.
- **Sonido:** Sin locución; clics suaves al entrar cada línea de consola y pulso al conectar cada método.
