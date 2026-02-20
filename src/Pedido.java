import java.util.Scanner;

public class Pedido {
    Scanner sc = new Scanner(System.in);
    private String nombre;
    private String productoPedido;
    private String fecha;

    public Pedido(String nombre, String productoPedido, String fecha) {
        this.nombre = nombre;
        this.productoPedido = productoPedido;
        this.fecha = fecha;
    }

    public String getNombre() {
        return nombre;
    }

    public String getProductoPedido() {
        return productoPedido;
    }

    public String getFecha() {
        return fecha;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setProductoPedido(String productoPedido) {
        this.productoPedido = productoPedido;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return ("Nombre del cliente: " + nombre + " / Productos del pedido: " + productoPedido + " / Fecha del pedido: " + fecha);
    }
}

