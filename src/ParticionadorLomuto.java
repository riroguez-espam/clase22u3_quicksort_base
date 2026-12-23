public class ParticionadorLomuto {
    private int comparaciones = 0;
    private int intercambios = 0;

    public void reiniciar() {
        comparaciones = 0;
        intercambios = 0;
    }

    public int getComparaciones() {
        return comparaciones;
    }

    public int getIntercambios() {
        return intercambios;
    }

    public void intercambiar(int[] arr, int a, int b) {
        if (a != b) {
            int temp = arr[a];
            arr[a] = arr[b];
            arr[b] = temp;
            intercambios++;
        }
    }

    public int particionar(int[] arr, int izq, int der) {
        // Pivote al final del subarreglo
        int pivote = arr[der];
        // Frontera de elementos menores o iguales al pivote
        int i = izq - 1;

        for (int j = izq; j < der; j++) {
            // Contar cada comparacion contra el pivote
            comparaciones++;
            if (arr[j] <= pivote) {
                // Mover elemento menor o igual a la zona izquierda
                i++;
                intercambiar(arr, i, j);
            }
        }

        // Ubicar el pivote en su posicion definitiva
        intercambiar(arr, i + 1, der);
        return i + 1;
    }
}
