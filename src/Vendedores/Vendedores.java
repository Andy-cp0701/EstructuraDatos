package Vendedores;
import java.util.Scanner;
public class Vendedores {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Vendedor v1 = new Vendedor(1, "Vendedor 1");
        Vendedor v2 = new Vendedor(2, "Vendedor 2");

        int opcion = 0;

        do {
            System.out.println("1. Agregar producto vendedor 1");
            System.out.println("2. Agregar producto vendedor 2");
            System.out.println("3. Imprimir ventas vendedor 1");
            System.out.println("4. Imprimir ventas vendedor 2");
            System.out.println("5. Salir");
            System.out.print("Elige una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                case 2:
                    Vendedor vActual = (opcion == 1) ? v1 : v2;
                    System.out.println(" Capturando " + vActual.nombre + "");
                    System.out.print("Clave del producto: ");
                    int c = scanner.nextInt();
                    scanner.nextLine(); 
                    System.out.print("Nombre del producto: ");
                    String n = scanner.nextLine();
                    System.out.print("Precio del producto: ");
                    double p = scanner.nextDouble();
                    Producto prod = new Producto(c, n, p);
                    vActual.agregarProducto(prod);
                    System.out.println("Producto agregado");
                    break;
                case 3:
                    v1.imprimir();
                    break;
                case 4:
                    v2.imprimir();
                    break;
                case 5:
                    System.out.println("Saliendo");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        } while (opcion != 5);
    }
}

