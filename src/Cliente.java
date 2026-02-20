import java.util.Scanner;

public class Cliente {
    Scanner sc = new Scanner(System.in);
    private String nombre;
    private String email;
    private String direccion;

    public Cliente (String nombre, String email, String direccion) {
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }
    public String getEmail() {
        return email;
    }
    public String getDireccion() {
        return direccion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return ("Nombre del cliente: " + nombre + " / Contacto del cliente: " + email + " / Dirección del cliente: " + direccion);
    }
}
