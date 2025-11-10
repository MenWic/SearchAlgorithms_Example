package org.menwic.search_algorithms;

/**
 * Clase que representa el resultado de una búsqueda. Almacena la posición del
 * elemento encontrado (o -1 si no se encuentra), el número de comparaciones
 * realizadas durante la búsqueda y el tiempo total de ejecución medido en
 * nanosegundos.
 */
public class SearchResult {

    private final int index;
    private final int comparisons;
    private final long durationNs;

    public SearchResult(int index, int comparisons, long durationNs) {
        this.index = index;
        this.comparisons = comparisons;
        this.durationNs = durationNs;
    }

    /**
     * Índice del elemento encontrado en el arreglo, o -1 si el elemento no
     * existe.
     */
    public int getIndex() {
        return index;
    }

    /**
     * Número de comparaciones realizadas durante la búsqueda.
     */
    public int getComparisons() {
        return comparisons;
    }

    /**
     * Duración de la búsqueda en nanosegundos.
     */
    public long getDurationNs() {
        return durationNs;
    }
}
