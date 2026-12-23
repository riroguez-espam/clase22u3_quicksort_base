# Guia de Trabajo Autonomo (TA — 1.0h) y Skill Externa HyperFrames — Sesion 22: EDA

**Asignatura:** Estructuras de Datos y Algoritmos (`CDS-0202`)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos  
**Fecha de Sesion:** Miercoles `23/12/2026` (`17:00 – 19:00` • 2 horas)  
**Actividad SGA:** Resolucion de problemas o ejercicios — Particionamiento in-place y eleccion de pivote en QuickSort

---

## Parte 1 — Guía Visual y 2 Ejercicios Sencillos de Preguntas (Responder en el informe)

### Tabla guía resuelta — Traza de Particion Lomuto (solo referencia)
Considera el arreglo **`[18, 7, 25, 4, 15, 10]`** tomando el ultimo elemento (`10`) como pivote. Esta tabla **ya esta resuelta como guia visual** (no es necesario llenarla ni copiarla):

| `j` | `arr[j]` | ¿`arr[j] <= 10`? | Nuevo `i` | Intercambio realizado | Estado parcial del arreglo |
| :-: | :-: | :-: | :-: | :--- | :--- |
| `0` | `18` | No | `-1` | Ninguno | `[18, 7, 25, 4, 15, 10]` |
| `1` | `7` | Si | `0` | `swap(0, 1)` | `[7, 18, 25, 4, 15, 10]` |
| `2` | `25` | No | `0` | Ninguno | `[7, 18, 25, 4, 15, 10]` |
| `3` | `4` | Si | `1` | `swap(1, 3)` | `[7, 4, 25, 18, 15, 10]` |
| `4` | `15` | No | `1` | Ninguno | `[7, 4, 25, 18, 15, 10]` |
| Final | Pivote `10` | Colocar en `i + 1 = 2` | `2` | `swap(2, 5)` | `[7, 4, 10, 18, 15, 25]` |

- **Indice definitivo del pivote:** `2`

### Ejercicio 1 — Pivote Final vs Pivote Central en Entrada Ordenada
Para el arreglo ya ordenado **`[1, 2, 3, 4, 5, 6]`**, responde de forma breve en la **Seccion 2** de tu informe:
1. Con **pivote final**, ¿en que tamaños quedan los subarreglos tras la primera particion?
2. Con **pivote central** (intercambiando primero el elemento medio con el final), ¿en que tamaños quedan ambos subarreglos?
3. ¿Cual de las dos estrategias mantiene un arbol mas equilibrado?

### Ejercicio 2 — Preguntas Cortas de Analisis
Responde de forma breve y clara en la **Seccion 2** de tu documento:
1. ¿Por que se dice que QuickSort ordena *in-place* a diferencia de MergeSort?
2. ¿Que ocurre con la complejidad temporal de QuickSort cuando el pivote divide el arreglo de forma muy desbalanceada en cada nivel?
3. ¿Por que QuickSort clasico no garantiza estabilidad cuando intercambia elementos a distancia?
4. ¿En que tipo de escenarios practicos conviene preferir MergeSort sobre QuickSort?

---

## Parte 2 — Practica en Java (`2 TODO`) y Skill Externa HyperFrames (Video `.mp4` con sonido)

Completa primero los **2 bloques `TODO`** en `src/`:
1. **`TODO 1` (`src/ParticionadorLomuto.java`):** implementar `particionar(arr, izq, der)` contando comparaciones e intercambios.
2. **`TODO 2` (`src/QuickSortPivotes.java`):** implementar `ordenarPivoteFinal(original)` y `ordenarPivoteCentral(original)`.

Luego incorpora en tu proyecto la **Skill desarrollada por terceros `hyperframes`** desde `skills.sh`:
- Enlace oficial: https://www.skills.sh/heygen-com/hyperframes/hyperframes
1. En la raiz de tu proyecto, ejecuta:
   ```bash
   npx skills add heygen-com/hyperframes --skill hyperframes
   ```
   *(O ejecuta `npx skills add heygen-com/hyperframes` y selecciona **Core Skills**).*
2. Abre un **chat nuevo** en tu IDE para que el agente cargue la Skill `hyperframes`.
3. Ejecuta el siguiente **prompt de ejemplo** (puedes referenciar `@Video` y `@src` directamente en el chat):
   ```text
   En la carpeta Video/ de este proyecto crea un video .mp4 con sonido (musica de fondo y/o efectos de audio sincronizados) que explique los conceptos del algoritmo QuickSort, el particionamiento Lomuto y la comparacion entre pivote final y pivote central aplicados en src/. No leas otros codigos ni proyectos externos; analiza unicamente los archivos presentes dentro de la carpeta de este proyecto (src/). Usa la skill de hyperframes.
   ```
4. Recomendacion: genera un video breve (~30–60 s) **con sonido** para facilitar su subida en `Video/` dentro de GitHub (limite 100 MB por archivo). Si supera ese limite, incluye el enlace de Drive en tu `README.md` y en el informe.

> **IMPORTANTE (Calificacion):** La instalacion y ejecucion de la **Skill `hyperframes`** y la reproduccion del video `.mp4` **con sonido** generado en `Video/` **se revisan y califican mediante capturas de pantalla nitidas incluidas en tu informe PDF**.

---

## Parte 3 — Que Incluir en la Plantilla del Informe y Entregables

Descarga **`Plantilla_Informe_Practica_Con_IA_ESPAM.docx`** (adjunta en la tarea de Moodle), completala, exportala a **PDF** (`Apellido_Nombre_Taller_S22_EDA.pdf`) respetando el orden exacto de sus 5 secciones:
- **Seccion 1:** Objetivo de la practica.
- **Seccion 2:** Respuestas a los **2 ejercicios sencillos de preguntas** (Ejercicio 1 y Ejercicio 2 de la Parte 1).
- **Seccion 3:** Capturas de pantalla de la ejecucion Java en consola **y** capturas de instalacion/ejecucion de la **Skill `hyperframes`** y del video `.mp4` con sonido reproducido desde `Video/`.
- **Seccion 4 (`4.1`–`4.6`):** Los **6 puntos obligatorios de Declaracion Etica y Uso de IA** solicitados por la ESPAM MFL.
- **Seccion 5 (`5.1`–`5.3`):** Conclusiones (`5.1`), recomendaciones (`5.2`) y enlace a tu **repositorio publico de GitHub** (`5.3` — sesion de 2 horas: subida directa de los archivos Java y la carpeta `Video/` con el `.mp4` o enlace si supera 100 MB).

**Plazo de entrega en Moodle:** `Domingo 27/12/2026 — 23:59`.
