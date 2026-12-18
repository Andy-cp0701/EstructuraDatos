package recopilatorio;

import BusquedaGUI.Ventana;
import com.mycompany.Algoritmo;
import com.mycompany.BusquedaBinaria;
import com.mycompany.BusquedaSecu;
import com.mycompany.Burbuja;
import com.mycompany.Ordenamiento;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class MenuRecopilatorio extends JFrame {

    private final JTextArea areaSalida;

    public MenuRecopilatorio() {
        setTitle("Recopilatorio - Estructura de Datos");
        setSize(780, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("Proyecto Recopilatorio de Estructuras y Algoritmos", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        titulo.setBorder(BorderFactory.createEmptyBorder(12, 10, 4, 10));
        add(titulo, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new GridLayout(5, 1, 10, 10));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 10));

        JButton btnSoloBusqueda = new JButton("1. Solo búsqueda");
        JButton btnBusquedaOrden = new JButton("2. Búsqueda y ordenamiento");
        JButton btnOrdenLento = new JButton("3. Ordenamiento lento");
        JButton btnOrdenMultiple = new JButton("4. Ordenamiento múltiple");
        JButton btnEstructuras = new JButton("5. Estructuras sin búsqueda/ordenamiento");

        panelBotones.add(btnSoloBusqueda);
        panelBotones.add(btnBusquedaOrden);
        panelBotones.add(btnOrdenLento);
        panelBotones.add(btnOrdenMultiple);
        panelBotones.add(btnEstructuras);

        add(panelBotones, BorderLayout.WEST);

        areaSalida = new JTextArea();
        areaSalida.setEditable(false);
        areaSalida.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaSalida.setText("Selecciona una categoría a la izquierda para ejecutar sus programas.\n");
        JScrollPane scroll = new JScrollPane(areaSalida);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultado de ejecución"));
        add(scroll, BorderLayout.CENTER);

        // 1. Solo búsqueda -> submenú con BusquedaSecu y BusquedaGUI
        btnSoloBusqueda.addActionListener(e -> abrirSubmenu(
                "Solo búsqueda",
                new String[]{"BusquedaSecu (ingresar 15 datos y buscar)", "BusquedaGUI (Ventana matriz 4x4)"},
                new Runnable[]{
                        this::ejecutarBusquedaSecuConDatos,
                        () -> SwingUtilities.invokeLater(() -> new Ventana().setVisible(true))
                }
        ));

        // 2. Búsqueda y ordenamiento -> ejecuta directo BusquedaBinaria (10,000 elementos)
        btnBusquedaOrden.addActionListener(e -> ejecutarBusquedaBinariaDirecto());

        // 3. Ordenamiento lento -> submenú con Burbuja (500,000) e Insercion (500,000)
        btnOrdenLento.addActionListener(e -> abrirSubmenu(
                "Ordenamiento lento",
                new String[]{"Burbuja (500,000 elementos)", "Insercion (500,000 elementos)"},
                new Runnable[]{
                        this::ejecutarBurbujaOriginal,
                        this::ejecutarInsercionOriginal
                }
        ));

        // 4. Ordenamiento múltiple -> submenú con Ordenamiento (100,000) y Algoritmo (100,000)
        btnOrdenMultiple.addActionListener(e -> abrirSubmenu(
                "Ordenamiento múltiple",
                new String[]{"Ordenamiento (100,000 - Hoare, Lomuto, Inserción, Burbuja)", "Algoritmo (100,000 - Rápidos y Lentos)"},
                new Runnable[]{
                        this::ejecutarOrdenamientoOriginal,
                        this::ejecutarAlgoritmoOriginal
                }
        ));

        // 5. Estructuras sin búsqueda/ordenamiento -> Vendedores (captura por ventana)
        btnEstructuras.addActionListener(e -> abrirSubmenu(
                "Estructuras sin búsqueda/ordenamiento",
                new String[]{"Vendedores (capturar productos y ver ventas)"},
                new Runnable[]{this::ejecutarVendedoresConDatos}
        ));
    }

    private void abrirSubmenu(String titulo, String[] opciones, Runnable[] acciones) {
        JDialog dialog = new JDialog(this, titulo, true);
        dialog.setSize(470, 100 + opciones.length * 65);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridLayout(opciones.length + 1, 1, 10, 10));
        ((JPanel) dialog.getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        for (int i = 0; i < opciones.length; i++) {
            final int idx = i;
            JButton btn = new JButton(opciones[i]);
            btn.addActionListener(ev -> {
                dialog.dispose();
                acciones[idx].run();
            });
            dialog.add(btn);
        }

        JButton btnCerrar = new JButton("Volver");
        btnCerrar.addActionListener(ev -> dialog.dispose());
        dialog.add(btnCerrar);

        dialog.setVisible(true);
    }

    private void ejecutarBusquedaSecuConDatos() {
        int[] datos = new int[15];
        for (int i = 0; i < datos.length; i++) {
            String entrada = JOptionPane.showInputDialog(this, "Ingresa el número para la posición [" + i + "]:");
            if (entrada == null) return;
            try {
                datos[i] = Integer.parseInt(entrada.trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Valor inválido en posición [" + i + "].");
                return;
            }
        }

        String entradaObjetivo = JOptionPane.showInputDialog(this, "¿Qué número deseas buscar?");
        if (entradaObjetivo == null) return;
        try {
            int objetivo = Integer.parseInt(entradaObjetivo.trim());
            String salida = capturarConsola(() -> BusquedaSecu.buscarNumero(datos, objetivo));
            areaSalida.setText("=== BusquedaSecu (15 datos ingresados) ===\n" + salida);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingresa un número entero válido para buscar.");
        }
    }

    private void ejecutarBusquedaBinariaDirecto() {
        String entrada = JOptionPane.showInputDialog(this, "¿Qué número deseas encontrar? (1 a 10000)");
        if (entrada == null) return;
        try {
            int objetivo = Integer.parseInt(entrada.trim());
            areaSalida.setText("Ejecutando BusquedaBinaria (10,000 elementos)...\n");
            ejecutarEnSegundoPlano(() -> {
                int[] arr = new int[10000];
                for (int i = 0; i < 10000; i++) {
                    arr[i] = 10000 - i;
                }
                BusquedaBinaria.mergeSort(arr, 0, arr.length - 1);
                String salida = capturarConsola(() -> BusquedaBinaria.buscarBinario(arr, objetivo));
                appendSalida("=== Búsqueda y ordenamiento (BusquedaBinaria) ===\n" + salida + "\n");
            });
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingresa un número entero válido.");
        }
    }

    private void ejecutarBurbujaOriginal() {
        areaSalida.setText("Ejecutando Burbuja con 500,000 elementos (puede tardar varios minutos)...\n");
        ejecutarEnSegundoPlano(() -> {
            int[] nuevo = new int[500000];
            Burbuja programa = new Burbuja();
            programa.LlenarArreglo(nuevo);
            long tInicio = System.currentTimeMillis();
            programa.OrdenarArreglo(nuevo);
            long tFin = System.currentTimeMillis();
            appendSalida("=== Burbuja (500,000 elementos) ===\nTiempo: " + (tFin - tInicio) + " ms\n");
        });
    }

    private void ejecutarInsercionOriginal() {
        areaSalida.setText("Ejecutando Insercion con 500,000 elementos (puede tardar)...\n");
        ejecutarEnSegundoPlano(() -> {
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
            appendSalida("=== Insercion (500,000 elementos) ===\nTiempo: " + (fin - inicio) + " ms\n");
        });
    }

    private void ejecutarOrdenamientoOriginal() {
        areaSalida.setText("Ejecutando Ordenamiento con 100,000 elementos...\n");
        ejecutarEnSegundoPlano(() -> {
            int tamano = 100000;
            int[] arregloOriginal = Ordenamiento.crearArregloMezclado(tamano);
            StringBuilder sb = new StringBuilder("=== Ordenamiento (100,000 elementos) ===\n");
            sb.append(medir("Hoare", arregloOriginal, a -> Ordenamiento.quickSortHoare(a, 0, a.length - 1)));
            sb.append(medir("Lomuto", arregloOriginal, a -> Ordenamiento.quickSortLomuto(a, 0, a.length - 1)));
            sb.append(medir("Insercion", arregloOriginal, Ordenamiento::insertionSort));
            sb.append(medir("Burbuja", arregloOriginal, Ordenamiento::bubbleSort));
            appendSalida(sb.toString() + "\n");
        });
    }

    private void ejecutarAlgoritmoOriginal() {
        areaSalida.setText("Ejecutando Algoritmo con 100,000 elementos...\n");
        ejecutarEnSegundoPlano(() -> {
            int tamano = 100000;
            int[] arregloOriginal = Algoritmo.crearArregloMezclado(tamano);
            StringBuilder sb = new StringBuilder("=== Algoritmo (100,000 elementos) ===\n");
            sb.append(medir("Merge Sort", arregloOriginal, a -> Algoritmo.mergeSort(a, 0, a.length - 1)));
            sb.append(medir("Quick Sort (Hoare)", arregloOriginal, a -> Algoritmo.quickSortHoare(a, 0, a.length - 1)));
            sb.append(medir("Quick Sort (Lomuto)", arregloOriginal, a -> Algoritmo.quickSortLomuto(a, 0, a.length - 1)));
            sb.append(medir("Radix Sort", arregloOriginal, Algoritmo::radixSort));
            sb.append(medir("Shell Sort", arregloOriginal, Algoritmo::shellSort));
            sb.append(medir("Burbuja", arregloOriginal, Algoritmo::bubbleSort));
            sb.append(medir("Burbuja Mejorada", arregloOriginal, Algoritmo::bubbleSortMejorado));
            sb.append(medir("Insercion", arregloOriginal, Algoritmo::insertionSort));
            appendSalida(sb.toString() + "\n");
        });
    }

    private void ejecutarVendedoresConDatos() {
        Vendedores.Vendedor v1 = new Vendedores.Vendedor(1, "Vendedor 1");
        Vendedores.Vendedor v2 = new Vendedores.Vendedor(2, "Vendedor 2");

        while (true) {
            String[] opciones = {
                    "Agregar producto Vendedor 1",
                    "Agregar producto Vendedor 2",
                    "Ver ventas Vendedor 1",
                    "Ver ventas Vendedor 2",
                    "Terminar"
            };
            int sel = JOptionPane.showOptionDialog(
                    this,
                    "Elige una acción para Vendedores:",
                    "Vendedores",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );
            if (sel == 0 || sel == 1) {
                Vendedores.Vendedor actual = (sel == 0) ? v1 : v2;
                try {
                    int clave = Integer.parseInt(JOptionPane.showInputDialog(this, "Clave del producto:").trim());
                    String nombre = JOptionPane.showInputDialog(this, "Nombre del producto:");
                    if (nombre == null) continue;
                    double precio = Double.parseDouble(JOptionPane.showInputDialog(this, "Precio del producto:").trim());
                    actual.agregarProducto(new Vendedores.Producto(clave, nombre, precio));
                    JOptionPane.showMessageDialog(this, "Producto agregado a " + actual.nombre);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Datos inválidos, intenta de nuevo.");
                }
            } else if (sel == 2) {
                areaSalida.setText(capturarConsola(v1::imprimir));
            } else if (sel == 3) {
                areaSalida.setText(capturarConsola(v2::imprimir));
            } else {
                break;
            }
        }
    }

    private String medir(String nombre, int[] original, java.util.function.Consumer<int[]> op) {
        int[] copia = Arrays.copyOf(original, original.length);
        long tInicio = System.currentTimeMillis();
        op.accept(copia);
        long tFin = System.currentTimeMillis();
        return "-> " + nombre + " finalizado en: " + (tFin - tInicio) + " ms\n";
    }

    private void ejecutarEnSegundoPlano(Runnable tarea) {
        Thread hilo = new Thread(tarea);
        hilo.setDaemon(true);
        hilo.start();
    }

    private void appendSalida(String texto) {
        SwingUtilities.invokeLater(() -> areaSalida.append(texto));
    }

    private String capturarConsola(Runnable accion) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(baos));
        try {
            accion.run();
        } finally {
            System.setOut(originalOut);
        }
        return baos.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuRecopilatorio().setVisible(true));
    }
}