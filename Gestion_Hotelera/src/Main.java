import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese nombre del huésped:");
        String nombre = sc.nextLine();
        System.out.println("Número de noches:");
        int noches = sc.nextInt();
        System.out.println("Tipo de habitación (1: Simple, 2: Suite, 3: Familiar):");
        int tipo = sc.nextInt();

        Habitacion habitacion = null;

        if (tipo == 1) {
            habitacion = new HabitacionSimple("H1", noches, true, false, false, 5);

            char op;
            do {
                System.out.println("Recargo (1: Room, 2: Lavanderia, 3: Parqueo, 4: Premium):");
                int r = sc.nextInt();

                ((HabitacionSimple) habitacion).agregarRecargo(r);

                System.out.println("¿Otro recargo? (s/n)");
                op = sc.next().charAt(0);

            } while (op == 's' || op == 'S');
        }

        else if (tipo == 2) {
            habitacion = new Suite("H2", noches, true, false, true, 50);
        }

        else if (tipo == 3) {
            habitacion = new HabitacionFamiliar("H3", noches, true, false, 5, 0.10);
        }

        if (habitacion.verificarDisponibilidad()) {

            double total = habitacion.calcularHospedaje();

            System.out.println("\n--- FACTURA ---");
            System.out.println("Cliente: " + nombre);
            habitacion.mostrarDetalles();
            System.out.println("Total a pagar: $" + total);

        } else {
            System.out.println("No disponible");
        }

        sc.close();
    }
}