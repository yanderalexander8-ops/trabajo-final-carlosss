import java.util.Scanner;

public class Menu {

    private GestorProductos gestor = new GestorProductos();
    private Scanner sc = new Scanner(System.in);

    public void iniciar() {
        int op;

        do {
            System.out.println("\n1. Agregar");
            System.out.println("2. Listar");
            System.out.println("3. Eliminar");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            op = sc.nextInt();

            if (op == 1) agregar();
            if (op == 2) gestor.listar();
            if (op == 3) eliminar();

        } while (op != 4);
    }

    private void agregar() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Precio: ");
        double precio = sc.nextDouble();

        System.out.print("Stock: ");
        int stock = sc.nextInt();

        Producto p = new ProductoNormal(id, nombre, precio, stock);
        gestor.agregar(p);
    }

    private void eliminar() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        gestor.eliminar(id);
    }
}
