/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package org.menwic.search_algorithms;

import java.util.Random;
import java.util.Scanner;

/**
 * Clase principal que ejecuta algoritmos de búsqueda sobre distintos escenarios
 * para comparar su rendimiento. El usuario puede elegir mediante menú
 * interactivo si desea ejecutar la búsqueda secuencial o la búsqueda binaria.
 * Para cada algoritmo se evalúan cuatro casos:
 *
 * 1. Lista pequeña desordenada 2. Lista pequeña ordenada 3. Lista grande
 * desordenada 4. Lista grande ordenada
 *
 * Para cada lista se busca un valor que existe (el elemento central) y un valor
 * que no existe (un número mayor al máximo del arreglo) y se muestran las
 * métricas resultantes: posición, número de comparaciones y tiempo de
 * ejecución.
 */
public class SearchAlgorithms {

    // Listas de prueba
    private static final int[] SMALL_UNSORTED = {3, 7, 2, 9, 5, 1, 8, 6, 4, 10};
    private static final int[] SMALL_SORTED = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    private static final int[] LARGE_UNSORTED = generateLargeUnsorted(100_000);
    private static final int[] LARGE_SORTED = generateLargeSorted(100_000);

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Seleccione el algoritmo de búsqueda a ejecutar:");
        System.out.println("1. Búsqueda Secuencial");
        System.out.println("2. Búsqueda Binaria");
        System.out.print("Ingrese su elección (1 O 2): ");
        int opcion;

        try {
            opcion = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Entrada no válida. Saliendo...");
            return;
        }

        switch (opcion) {
            case 1:
                ejecutarSecuencial();
                break;
            case 2:
                ejecutarBinaria();
                break;
            default:
                System.out.println("Opción no reconocida. Saliendo...");
        }
    }

    /**
     * Ejecuta la búsqueda secuencial sobre todas las listas definidas mostrando
     * las métricas de rendimiento.
     */
    private static void ejecutarSecuencial() {
        System.out.println("\n=== RESULTADOS BÚSQUEDA SECUENCIAL ===");
        probarLista("Pequeña desordenada", SMALL_UNSORTED, false);
        probarLista("Pequeña ordenada", SMALL_SORTED, false);
        probarLista("Grande desordenada", LARGE_UNSORTED, false);
        probarLista("Grande ordenada", LARGE_SORTED, false);
    }

    /**
     * Ejecuta la búsqueda binaria sobre todas las listas definidas mostrando
     * las métricas de rendimiento. Advierte al usuario cuando se aplica la
     * búsqueda binaria a listas no ordenadas.
     */
    private static void ejecutarBinaria() {
        System.out.println("\n=== RESULTADOS BÚSQUEDA BINARIA ===");
        probarLista("Pequeña desordenada", SMALL_UNSORTED, true);
        probarLista("Pequeña ordenada", SMALL_SORTED, true);
        probarLista("Grande desordenada", LARGE_UNSORTED, true);
        probarLista("Grande ordenada", LARGE_SORTED, true);
    }


    /**
     * Ejecuta el algoritmo seleccionado sobre una lista específica. Se busca un
     * valor que existe y otro que no existe, y se muestran las métricas
     * resultantes.
     *
     * @param nombre Nombre descriptivo de la lista
     * @param lista Lista sobre la que se realizará la búsqueda
     * @param binaria true para búsqueda binaria, false para secuencial
     */
    private static void probarLista(String nombre, int[] lista, boolean binaria) {
        // Determinar el valor existente (elemento central) y uno no existente
        int existente = lista[lista.length / 2];
        int max = Integer.MIN_VALUE;
        for (int n : lista) {
            if (n > max) {
                max = n;
            }
        }
        int noExistente = max + 1;
        // Mostrar información general de la lista
        System.out.println("\nLista: " + nombre + " (tamaño: " + lista.length + ")");
        // Caso existente
        SearchResult resExist = binaria
                ? BinarySearch.search(lista, existente)
                : SequentialSearch.search(lista, existente);
        imprimirResultado("Valor existente", existente, resExist);
        // Caso no existente
        SearchResult resNoExist = binaria
                ? BinarySearch.search(lista, noExistente)
                : SequentialSearch.search(lista, noExistente);
        imprimirResultado("Valor no existente", noExistente, resNoExist);
        // Si es búsqueda binaria pero la lista no está ordenada, advertir
        if (binaria && !isSorted(lista)) {
            System.out.println("Nota: La búsqueda binaria requiere una lista ordenada. "
                    + "Los resultados pueden no ser correctos para esta lista.");
        }
    }
    /**
     * Realiza la búsqueda secuencial (lineal) en un arreglo. Devuelve un
     * SearchResult con la posición encontrada, el número de comparaciones y el
     * tiempo empleado.
     */
    // Nota: Las implementaciones de búsqueda secuencial y binaria se
    // encuentran en las clases SequentialSearch y BinarySearch respectivamente.
    


    /**
     * Genera un arreglo de números aleatorios para la lista grande desordenada.
     * Se usa una semilla fija para garantizar la reproducibilidad.
     */
    private static int[] generateLargeUnsorted(int size) {
        Random rnd = new Random(12345);
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rnd.nextInt(size * 10);
        }
        return arr;
    }

    /**
     * Genera un arreglo ordenado ascendentemente para la lista grande ordenada.
     */
    private static int[] generateLargeSorted(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = i;
        }
        return arr;
    }

    /**
     * Verifica si un arreglo está ordenado ascendentemente.
     */
    private static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Imprime el resultado de una búsqueda con un formato claro.
     */
    private static void imprimirResultado(String caso, int valorBuscado, SearchResult result) {
        System.out.println("  " + caso + ":");
        System.out.printf("    - Valor buscado: %d%n", valorBuscado);
        if (result.getIndex() >= 0) {
            System.out.printf("    - Posición encontrada: %d%n", result.getIndex());
        } else {
            System.out.println("    - Elemento no encontrado");
        }
        System.out.printf("    - Comparaciones: %d%n", result.getComparisons());
        System.out.printf("    - Tiempo: %.5f ms%n", result.getDurationNs() / 1_000_000.0);
    }
}
