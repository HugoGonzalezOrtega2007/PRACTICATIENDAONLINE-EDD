import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Tienda tienda = new Tienda();

        //CREA LOS PRODUCTOS
        Producto producto1 = new Producto("Manzanas", 10, 10);
        Producto producto2 = new Producto("Peras", 3, 30);
        Producto producto3 = new Producto("Camisetas", 20, 10);
        Producto producto4 = new Producto("Pantalones", 15, 20);
        Producto producto5 = new Producto("Colonias", 50, 5);

        //CREA LOS CLIENTES
        Cliente cliente1 = new Cliente("Hugo", "hugo@gmail.com", "Carrer dels Parcers");
        Cliente cliente2 = new Cliente("Ana", "ana@gmail.com", "Plaza de España");
        Cliente cliente3 = new Cliente("Federico", "fede@gmail.com", "Avenida Noia 4");
        Cliente cliente4 = new Cliente("Laia", "laia@gmail.com", "Avenue Galaxy 68");
        Cliente cliente5 = new Cliente("Sergio", "sergio@gmail.com", "Street St.James 2");

        //CREA LOS PEDIDOS
        Pedido pedido1 = new Pedido("Ana", "Pantalón & Camiseta", "25-3-2025");
        Pedido pedido2 = new Pedido("Sergio", "Colonia", "1-2-2026");
        Pedido pedido3 = new Pedido("Federico", "Manzanas & Peras", "15-2-2026");
        Pedido pedido4 = new Pedido("Hugo", "Pantalón, Camisetas & Colonia", "26-12-2025");
        Pedido pedido5 = new Pedido("Laia", "Manzanas", "3-2-2026");

        //AÑADE LOS PRODUCTOS
        tienda.addProducto(producto1);
        tienda.addProducto(producto2);
        tienda.addProducto(producto3);
        tienda.addProducto(producto4);
        tienda.addProducto(producto5);

        //AÑADE LOS CLIENTES
        tienda.addCliente(cliente1);
        tienda.addCliente(cliente2);
        tienda.addCliente(cliente3);
        tienda.addCliente(cliente4);
        tienda.addCliente(cliente5);

        //AÑADE LOS PEDIDOS
        tienda.addPedido(pedido1);
        tienda.addPedido(pedido2);
        tienda.addPedido(pedido3);
        tienda.addPedido(pedido4);
        tienda.addPedido(pedido5);

        boolean seguir = true;
        while (seguir) {

            System.out.print("¿Que quieres realizar (1. Ver productos / 2. Ver clientes / 3. Ver pedidos / 4. Salir)? ");
            int opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.println("LISTA DE PRODUCTOS:");
                tienda.mostrarProductos();
                System.out.println("");

            } else if (opcion == 2) {
                System.out.println("LISTA DE CLIENTES:");
                tienda.mostrarClientes();
                System.out.println("");

            } else if (opcion == 3) {
                System.out.println("LISTA DE PEDIDOS:");
                tienda.mostrarPedidos();
                System.out.println("");

            } else if (opcion == 4) {
                System.out.println("Saliendo de la tienda virtual...");
                seguir = false;

            } else {
                System.out.println("Opción seleccionada no valida. Vuelva a introducir el número de la opción que desea seleccionar.");
                System.out.println("");
            }
        }
    }
}