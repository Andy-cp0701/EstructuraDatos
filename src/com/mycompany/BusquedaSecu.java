package com.mycompany;
import java.util.Scanner;
public class BusquedaSecu {
    public static void buscarNumero(int[] arr, int objetivo) {
        int contadorRepeticiones = 0;
        StringBuilder posiciones = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == objetivo) {
                contadorRepeticiones++;
                posiciones.append(i).append(" ");
            }
        }
        if (contadorRepeticiones == 0) {
            System.out.println("[Resultado]: El numero " + objetivo + " NO EXISTE en el arreglo.");
        } else {
            System.out.println("[Resultado]: El numero " + objetivo + " SI existe!");
            System.out.println("-> Se repite: " + contadorRepeticiones + " vez/veces.");
            System.out.println("-> Posicion(es) en el arreglo: [" + posiciones.toString().trim().replace(" ", ", ") + "]");
        }
    }
    public static void main(String[] args) {
        Scanner lec = new Scanner(System.in);
        int[] datos = new int[15];
        boolean datosIngresados = false;
        int opcion = 0;
        do {
            System.out.println("MENU DE GESTION DE ARREGLO");
            System.out.println("1. Guardar los 15 numeros en el arreglo");
            System.out.println("2. Buscar un numero (verificar existencia, repeticiones y posiciones)");
            System.out.println("3. Mostrar arreglo actual");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = lec.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("--- Ingreso de los 15 numeros ---");
                    for (int i = 0; i < datos.length; i++) {
                        System.out.print("Introduce el numero para la posicion [" + i + "]: ");
                        datos[i] = lec.nextInt();
                    }
                    datosIngresados = true;
                    System.out.println("Los 15 numeros se han guardado correctamente!");
                    break;
                case 2:
                    if (!datosIngresados) {
                        System.out.println("[ERROR] Primero debes ingresar y guardar los 15 numeros (Opción 1).");
                    } else {
                        System.out.print("Introduce el numero que deseas buscar: ");
                        int objetivo = lec.nextInt();
                        buscarNumero(datos, objetivo);
                        System.out.println();
                    }
                    break;
                case 3:
                    if (!datosIngresados) {
                        System.out.println("[AVISO] El arreglo aun esta vacio. Usa la opcion 1 primero.");
                    } else {
                        System.out.println("--- Contenido del Arreglo ---");
                        for (int i = 0; i < datos.length; i++) {
                            System.out.println("Posicion [" + i + "] = " + datos[i]);
                        }
                        System.out.println();
                    }
                    break;
                case 4:
                    System.out.println("Saliendo del programa... Hasta luego!");
                    break;
                default:
                    System.out.println("[ERROR] Opcion no valida. Intente de nuevo.");
            }
        } while (opcion != 4);
    }
}