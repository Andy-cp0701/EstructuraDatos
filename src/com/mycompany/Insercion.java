package com.mycompany;
public class Insercion {
    public static void main(String[] args) {
        int n = 500000;
        int[] arreglo = new int[n];
        for (int i = 0; i < n; i++) {
            arreglo[i] = i + 1; 
        }
        long inicio = System.currentTimeMillis();
        for (int i = 1; i < n; i++) {
            int clave = arreglo[i];
            int j = i - 1;

            while (j >= 0 && arreglo[j] > clave) {
                arreglo[j + 1] = arreglo[j];
                j = j - 1;
            }
            arreglo[j + 1] = clave;
        }
        long fin = System.currentTimeMillis();
        System.out.println("Imprimiendo elementos ordenados:\n");

        for (int i = 0; i < n; i++) {
            System.out.println(arreglo[i]);
        }
    }
}
