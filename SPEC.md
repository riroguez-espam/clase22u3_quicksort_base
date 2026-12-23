# SPEC — La Línea de Ensamble de Lomuto (`src/`)

GOAL:    El espectador comprende cómo `ParticionadorLomuto.particionar()` reorganiza el arreglo in-place, cómo `QuickSortPivotes` reutiliza esa partición con pivote final vs. central, y qué métricas exactas devuelve `Main.java`.
OUTPUT:  HyperFrames, 1920 x 1080, 30 fps → `Video/quicksort_lomuto_explicacion.mp4`
TIME:    40 s × 30 fps = 1200 frames (sin locución; ritmo visual guiado por transiciones limpias)
LOOK:    Fondo gris pizarra claro `#F4F6F8` (sin gradientes); tinta principal `#0F172A`, tinta secundaria `#475569`, borde de celda `#CBD5E1`;
         único acento azul cobalto `#1D4ED8` (solo para el pivote activo, el intercambio activo y la métrica ganadora), verde esmeralda `#0F766E` únicamente para el estado final ordenado;
         display `Inter` 700, 64 px, tracking `-0.02em`; subtítulos `Inter` 500, 30 px; código/datos `JetBrains Mono` 600, 32 px;
         medio: mesa técnica de trazado (tarjetas con borde sólido `2px solid #CBD5E1`, radio `12px`, sombra `0 8px 24px rgba(15,23,42,0.06)`, sin blur ni vidrio).
OBJECTS: (1) Bloques numéricos de arreglo (`120×120 px`) con índice superior (`0..5`) y punteros `i` / `j` / `pivote`;
         (2) Tarjeta de código fuente real (`ParticionadorLomuto.java`, `QuickSortPivotes.java`) con la línea activa resaltada;
         (3) Consola de salida real de `Main.java` con las 5 líneas exactas de `MetricasQuickSort.resumen()`.
MOTION:  Entrada `power3.out` (12 frames = 0.4 s); desplazamiento de bloques `power2.inOut` (15 frames = 0.5 s); salida `power2.in` (9 frames = 0.3 s); stagger de elementos 3 frames (0.1 s).
SHOTS:
  - Escena 1 (`0–11 s`, frames `0–330`, `escena1_lomuto`):
    Hook en frame 0 con `[18, 7, 25, 4, 15, 10]` en `ParticionadorLomuto.particionar(arr, 0, 5)`.
    Se marca `pivote = 10` (`arr[der]`) y `i = -1`. Se animan las iteraciones clave de `j = 0..4` (`swap(0,1)` con `7`, `swap(1,3)` con `4`) y el intercambio final `swap(2,5)` dejando `pivoteIdx = 2 -> [7, 4, 10, 18, 15, 25]`.
  - Escena 2 (`11–22 s`, frames `330–660`, `escena2_quicksort`):
    `QuickSortPivotes.java`: cómo `ordenar(original, usarPivoteCentral)` copia el arreglo, llama a `particionador.reiniciar()` y ejecuta `quicksort(copia, izq, der)`.
    Contraste directo: con `usarPivoteCentral = false` usa `arr[der]`; con `usarPivoteCentral = true` calcula `medio = izq + (der - izq) / 2` e intercambia `arr[medio] ↔ arr[der]` antes de particionar.
  - Escena 3 (`22–33 s`, frames `660–990`, `escena3_comparacion`):
    Comparación sobre `ordenado = {1, 2, 3, 4, 5, 6, 7, 8}`:
    Pivote final se desbalancea (`comp = 28, intercambios = 0`); pivote central equilibra el árbol (`comp = 13, intercambios = 8`).
    Barras proporcionales de comparaciones (`28` vs `13`) + dato de `aleatorio = {38, 27, 43, 3, 9, 82, 10}` (`comp = 11` final vs `comp = 17` central).
  - Escena 4 (`33–40 s`, frames `990–1200`, `escena4_salida`):
    Retorno de `MetricasQuickSort.resumen()` y salida exacta de `Main.java` en consola, cerrando con la idea clave en una línea (`Mismo Lomuto, pivote central evita O(n²) en arreglos ordenados`).
BANNED:  Fondo oscuro vacío, partículas, neón, gradientes púrpuras/azules, tarjetas de vidrio, "01 / 02" decorativos, 3 tarjetas en fila, logo en esquina, texto que se mueve mientras se lee.
QA:      Verificar snapshots en `t=0.5s` (frame 15), `t=6s` (partición Lomuto), `t=15s` (código QuickSortPivotes), `t=27s` (comparación 28 vs 13), `t=36s` (salida Main.java).
