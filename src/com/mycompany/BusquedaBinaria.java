package com.mycompany;
import java.util.Scanner;
public class BusquedaBinaria {
        
public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];

        for (int i = 0; i < n1; i++) leftArr[i] = arr[left + i];
        for (int j = 0; j < n2; j++) rightArr[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }

        while (i < n1) arr[k++] = leftArr[i++];
        while (j < n2) arr[k++] = rightArr[j++];
    }

  public static void buscarBinario(int[] arr, int objetivo) {
        int inicio = 0;
        int fin = arr.length - 1;
        int particiones = 0;
        int posicion = -1;

        long tiempoInicio = System.nanoTime();

        while (inicio <= fin) {
            particiones++;
            int mid = inicio + (fin - inicio) / 2;

            if (arr[mid] == objetivo) {
                posicion = mid;
                break;
            } else if (arr[mid] < objetivo) {
                inicio = mid + 1;
            } else {
                fin = mid - 1;
            }
        }

        long tiempoFin = System.nanoTime();
        long nanosegundos = tiempoFin - tiempoInicio;
        double milisegundos = nanosegundos / 1_000_000.0;

        System.out.println("Resultado de la busqueda binaria");
        if (posicion != -1) {
            System.out.println("Numero encontrado: " + objetivo);
            System.out.println("Posicion en el arreglo: " + posicion);
        } else {
            System.out.println("El numero " + objetivo + " no existe en el arreglo.");
        }
        System.out.println("Particiones realizadas: " + particiones);
        System.out.println("Tiempo tardado: " + nanosegundos + " ns (" + milisegundos + " ms)");
    }

    public static void main(String[] args) {
        int[] arr = new int[10000];

        for (int i = 0; i < 10000; i++) {
            arr[i] = 10000 - i;
        }

        mergeSort(arr, 0, arr.length - 1);

        for (int num : arr) {
            System.out.println(num);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Que numero deseas encontrar? (dentro de rango de 1 a 10000) ");
        int objetivo = scanner.nextInt();

        buscarBinario(arr, objetivo);

        scanner.close();
    }
}
    
