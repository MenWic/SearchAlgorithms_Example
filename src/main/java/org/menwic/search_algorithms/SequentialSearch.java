package org.menwic.search_algorithms;

/**
 * Implementación del algoritmo de búsqueda secuencial (lineal). Recorre cada
 * elemento del arreglo hasta encontrar el valor buscado o llegar al final de la
 * lista. Devuelve un objeto SearchResult con la posición encontrada (o -1), el
 * número de comparaciones realizadas y el tiempo total de ejecución en
 * nanosegundos.
 */
public class SequentialSearch {

    private SequentialSearch() {
        // Evitar instanciación
    }

    /**
     * Realiza la búsqueda secuencial de un objetivo en el arreglo especificado.
     *
     * @param arr Arreglo en el que se realiza la búsqueda
     * @param target Valor que se busca
     * @return Un SearchResult con índice, comparaciones y tiempo
     */
    public static SearchResult search(int[] arr, int target) {
        long start = System.nanoTime();
        int comparisons = 0;
        
        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                long end = System.nanoTime();
                return new SearchResult(i, comparisons, end - start);
            }
        }
        
        long end = System.nanoTime();
        return new SearchResult(-1, comparisons, end - start);
    }
}
