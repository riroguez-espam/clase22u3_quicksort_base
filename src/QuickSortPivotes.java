import java.util.Arrays;

public class QuickSortPivotes {
    private final ParticionadorLomuto particionador;

    public QuickSortPivotes(ParticionadorLomuto particionador) {
        this.particionador = particionador;
    }

    public MetricasQuickSort ordenarPivoteFinal(int[] original) {
        return ordenar(original, false);
    }

    public MetricasQuickSort ordenarPivoteCentral(int[] original) {
        return ordenar(original, true);
    }

    private MetricasQuickSort ordenar(int[] original, boolean usarPivoteCentral) {
        // Copiar el arreglo para no modificar el original
        int[] copia = Arrays.copyOf(original, original.length);
        // Reiniciar contadores antes de cada ejecucion
        particionador.reiniciar();
        if (copia.length > 1) {
            quicksort(copia, 0, copia.length - 1, usarPivoteCentral);
        }
        return new MetricasQuickSort(
                copia,
                particionador.getComparaciones(),
                particionador.getIntercambios()
        );
    }

    private void quicksort(int[] arr, int izq, int der, boolean usarPivoteCentral) {
        // Caso base: subarreglo de 0 o 1 elemento
        if (izq >= der) {
            return;
        }
        if (usarPivoteCentral) {
            // Mover el elemento central al final para usarlo como pivote
            int medio = izq + (der - izq) / 2;
            particionador.intercambiar(arr, medio, der);
        }
        // Particionar y obtener el indice definitivo del pivote
        int idxPivote = particionador.particionar(arr, izq, der);
        // Ordenar recursivamente los subarreglos izquierdo y derecho
        quicksort(arr, izq, idxPivote - 1, usarPivoteCentral);
        quicksort(arr, idxPivote + 1, der, usarPivoteCentral);
    }
}
