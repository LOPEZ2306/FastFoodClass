import java.util.Scanner;

public class Metodos {

    ObjFastfood[][] matriz = new ObjFastfood[4][4];
    Scanner sc = new Scanner(System.in);

    // Crear
    public void ingresarPedido() {
        System.out.print("Fila (0-3): ");
        int fila = sc.nextInt();

        System.out.print("Columna (0-3): ");
        int col = sc.nextInt();
        sc.nextLine();

        if (matriz[fila][col] != null && matriz[fila][col].isActivo()) {
            System.out.println("Ya existe un pedido en esa posición.");
            return;
        }

        // Selección del tipo de comida
        System.out.println("Tipo de comida:");
        System.out.println("1. Perro");
        System.out.println("2. Hamburguesa");
        System.out.println("3. Salchipapa");
        System.out.println("4. Perra");

        int opcionTipo = sc.nextInt();
        sc.nextLine();

        String tipo = "";
        String descripcion = "";
        if (opcionTipo == 1) {
            tipo = "Perro";
            descripcion = "Perro caliente con tocineta, queso y huevo de codorniz";
        } else if (opcionTipo == 2) {
            tipo = "Hamburguesa";
            descripcion = "Hamburguesa con carne, lechuga, tomate y mayonesa";
        } else if (opcionTipo == 3) {
            tipo = "Salchipapa";
            descripcion = "Salchipapa con papas fritas, salchichas y salsa";
        } else if (opcionTipo == 4) {
            tipo = "Perra";
            descripcion = "Perra con pan artesanal, carne, cebolla caramelizada y mayonesa";
        } else {
            System.out.println("Opción inválida.");
            return;
        }

        // Selección del tamaño
        System.out.println("Tamaño:");
        System.out.println("1. Grande");
        System.out.println("2. Mediano");
        System.out.println("3. Pequeño");

        int opcionTam = sc.nextInt();
        sc.nextLine();

        String tamano = "";
        if (opcionTam == 1) {
            tamano = "Grande";
        } else if (opcionTam == 2) {
            tamano = "Mediano";
        } else if (opcionTam == 3) {
            tamano = "Pequeño";
        } else {
            System.out.println("Opción inválida.");
            return;
        }

        System.out.print("Precio: ");
        double precio = sc.nextDouble();

        matriz[fila][col] = new ObjFastfood(tipo, tamano, descripcion, precio);
        System.out.println("Pedido registrado correctamente.");
    }

    // Buscar
    public void buscarPedido() {
        System.out.print("Fila: ");
        int fila = sc.nextInt();

        System.out.print("Columna: ");
        int col = sc.nextInt();

        if (matriz[fila][col] != null && matriz[fila][col].isActivo()) {
            ObjFastfood pedido = matriz[fila][col];
            System.out.println("Tipo: " + pedido.getTipoComida());
            System.out.println("Tamaño: " + pedido.getTamano());
            System.out.println("Descripción: " + pedido.getDescripcion());
            System.out.println("Precio: " + pedido.getPrecio());
            System.out.println("Estado: " + (pedido.isServicio() ? "Atendido" : "En espera"));
        } else {
            System.out.println("Pedido no encontrado.");
        }
    }

    // Editar
    public void modificarPedido() {
        System.out.print("Fila: ");
        int fila = sc.nextInt();

        System.out.print("Columna: ");
        int col = sc.nextInt();
        sc.nextLine();

        if (matriz[fila][col] != null && matriz[fila][col].isActivo()) {

            //Modificar descripcion
            System.out.print("Nueva descripción: ");
            String nuevaDesc = sc.nextLine();

            //Modificar precio
            System.out.print("Nuevo precio: ");
            double nuevoPrecio = sc.nextDouble();

            //Modificar tamaño
            System.out.println("Nuevo Tamaño:");
            System.out.println("1. Grande");
            System.out.println("2. Mediano");
            System.out.println("3. Pequeño");

            int opcionTam = sc.nextInt();
            sc.nextLine();

            String tamano = "";
            if (opcionTam == 1) {
                tamano = "Grande";
            } else if (opcionTam == 2) {
                tamano = "Mediano";
            } else if (opcionTam == 3) {
                tamano = "Pequeño";
            } else {
                System.out.println("Opción inválida.");
                return;
            }

            matriz[fila][col].setDescripcion(nuevaDesc);
            matriz[fila][col].setPrecio(nuevoPrecio);
            System.out.println("Pedido modificado.");
        } else {
            System.out.println("Pedido no existe.");
        }
    }

    // Venta (cambiar estado a Atendido)
    public void realizarVenta() {
        System.out.print("Fila: ");
        int fila = sc.nextInt();

        System.out.print("Columna: ");
        int col = sc.nextInt();

        if (matriz[fila][col] != null && matriz[fila][col].isActivo()) {
            matriz[fila][col].setServicio(true);
            System.out.println("Pedido marcado como ATENDIDO.");
        } else {
            System.out.println("Pedido no encontrado.");
        }
    }

    // Soft delete (marcar como inactivo)
    public void eliminarPedido() {
        System.out.print("Fila: ");
        int fila = sc.nextInt();

        System.out.print("Columna: ");
        int col = sc.nextInt();

        if (matriz[fila][col] != null && matriz[fila][col].isActivo()) {
            matriz[fila][col].setActivo(false);
            System.out.println("Pedido eliminado (Soft Delete).");
        } else {
            System.out.println("Pedido no encontrado.");
        }
    }
}
