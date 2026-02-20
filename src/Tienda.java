import java.util.ArrayList;
public class Tienda {

    private ArrayList<Producto> productos;
    private ArrayList<Cliente> clientes;
    private ArrayList<Pedido> pedidos;

    public Tienda() {
        productos = new ArrayList<>();
        clientes = new ArrayList<>();
        pedidos = new ArrayList<>();
    }

    public void addProducto(Producto p) {
        productos.add(p);
    }
    public void addCliente(Cliente c) {
        clientes.add(c);
    }
    public void addPedido(Pedido d) {
        pedidos.add(d);
    }

    public void mostrarProductos() {
        for (int i = 0; i < productos.size(); i++) {
            System.out.println(productos.get(i));
        }
    }
    public void mostrarClientes() {
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println(clientes.get(i));
        }
    }
    public void mostrarPedidos() {
        for (int i = 0; i < pedidos.size(); i++) {
            System.out.println(pedidos.get(i));
        }
    }
}

