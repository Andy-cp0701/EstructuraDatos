package com.mycompany;
import java.util.Random;
public class Burbuja {    
    public void LlenarArreglo(int[]arreglo){
                Random generador = new Random();
        for(int i =0;i < arreglo.length; i++){
            arreglo [i] = generador.nextInt(500000);
        }
    }    
    public void OrdenarArreglo(int []arreglo){    
    for (int i =0; i < arreglo.length -1 -i;i++){
        
        for(int j = 0; j < arreglo.length -1 -i;j++){
            if (arreglo[j] > arreglo[j + 1]){
                int temporal =arreglo[j];
                arreglo[j]= arreglo[j + 1];
                arreglo [j + 1] = temporal;
            }
        }
    }
}    
    public static void main(String[] args) {
        Burbuja programa = new Burbuja();
        
        int [] nuevo = new int[500000];
        
        programa.LlenarArreglo(nuevo);
        programa.OrdenarArreglo(nuevo);
        
        System.out.println("Arreglo ordenado:");
        
        for(int i =0; i < nuevo.length;i ++){
            System.out.println(nuevo[i] + " ");
        }
    }
}
