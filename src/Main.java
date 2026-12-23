import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        ParticionadorLomuto particionador = new ParticionadorLomuto();
        QuickSortPivotes qs = new QuickSortPivotes(particionador);

        int[] muestra = {18, 7, 25, 4, 15, 10};
        particionador.reiniciar();
        int idxPivote = particionador.particionar(muestra, 0, muestra.length - 1);
        System.out.println("Particion [18,7,25,4,15,10]: pivoteIdx=" + idxPivote
                + " -> " + Arrays.toString(muestra));

        int[] aleatorio = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("Aleatorio pivote final  : " + qs.ordenarPivoteFinal(aleatorio).resumen());
        System.out.println("Aleatorio pivote central: " + qs.ordenarPivoteCentral(aleatorio).resumen());

        int[] ordenado = {1, 2, 3, 4, 5, 6, 7, 8};
        System.out.println("Ordenado pivote final   : " + qs.ordenarPivoteFinal(ordenado).resumen());
        System.out.println("Ordenado pivote central : " + qs.ordenarPivoteCentral(ordenado).resumen());
    }
}
