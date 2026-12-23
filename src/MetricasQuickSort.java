import java.util.Arrays;

public class MetricasQuickSort {
    private final int[] datosOrdenados;
    private final int comparaciones;
    private final int intercambios;

    public MetricasQuickSort(int[] datosOrdenados, int comparaciones, int intercambios) {
        this.datosOrdenados = datosOrdenados;
        this.comparaciones = comparaciones;
        this.intercambios = intercambios;
    }

    public int[] getDatosOrdenados() {
        return datosOrdenados;
    }

    public int getComparaciones() {
        return comparaciones;
    }

    public int getIntercambios() {
        return intercambios;
    }

    public String resumen() {
        return Arrays.toString(datosOrdenados)
                + " | comp=" + comparaciones
                + ", intercambios=" + intercambios;
    }
}
