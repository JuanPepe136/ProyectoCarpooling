package epn.edu.ec;

import java.util.Locale;
import java.util.Scanner;

public class MenuCarpooling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        // Instanciamos el sistema para un máximo de 5 rutas
        SistemaCarpooling sistema = new SistemaCarpooling(5);

        int opcion;
        do {
            System.out.println();
            System.out.println("=== SISTEMA DE CARPOOLING (EPN) ===");
            System.out.println("1. Registrar Vehículo y Publicar Ruta");
            System.out.println("2. Ver Rutas Disponibles");
            System.out.println("3. Reservar Asiento");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            while (!sc.hasNextInt()) {
                System.out.print("Ingrese una opción numérica: ");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el buffer de entrada

            switch (opcion) {
                case 1 -> {
                    System.out.println("\n--- NUEVA RUTA ---");
                    System.out.print("Placa del vehículo: ");
                    String placa = sc.nextLine();

                    System.out.print("Modelo del vehículo: ");
                    String modelo = sc.nextLine();

                    System.out.print("Capacidad máxima de pasajeros: ");
                    while (!sc.hasNextInt()) {
                        System.out.print("Ingrese un entero válido: ");
                        sc.next();
                    }
                    int capacidad = sc.nextInt();
                    sc.nextLine();

                    Vehiculo v = new Vehiculo(placa, modelo, capacidad);

                    System.out.print("Hora de salida (ej. 07:00 AM): ");
                    String hora = sc.nextLine();

                    System.out.print("Tarifa base ($): ");
                    while (!sc.hasNextDouble()) {
                        System.out.print("Ingrese un valor decimal (ej. 1.50): ");
                        sc.next();
                    }
                    double tarifa = sc.nextDouble();
                    sc.nextLine();

                    System.out.println("Tipo de ruta: 1) Normal  2) Estudiante (-10%)  3) Exprés (+recargo)");
                    System.out.print("Elija el tipo: ");
                    while (!sc.hasNextInt()) {
                        System.out.print("Ingrese 1, 2 o 3: ");
                        sc.next();
                    }
                    int tipo = sc.nextInt();
                    sc.nextLine();

                    Ruta r;
                    if (tipo == 2) {
                        r = new RutaEstudiante(v, hora, tarifa);
                    } else if (tipo == 3) {
                        System.out.print("Recargo exprés ($): ");
                        while (!sc.hasNextDouble()) {
                            System.out.print("Ingrese un valor decimal (ej. 0.50): ");
                            sc.next();
                        }
                        double recargo = sc.nextDouble();
                        sc.nextLine();
                        r = new RutaExpres(v, hora, tarifa, recargo);
                    } else {
                        r = new RutaNormal(v, hora, tarifa);
                    }

                    if (sistema.agregarRuta(r)) {
                        System.out.println("¡Ruta registrada y publicada con éxito!");
                    } else {
                        System.out.println("Error: El sistema está lleno o la ruta es inválida.");
                    }
                }
                case 2 -> {
                    System.out.println("\n--- RUTAS DISPONIBLES ---");
                    if (sistema.getContadorRutas() == 0) {
                        System.out.println("No hay rutas registradas en el sistema.");
                    } else {
                        sistema.listarRutas();
                    }
                }
                case 3 -> {
                    if (sistema.getContadorRutas() == 0) {
                        System.out.println("No hay rutas para reservar.");
                        break;
                    }
                    System.out.print("Número de ruta (1 a " + sistema.getContadorRutas() + "): ");
                    while (!sc.hasNextInt()) {
                        System.out.print("Ingrese un número válido: ");
                        sc.next();
                    }
                    int numRuta = sc.nextInt();

                    if (numRuta < 1 || numRuta > sistema.getContadorRutas()) {
                        System.out.println("Número de ruta fuera de rango.");
                        break;
                    }

                    System.out.print("Cantidad de asientos a reservar: ");
                    while (!sc.hasNextInt()) {
                        System.out.print("Ingrese una cantidad válida: ");
                        sc.next();
                    }
                    int cant = sc.nextInt();

                    Ruta r = sistema.getRuta(numRuta - 1);
                    if (r.reservar(cant)) {
                        System.out.printf(Locale.US,
                                "¡Reserva confirmada! Subtotal a pagar: $%.2f | Quedan %d asientos libres.%n",
                                r.calcularSubtotal(cant), r.getAsientosDisponibles());
                    } else {
                        System.out.println("ERROR: No se pudo realizar la reserva. Verifique el stock disponible.");
                    }
                }
                case 0 -> System.out.println("Cerrando el sistema de Carpooling.");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}