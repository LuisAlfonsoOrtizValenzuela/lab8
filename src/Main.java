import java.time.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== CONTROL DE ASISTENCIA ===");
            System.out.println("1. Poner un ingreso");
            System.out.println("2. poner una salida");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");

            int opcion;
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("no exixte esa opcion");
                continue;
            }

            if (opcion == 3) {
                System.out.println("chiauu...");
                break;
            }

            System.out.print("RUT |11.111.111-1|: ");
            String rut = scanner.nextLine();

            System.out.print("Nombre completo: ");
            String nombre = scanner.nextLine();

            System.out.print("Hora (HH:MM): ");
            String horau = scanner.nextLine();

            try {
                LocalTime hora = LocalTime.parse(horau);
                Empleado emp = new Empleado(rut, nombre);

                if (opcion == 1) {
                    emp.setInicio(hora);
                    emp.guardarIngreso();
                } else if (opcion == 2) {
                    emp.setSalida(hora);
                    emp.guardarSalida();
                }
            } catch (Exception e) {
                System.out.println("ERROR AL GUARDAR " + e.getMessage());
            }
        }
        scanner.close();
    }
}