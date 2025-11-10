package org.menwic.search_algorithms;

/**
 * Implementación del algoritmo de búsqueda binaria. Este algoritmo requiere un
 * arreglo ordenado previamente. Si se utiliza sobre un arreglo desordenado, el
 * resultado puede no ser correcto. La búsqueda binaria tiene complejidad O(log
 * n), por lo que es muy eficiente en listas grandes ordenadas.
 */
public class BinarySearch {

    private BinarySearch() {
        // Evitar instanciación
    }

    /**
     * Realiza la búsqueda binaria de un objetivo en el arreglo especificado. No
     * modifica el arreglo, por lo que se asume que ya está ordenado en orden
     * ascendente.
     *
     * @param arr Arreglo ordenado en el que se realiza la búsqueda
     * @param target Valor que se busca
     * @return Un SearchResult con índice, comparaciones y tiempo
     */
    public static SearchResult search(int[] arr, int target) {
        long start = System.nanoTime();
        int comparisons = 0;
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            comparisons++;
            int mid = (left + right) >>> 1;
            int value = arr[mid];
            if (value == target) {
                long end = System.nanoTime();
                return new SearchResult(mid, comparisons, end - start);
            } else if (target < value) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        long end = System.nanoTime();
        return new SearchResult(-1, comparisons, end - start);
    }
}
