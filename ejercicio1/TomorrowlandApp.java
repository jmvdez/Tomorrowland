package ejercicio1;
import java.util.Scanner;

public class TomorrowlandApp {
    public static int calcularBoletosVendidos(Localidad[] localidades) {
    int totalVendidos = 0;
    for (Localidad loc : localidades) {
        totalVendidos += (20 - loc.getBoletosDisponibles());
    }
    return totalVendidos;
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Localidad[] localidades = new Localidad[3];
        localidades[0] = new Localidad("Localidad 1", 100, 20);
        localidades[1] = new Localidad("Localidad 5", 500, 20);
        localidades[2] = new Localidad("Localidad 10", 1000, 20);
        Usuario compradorActual = null;
        boolean salir = false;

        while (!salir) {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Nuevo comprador");
            System.out.println("2. Nueva solicitud de boletos");
            System.out.println("3. Consultar disponibilidad total");
            System.out.println("4. Consultar disponibilidad individual");
            System.out.println("5. Reporte de caja");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Opción 1: Nuevo comprador");
                    compradorActual = new Usuario();
                    compradorActual.registrarUsuario();
                    compradorActual.mostrarInfo();
                    break;

                case 2:
                    if (compradorActual == null) {
                        System.out.println("Primero debe registrar un comprador (opción 1).");
                    } else {
                        int totalVendidos = calcularBoletosVendidos(localidades);
                        if (totalVendidos >= 60) {
                            System.out.println("Todas las localidades están agotadas. No se pueden vender más boletos.");
                            break;
                        }

                        System.out.println("\n=== Nueva solicitud de boletos ===");
                        int ticket = (int) (Math.random() * 15000) + 1;
                        int a = (int) (Math.random() * 15000) + 1;
                        int b = (int) (Math.random() * 15000) + 1;

                        int min = Math.min(a, b);
                        int max = Math.max(a, b);

                        System.out.println("Número de ticket generado: " + ticket);
                        System.out.println("Rango válido: " + min + " - " + max);

                        if (ticket >= min && ticket <= max) {
                            System.out.println("¡Ticket apto para la compra!");

                            Localidad localidadSeleccionada = null;
                            for (int intentos = 0; intentos < 5; intentos++) {
                                int index = (int) (Math.random() * localidades.length);
                                if (localidades[index].getBoletosDisponibles() > 0) {
                                    localidadSeleccionada = localidades[index];
                                    break;
                                }
                            }

                            if (localidadSeleccionada == null) {
                                System.out.println("No hay localidades disponibles para esta compra.");
                                break;
                            }

                            System.out.println("Localidad asignada: " + localidadSeleccionada.getNombre());

                            int boletosVendidos = localidadSeleccionada.venderBoletos(
                                compradorActual.getCantidadBoletos(),
                                compradorActual.getPresupuestoMaximo()
                            );

                            if (boletosVendidos > 0) {
                                System.out.println("Compra exitosa. Se vendieron " + boletosVendidos + " boletos.");
                            } else {
                                System.out.println("No se pudieron vender boletos debido a disponibilidad o presupuesto.");
                            }
                        } else {
                            System.out.println("Ticket no apto para la compra.");
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n=== Disponibilidad Total ===");
                    for (Localidad loc : localidades) {
                        int vendidos = 20 - loc.getBoletosDisponibles();
                        System.out.println(loc.getNombre() + " -> Vendidos: " + vendidos + " | Disponibles: " + loc.getBoletosDisponibles());
                    }
                    break;
                case 4:
                    System.out.println("\n=== Consultar disponibilidad individual ===");
                    System.out.println("Seleccione la localidad:");
                    for (int i = 0; i < localidades.length; i++) {
                        System.out.println((i + 1) + ". " + localidades[i].getNombre());
                    }
                    System.out.print("Opción: ");
                    int opcionLoc = sc.nextInt();

                    if (opcionLoc >= 1 && opcionLoc <= localidades.length) {
                        Localidad seleccionada = localidades[opcionLoc - 1];
                        seleccionada.mostrarInfo();
                    } else {
                        System.out.println("Localidad inválida.");
                    }
                    break;

                case 5:
                    System.out.println("\n=== Reporte de Caja ===");
                    double total = 0;
                    for (Localidad loc : localidades) {
                        int vendidos = 20 - loc.getBoletosDisponibles();
                        double ingreso = vendidos * loc.getPrecio();
                        System.out.println(loc.getNombre() + " -> Ingreso: $" + ingreso);
                        total += ingreso;
                    }
                    System.out.println("Total generado: $" + total);
                    break;

                case 6:
                    System.out.println("Saliendo del programa...");
                    salir = true;
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        }

        sc.close();
    }
}
