package com.mycompany.algoritmo;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
public class Algoritmo {

    private static final Random rand = new Random();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int tamano = 100000;      
        System.out.println("Generando arreglo base de " + tamano + " elementos (del 1 al " + tamano + ") y mezclandolo...");
        int[] arregloOriginal = crearArregloMezclado(tamano);
        int opcionPrincipal;
        do {
            System.out.println("MENU PRINCIPAL DE ORDENAMIENTO");
            System.out.println("1. Ejecutar Algoritmos Rapidos (Merge, Quick, Radix, Shell)");
            System.out.println("2. Algoritmos Lentos (Burbuja, Burbuja Mejorada, Insercion)");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcionPrincipal = scanner.nextInt();
            switch (opcionPrincipal) {
                case 1:
                    ejecutarRapidos(arregloOriginal);
                    break;
                case 2:
                    subMenuLentos(scanner, arregloOriginal);
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no valida. Intenta de nuevo.");
            }
        } while (opcionPrincipal != 0);
    }

    
    public static void ejecutarRapidos(int[] original) {
        System.out.println("\nEJECUCION ALGORITMOS RAPIDOS");
        ejecutarYMedir("Merge Sort", original, arr -> mergeSort(arr, 0, arr.length - 1));
        ejecutarYMedir("Quick Sort (Hoare)", original, arr -> quickSortHoare(arr, 0, arr.length - 1));
        ejecutarYMedir("Quick Sort (Lomuto)", original, arr -> quickSortLomuto(arr, 0, arr.length - 1));
        ejecutarYMedir("Radix Sort", original, Algoritmo::radixSort);
        ejecutarYMedir("Shell Sort", original, Algoritmo::shellSort);
    }

    
    public static void subMenuLentos(Scanner scanner, int[] original) {
        int opcion;
        do {
            System.out.println("\nALGORITMOS LENTOS");
            System.out.println("1. Burbuja");
            System.out.println("2. Burbuja Mejorada");
            System.out.println("3. Insercion");
            System.out.println("4. Ejecutar TODOS");
            System.out.println("0. Volver al menu principal");
            System.out.print("Elige una opcion: ");
            opcion = scanner.nextInt();
            switch (opcion) {
                case 1:
                    ejecutarYMedir("Burbuja", original, Algoritmo::bubbleSort);
                    break;
                case 2:
                    ejecutarYMedir("Burbuja Mejorada", original, Algoritmo::bubbleSortMejorado);
                    break;
                case 3:
                    ejecutarYMedir("Insercion", original, Algoritmo::insertionSort);
                    break;
                case 4:
                    System.out.println("\nEjecutando...");
                    ejecutarYMedir("Burbuja", original, Algoritmo::bubbleSort);
                    ejecutarYMedir("Burbuja Mejorada", original, Algoritmo::bubbleSortMejorado);
                    ejecutarYMedir("Insercion", original, Algoritmo::insertionSort);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    interface AlgoritmoOrdenamiento {
        void ordenar(int[] arr);
    }
    private static void ejecutarYMedir(String nombre, int[] original, AlgoritmoOrdenamiento algoritmo) {
        int[] copia = Arrays.copyOf(original, original.length);
        long tInicio = System.currentTimeMillis();
        algoritmo.ordenar(copia);
        long tFin = System.currentTimeMillis();
        System.out.println("-> " + nombre + " finalizado en: " + (tFin - tInicio) + " ms");
    }
    public static int[] crearArregloMezclado(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
        }
        Random r = new Random(42);
        for (int i = n - 1; i > 0; i--) {
            int j = r.nextInt(i + 1);
            swap(arr, i, j);
        }
        return arr;
    }

    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];
        System.arraycopy(arr, left, L, 0, n1);
        System.arraycopy(arr, mid + 1, R, 0, n2);
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void quickSortHoare(int[] arr, int low, int high) {
        if (low < high) {
            int p = partitionHoare(arr, low, high);
            quickSortHoare(arr, low, p);
            quickSortHoare(arr, p + 1, high);
        }
    }

    private static int partitionHoare(int[] arr, int low, int high) {
        int pivot = arr[low + (high - low) / 2];
        int i = low - 1;
        int j = high + 1;
        while (true) {
            do { i++; } while (arr[i] < pivot);
            do { j--; } while (arr[j] > pivot);
            if (i >= j) return j;
            swap(arr, i, j);
        }
    }

    public static void quickSortLomuto(int[] arr, int low, int high) {
        if (low < high) {
            int p = partitionLomuto(arr, low, high);
            quickSortLomuto(arr, low, p - 1);
            quickSortLomuto(arr, p + 1, high);
        }
    }

    private static int partitionLomuto(int[] arr, int low, int high) {
        int randomPivotIndex = low + rand.nextInt(high - low + 1);
        swap(arr, randomPivotIndex, high);
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    public static void radixSort(int[] arr) {
        int max = Arrays.stream(arr).max().orElse(0);
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortPorDigito(arr, exp);
        }
    }

    private static void countingSortPorDigito(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++) {
            count[(arr[i] / exp) % 10]++;
        }
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }
        System.arraycopy(output, 0, arr, 0, n);
    }

    public static void shellSort(int[] arr) {
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap] > temp; j -= gap) {
                    arr[j] = arr[j - gap];
                }
                arr[j] = temp;
            }
        }
    }

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                }
            }
        }
    }

    public static void bubbleSortMejorado(int[] arr) {
        int n = arr.length;
        boolean intercambiado;
        for (int i = 0; i < n - 1; i++) {
            intercambiado = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                    intercambiado = true;
                }
            }
            if (!intercambiado) break;
        }
    }

    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
