package Vendedores;
public class Producto {
    int clave;
    String nombre;
    double precio;

    public Producto(int clave, String nombre, double precio) {
        this.clave = clave;
        this.nombre = nombre;
        this.precio = precio;
    }
    public void imprimir() {
        System.out.println("Producto [Clave: " + clave + ", Nombre: " + nombre + ", Precio: $" + precio + "]");
    }
}
