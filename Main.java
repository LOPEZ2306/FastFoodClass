import java.util.Scanner;

public class Main {

    static ObjFastfood[][] matriz = new ObjFastfood[4][4];
    static Scanner sc = new Scanner(System.in);
    static Metodos metodos = new Metodos();

    public static void main(String[] args) {
        boolean salir = false;

        while (!salir) {
            System.out.println("\n--- Menú de Opciones ---");
            System.out.println("1. Ingresar Pedido");
            System.out.println("2. Buscar Pedido");
            System.out.println("3. Modificar Pedido");
            System.out.println("4. Realizar Venta");
            System.out.println("5. Eliminar Pedido");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opción: ");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    metodos.ingresarPedido();
                    break;

                case 2:
                    metodos.buscarPedido();
                    break;

                case 3:
                    metodos.modificarPedido();
                    break;

                case 4:
                    metodos.realizarVenta();
                    break;

                case 5:
                    metodos.eliminarPedido();
                    break;

                case 6:
                    salir = true;
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida, por favor selecciona una opción del menú.");
                    break;
            }
        }

        sc.close();
    }
}
