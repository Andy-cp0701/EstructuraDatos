package Vendedores;
public class Vendedor<String> {
    int clave;
    public String nombre;
    Nodo inicio;
    Nodo fin;   

    public Vendedor(int clave, String nombre) {
        this.clave = clave;
        this.nombre = nombre;
        this.inicio = null;
        this.fin = null;
    }
    public void agregarProducto(Producto p) {
        Nodo nuevo = new Nodo(p);
        if (inicio == null) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
    }
    public void imprimir() {
        System.out.println("Vendedor: " + nombre + " (Clave: " + clave + ")");
        System.out.println("Lista de productos vendidos:");
        Nodo iterador = inicio;
        if (iterador == null) {
            System.out.println("No tiene productos registrados");
        } else {
            while (iterador != null) {
                iterador.p.imprimir();
                iterador = iterador.siguiente;
            }
        }
    }
}
