package unl.edu.cc.metodos_ordenacion;

public class Ordenacion{

    public int[] burbuja(int[] arreglo) {
        int temporal;
        for (int i = 1; i < arreglo.length; i++) {
            for (int j = 0; j < arreglo.length - i; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    temporal = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temporal;
                }
            }
        }
        return arreglo;
    }


    public static void ordenamientoInsercion(int[] arreglo) {
        for (int i = 1; i < arreglo.length; i++) {
            int valorActual = arreglo[i];
            int indiceAnterior = i - 1;
            while (indiceAnterior >= 0 && arreglo[indiceAnterior] > valorActual) {
                arreglo[indiceAnterior + 1] = arreglo[indiceAnterior];
                indiceAnterior--;
            }
            arreglo[indiceAnterior + 1] = valorActual;
        }
    }

    public void mergeSort(int[] arreglo, int izquierda, int derecha) {
        if (izquierda < derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            mergeSort(arreglo, izquierda, medio);
            mergeSort(arreglo, medio + 1, derecha);
            mezclar(arreglo, izquierda, medio, derecha);
        }
    }

    private void mezclar(int[] arreglo, int izquierda, int medio, int derecha) {
        // Tamaños de los subarreglos
        int tamanoIzquierdo = medio - izquierda + 1;
        int tamanoDerecho = derecha - medio;

        // Arreglos temporales
        int[] izquierdoTemp = new int[tamanoIzquierdo];
        int[] derechoTemp = new int[tamanoDerecho];

        // Copiar datos
        System.arraycopy(arreglo, izquierda, izquierdoTemp, 0, tamanoIzquierdo);
        System.arraycopy(arreglo, medio + 1, derechoTemp, 0, tamanoDerecho);

        // Mezclar
        int i = 0, j = 0, k = izquierda;
        while (i < tamanoIzquierdo && j < tamanoDerecho) {
            if (izquierdoTemp[i] <= derechoTemp[j]) {
                arreglo[k] = izquierdoTemp[i];
                i++;
            } else {
                arreglo[k] = derechoTemp[j];
                j++;
            }
            k++;
        }

        while (i < tamanoIzquierdo) arreglo[k++] = izquierdoTemp[i++];
        while (j < tamanoDerecho) arreglo[k++] = derechoTemp[j++];
    }


    public void quicksort(int[] arreglo, int indiceInferior, int indiceSuperior) {
        if (indiceInferior < indiceSuperior) {
            int posicionPivote = particionar(arreglo, indiceInferior, indiceSuperior);
            quicksort(arreglo, indiceInferior, posicionPivote - 1);
            quicksort(arreglo, posicionPivote + 1, indiceSuperior);
        }
    }

    protected int particionar(int[] arreglo, int indiceInferior, int indiceSuperior) {
        int pivote = arreglo[indiceSuperior];
        int i = indiceInferior;
        for (int j = indiceInferior; j <= indiceSuperior; j++) {
            if (arreglo[j] < pivote) {
                int temporal = arreglo[i];
                arreglo[i] = arreglo[j];
                arreglo[j] = temporal;
                i++;
            }
        }
        int temporal = arreglo[i];
        arreglo[i] = arreglo[indiceSuperior];
        arreglo[indiceSuperior] = temporal;
        return i;
    }
    public void stack (){

    } 
}

