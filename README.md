# Proyecto Base Sesion 22 — QuickSort (Pivote Final vs Central) y Skill Externa HyperFrames (EDA)

**Asignatura:** Estructuras de Datos y Algoritmos (`CDS-0202`) • Unidad 3  
**Docente:** Ing. Luiggi Alexander Jalca Saltos

Completa los **2 bloques `TODO`** dentro de `src/`, responde los **2 ejercicios sencillos de preguntas** de `guia_ta_quicksort_skill_eda_clase22.md` (incluida en la raiz; la tabla Lomuto ya viene resuelta como guia) y genera un **video `.mp4` con sonido** dentro de `Video/` usando la Skill externa **HyperFrames**.

- `TODO 1` (`src/ParticionadorLomuto.java`): particionamiento *in-place* Lomuto contando comparaciones e intercambios.
- `TODO 2` (`src/QuickSortPivotes.java`): `ordenarPivoteFinal` y `ordenarPivoteCentral`.

## 1. Compilar y ejecutar Java
```bash
javac -d out src/*.java
java -cp out Main
```

## 2. Instalar la Skill externa HyperFrames (`skills.sh`)
Fuente oficial: https://www.skills.sh/heygen-com/hyperframes/hyperframes

Desde la raiz de este proyecto, ejecuta:
```bash
npx skills add heygen-com/hyperframes --skill hyperframes
```
*(Tambien puedes usar `npx skills add heygen-com/hyperframes` y seleccionar **Core Skills**).*  
Despues **abre una sesion de chat nueva** en tu IDE para que se cargue la Skill.

## 3. Prompt de ejemplo para generar tu video con sonido en `Video/`
Copia y pega este prompt en tu agente (en el IDE puedes referenciar directamente `@Video` y `@src`):

```text
En la carpeta Video/ de este proyecto crea un video .mp4 con sonido (musica de fondo y/o efectos de audio sincronizados) que explique los conceptos del algoritmo QuickSort, el particionamiento Lomuto y la comparacion entre pivote final y pivote central aplicados en src/. No leas otros codigos ni proyectos externos; analiza unicamente los archivos presentes dentro de la carpeta de este proyecto (src/). Usa la skill de hyperframes.
```

> **Recomendacion:** apunta a un video conciso de **30 a 60 segundos con sonido** para que el archivo `.mp4` dentro de `Video/` pueda subirse sin problemas a GitHub (limite de 100 MB por archivo). Si supera ese peso, coloca el enlace de Drive en este `README.md` y en el informe PDF.

## 4. Entrega en GitHub y Moodle
Sube tu codigo completado y tu carpeta `Video/` (con el `.mp4` generado o el enlace en caso de superar 100 MB) directamente a tu **repositorio publico de GitHub** y envia tu informe PDF (usando **`Plantilla_Informe_Practica_Con_IA_ESPAM.docx`**, secciones `1.`–`5.3` con `4.1`–`4.6` y Conclusiones/Recomendaciones en el punto `5`) en Moodle. La instalacion, ejecucion de la Skill `hyperframes` y el video `.mp4` con sonido se revisan y califican mediante **capturas de pantalla en el documento**.
