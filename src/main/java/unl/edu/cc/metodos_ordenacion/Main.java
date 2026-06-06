package unl.edu.cc.metodos_ordenacion;

import java.util.Arrays;
import java.util.Random;

public class Main {
    private static int[] generarArregloAleatorio(int tamanio) {
        Random rand = new Random();
        int[] arr = new int[tamanio];
        for (int i = 0; i < tamanio; i++) {
            arr[i] = rand.nextInt(9000000);
        }
        return arr;
    }

    public static void main(String[] args) {
        Ordenacion ordenamiento = new Ordenacion();

        int[] arregloBurbuja = generarArregloAleatorio(20);
        int[] arregloInsercion = generarArregloAleatorio(20);
        int[] arregloMerge = generarArregloAleatorio(20000);
        int[] arregloQuick = generarArregloAleatorio(20000);

        // BURBUJA
        System.out.println("\nMÉTODO BURBUJA");
        System.out.println("\nArreglo desordenado:  " + Arrays.toString(arregloBurbuja));
        ordenamiento.burbuja(arregloBurbuja);
        System.out.println("\nrreglo ordenado: " + Arrays.toString(arregloBurbuja));

        // INSERCIÓN
        System.out.println("\nMÉTODO INSERCIÓN");
        System.out.println("Arreglo desordenado:  " + Arrays.toString(arregloInsercion));
        Ordenacion.ordenamientoInsercion(arregloInsercion);
        System.out.println("Arreglo ordenado: " + Arrays.toString(arregloInsercion));

        // MERGE SORT
        System.out.println("\nMÉTODO MERGESORT");
        System.out.println("\nArreglo desordenado:  " + Arrays.toString(arregloMerge));
        ordenamiento.mergeSort(arregloMerge, 0, arregloMerge.length - 1);
        System.out.println("\nArreglo ordenado: " + Arrays.toString(arregloMerge));

        // QUICKSORT
        System.out.println("\nMÉTODO QUICKSORT");
        System.out.println("\nArreglo desordenado:  " + Arrays.toString(arregloQuick));
        ordenamiento.quicksort(arregloQuick, 0, arregloQuick.length - 1);
        System.out.println("\nArreglo ordenado: " + Arrays.toString(arregloQuick));
    }
}