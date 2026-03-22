import java.util.ArrayList;
import java.util.Scanner;

// =======================
// CLASE ABSTRACTA
// =======================
abstract class Producto {
    protected String nombre;
    protected double precio;
    protected int stock;

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public abstract double calcularPrecioFinal();

    public void mostrarInfo() {
        System.out.println("Producto: " + nombre);
        System.out.printf("Precio base: $%.2f%n", precio);
        System.out.println("Stock: " + stock);
    }
}

// =======================
// INTERFAZ
// =======================
interface Descontable {
    double aplicarDescuento();
}

// =======================
// CLASE ELECTRONICO
// =======================
class Electronico extends Producto implements Descontable {
    private int garantiaMeses;

    public Electronico(String nombre, double precio, int stock, int garantiaMeses) {
        super(nombre, precio, stock);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularPrecioFinal() {
        return precio * 1.16;
    }

    @Override
    public double aplicarDescuento() {
        return calcularPrecioFinal() * 0.9;
    }
}

// =======================
// CLASE ALIMENTO
// =======================
class Alimento extends Producto {
    private String fechaCaducidad;

    public Alimento(String nombre, double precio, int stock, String fechaCaducidad) {
        super(nombre, precio, stock);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public double calcularPrecioFinal() {
        return precio;
    }
}

// =======================
// CLASE ROPA
// =======================
class Ropa extends Producto implements Descontable {
    private String talla;

    public Ropa(String nombre, double precio, int stock, String talla) {
        super(nombre, precio, stock);
        this.talla = talla;
    }

    @Override
    public double calcularPrecioFinal() {
        return precio * 1.08;
    }

    @Override
    public double aplicarDescuento() {
        return calcularPrecioFinal() * 0.85;
    }
}

// =======================
// MAIN
// =======================
public class Main {
    public static void main(String[] args) {

        ArrayList<Producto> inventario = new ArrayList<>();

        // ELECTRONICOS
        inventario.add(new Electronico("Laptop", 15000, 10, 12));
        inventario.add(new Electronico("Smartphone", 8000, 20, 12));
        inventario.add(new Electronico("Tablet", 6000, 15, 6));
        inventario.add(new Electronico("Audífonos", 1200, 30, 3));
        inventario.add(new Electronico("Monitor", 4000, 8, 12));

        // ALIMENTOS
        inventario.add(new Alimento("Leche", 25, 50, "2026-04-01"));
        inventario.add(new Alimento("Pan", 30, 40, "2026-03-25"));
        inventario.add(new Alimento("Huevos", 60, 35, "2026-04-10"));
        inventario.add(new Alimento("Queso", 90, 20, "2026-04-05"));
        inventario.add(new Alimento("Yogurt", 20, 25, "2026-03-28"));

        // ROPA
        inventario.add(new Ropa("Camisa", 300, 25, "M"));
        inventario.add(new Ropa("Pantalón", 500, 15, "L"));
        inventario.add(new Ropa("Chaqueta", 1200, 10, "XL"));
        inventario.add(new Ropa("Playera", 200, 40, "S"));
        inventario.add(new Ropa("Sudadera", 700, 18, "M"));

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== SISTEMA POS =====");
            System.out.println("1. Electrónicos");
            System.out.println("2. Alimentos");
            System.out.println("3. Ropa");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opción: ");

            if (!sc.hasNextInt()) {
                System.out.println("Entrada inválida.");
                sc.next();
                continue;
            }

            int opcion = sc.nextInt();

            if (opcion == 4) break;

            ArrayList<Producto> filtrados = new ArrayList<>();

            // Filtrar productos
            for (Producto p : inventario) {
                if (opcion == 1 && p instanceof Electronico) filtrados.add(p);
                if (opcion == 2 && p instanceof Alimento) filtrados.add(p);
                if (opcion == 3 && p instanceof Ropa) filtrados.add(p);
            }

            // Mostrar productos
            System.out.println("\nProductos disponibles:");
            for (int i = 0; i < filtrados.size(); i++) {
                System.out.println((i + 1) + ". " + filtrados.get(i).nombre +
                        " - $" + String.format("%.2f", filtrados.get(i).precio));
            }

            System.out.print("Selecciona producto: ");
            if (!sc.hasNextInt()) {
                System.out.println("Entrada inválida.");
                sc.next();
                continue;
            }

            int seleccion = sc.nextInt() - 1;

            if (seleccion < 0 || seleccion >= filtrados.size()) {
                System.out.println("Selección inválida.");
                continue;
            }

            Producto seleccionado = filtrados.get(seleccion);

            System.out.print("Cantidad: ");
            if (!sc.hasNextInt()) {
                System.out.println("Entrada inválida.");
                sc.next();
                continue;
            }

            int cantidad = sc.nextInt();

            if (cantidad <= 0) {
                System.out.println("Cantidad inválida.");
                continue;
            }

            if (cantidad > seleccionado.stock) {
                System.out.println("No hay suficiente stock.");
                continue;
            }

            double subtotal = seleccionado.calcularPrecioFinal() * cantidad;
            System.out.printf("\nSubtotal: $%.2f%n", subtotal);

            if (seleccionado instanceof Descontable) {
                Descontable d = (Descontable) seleccionado;
                double totalDesc = d.aplicarDescuento() * cantidad;
                System.out.printf("Total con descuento: $%.2f%n", totalDesc);
            }

            // Reducir stock
            seleccionado.stock -= cantidad;

            System.out.println("Compra realizada con éxito.");
        }

        sc.close();
        System.out.println("Sistema finalizado.");
    }
}