package Productos;

import java.util.ArrayList;
import java.util.Scanner;

public class SistemaInventario {
    static ArrayList<RegistrarProducto> listaProductos = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;

        do {
            System.out.println("\n--- GESTIÓN DE INVENTARIO ---");
            System.out.println("1. Registrar producto");
            System.out.println("2. Listar todos los productos");
            System.out.println("3. Buscar producto por ID");
            System.out.println("4. Actualizar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            
            opcion = scanner.nextInt();
            
            switch (opcion) {
                case 1: registrarProducto(); break;
                case 2: listarProductos(); break;
                case 3: buscarProducto(); break;
                case 4: actualizarProducto(); break;
                case 5: eliminarProducto(); break;
                case 6: System.out.println("Saliendo del sistema..."); break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 6);
    }
    public static void registrarProducto() {
        System.out.println("\n--- Nuevo Producto ---");
        System.out.print("Ingrese ID (int): ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Ingrese Nombre (String): ");
        String nombre = scanner.nextLine();
        
        System.out.print("Ingrese Precio (double): ");
        double precio = scanner.nextDouble();
        
        System.out.print("Ingrese Cantidad en Stock (int): ");
        int stock = scanner.nextInt();

        RegistrarProducto nuevoProducto = new RegistrarProducto(id, nombre, precio, stock);
        listaProductos.add(nuevoProducto);
        System.out.println("¡Producto registrado con éxito!");
    }
    public static void listarProductos() {
        System.out.println("\n--- Lista de Productos ---");
        if (listaProductos.isEmpty()) {
            System.out.println("No hay productos registrados.");
        } else {
            for (RegistrarProducto p : listaProductos) {
                System.out.println(p);
            }
        }
    }
    public static void buscarProducto() {
        System.out.print("\nIngrese el ID a buscar: ");
        int id = scanner.nextInt();
        
        RegistrarProducto encontrado = encontrarPorId(id);
        
        if (encontrado != null) {
            System.out.println("Producto encontrado: " + encontrado);
        } else {
            System.out.println("Producto con ID " + id + " no encontrado.");
        }
    }
    public static void actualizarProducto() {
        System.out.print("\nIngrese el ID del producto a actualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine(); 

        RegistrarProducto p = encontrarPorId(id);

        if (p != null) {
            System.out.println("Actualizando: " + p.getNombre());
            
            System.out.print("Nuevo Nombre: ");
            String nuevoNombre = scanner.nextLine();
            
            System.out.print("Nuevo Precio: ");
            double nuevoPrecio = scanner.nextDouble();
            
            System.out.print("Nueva Cantidad en Stock: ");
            int nuevoStock = scanner.nextInt();
            p.setNombre(nuevoNombre);
            p.setPrecio(nuevoPrecio);
            p.setCantidadEnStock(nuevoStock);
            
            System.out.println("Producto actualizado correctamente.");
        } else {
            System.out.println("Producto no encontrado.");
        }
    }
    public static void eliminarProducto() {
        System.out.print("\nIngrese el ID del producto a eliminar: ");
        int id = scanner.nextInt();

        RegistrarProducto p = encontrarPorId(id);

        if (p != null) {
            listaProductos.remove(p);
            System.out.println("Producto eliminado del sistema.");
        } else {
            System.out.println("No se puede eliminar. ID no encontrado.");
        }
    }
    public static RegistrarProducto encontrarPorId(int id) {
        for (RegistrarProducto p : listaProductos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}