package ejercicio1;
import java.util.Scanner;

public class Usuario {
    private String nombre;
    private String email;
    private double presupuestoMaximo;
    private int cantidadBoletos;

    public Usuario() {
    }

    public Usuario(String nombre, String email, double presupuestoMaximo, int cantidadBoletos) {
        this.nombre = nombre;
        this.email = email;
        this.presupuestoMaximo = presupuestoMaximo;
        this.cantidadBoletos = cantidadBoletos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getPresupuestoMaximo() {
        return presupuestoMaximo;
    }

    public void setPresupuestoMaximo(double presupuestoMaximo) {
        this.presupuestoMaximo = presupuestoMaximo;
    }

    public int getCantidadBoletos() {
        return cantidadBoletos;
    }

    public void setCantidadBoletos(int cantidadBoletos) {
        this.cantidadBoletos = cantidadBoletos;
    }

    public void registrarUsuario() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese su nombre: ");
        this.nombre = sc.nextLine();
        System.out.print("Ingrese su email: ");
        this.email = sc.nextLine();
        System.out.print("Ingrese su presupuesto máximo: ");
        this.presupuestoMaximo = sc.nextDouble();
        System.out.print("Ingrese la cantidad de boletos que desea comprar: ");
        this.cantidadBoletos = sc.nextInt();
    }

    public void mostrarInfo() {
        System.out.println("\n=== Datos del Comprador ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Email: " + email);
        System.out.println("Presupuesto máximo: $" + presupuestoMaximo);
        System.out.println("Cantidad de boletos deseada: " + cantidadBoletos);
    }
}
