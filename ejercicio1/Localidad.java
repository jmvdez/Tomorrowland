package ejercicio1;
public class Localidad {
    private String nombre;
    private double precio;
    private int boletosDisponibles;

    public Localidad(String nombre, double precio, int boletosDisponibles) {
        this.nombre = nombre;
        this.precio = precio;
        this.boletosDisponibles = boletosDisponibles;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getBoletosDisponibles() {
        return boletosDisponibles;
    }

    public int venderBoletos(int cantidadDeseada, double presupuesto) {
        double costoTotal = cantidadDeseada * precio;
        if (costoTotal > presupuesto) {
            System.out.println("Presupuesto insuficiente para esta localidad.");
            return 0;
        }

        if (cantidadDeseada <= boletosDisponibles) {
            boletosDisponibles -= cantidadDeseada;
            return cantidadDeseada;
        } else if (boletosDisponibles > 0) {
            int vendidos = boletosDisponibles;
            boletosDisponibles = 0;
            System.out.println("No había suficientes boletos, se le vendieron " + vendidos + " boletos.");
            return vendidos;
        } else {
            System.out.println("Localidad agotada.");
            return 0;
        }
    }

    public void mostrarInfo() {
        System.out.println("Localidad: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Boletos disponibles: " + boletosDisponibles);
    }
}
