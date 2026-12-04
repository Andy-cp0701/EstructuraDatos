package com.mycompany.ordenamiento;
import java.util.Arrays;
import java.util.Random;
public class Ordenamiento {
public static void main(String[] args) {
        int tamano = 100000;
        System.out.println("Generando arreglo de " + tamano + " elementos (del 1 al " + tamano + ") y mezclandolo...");
        int[] arregloOriginal = crearArregloMezclado(tamano);
        System.out.println("Ejecutando ordenamientos con copias identicas del mismo arreglo...\n");
        int[] copiaHoare = Arrays.copyOf(arregloOriginal, arregloOriginal.length);
        long tInicio = System.currentTimeMillis();
        quickSortHoare(copiaHoare, 0, copiaHoare.length - 1);
        long tFin = System.currentTimeMillis();
        System.out.println("Ejecutando Hoare (" + (tFin - tInicio) + " ms)");
        int[] copiaLomuto = Arrays.copyOf(arregloOriginal, arregloOriginal.length);
        tInicio = System.currentTimeMillis();
        quickSortLomuto(copiaLomuto, 0, copiaLomuto.length - 1);
        tFin = System.currentTimeMillis();
        System.out.println("Ejecutando Lomuto (" + (tFin - tInicio) + " ms)");
        int[] copiaInsercion = Arrays.copyOf(arregloOriginal, arregloOriginal.length);
        tInicio = System.currentTimeMillis();
        insertionSort(copiaInsercion);
        tFin = System.currentTimeMillis();
        System.out.println("Ejecutando Insercion (" + (tFin - tInicio) + " ms)");
        int[] copiaBurbuja = Arrays.copyOf(arregloOriginal, arregloOriginal.length);
        tInicio = System.currentTimeMillis();
        bubbleSort(copiaBurbuja);
        tFin = System.currentTimeMillis();
        System.out.println("Ejecutando Burbuja (" + (tFin - tInicio) + " ms)");
    }
    public static int[] crearArregloMezclado(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
        }
        Random rand = new Random(42); 
        for (int i = n - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            swap(arr, i, j);
        }
        return arr;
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
            do {
                i++;
            } while (arr[i] < pivot);
            do {
                j--;
            } while (arr[j] > pivot);

            if (i >= j) {
                return j;
            }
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
        int randomPivotIndex = low + new Random().nextInt(high - low + 1);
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
  private static void swap(int[] arr, int i, int j) {
      int temp = arr[i];
      arr[i] = arr[j];
      arr[j] = temp;
    }
}
