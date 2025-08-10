import java.util.Scanner;

public class RegistroEstudiantes {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Máximo permitido
        final int MAX_ESTUDIANTES = 5;

        System.out.print("¿Cuántos estudiantes desea ingresar? (máximo 5): ");
        int cantidad = sc.nextInt();

        // Validar cantidad
        if (cantidad < 1 || cantidad > MAX_ESTUDIANTES) {
            System.out.println("Cantidad inválida. Debe ser entre 1 y " + MAX_ESTUDIANTES + ".");
            return;
        }

        // Arreglos para almacenar datos
        String[] nombres = new String[cantidad];
        double[] promedios = new double[cantidad];
        String[] estados = new String[cantidad];

        // Ingreso de datos
        for (int i = 0; i < cantidad; i++) {
            sc.nextLine(); // limpiar buffer
            System.out.println("\nEstudiante #" + (i + 1));

            // Nombre
            System.out.print("Nombre: ");
            nombres[i] = sc.nextLine();

            // Notas
            double[] notas = new double[3];
            for (int j = 0; j < 3; j++) {
                System.out.print("Nota " + (j + 1) + ": ");
                notas[j] = sc.nextDouble();
            }

            // Calcular promedio
            promedios[i] = calcularPromedio(notas);

            // Determinar estado
            if (aprueba(promedios[i])) {
                estados[i] = "Aprobado";
            } else {
                estados[i] = "Reprobado";
            }
        }

        // Mostrar resumen
        mostrarResumen(nombres, promedios, estados);
    }

    // Función para calcular promedio
    public static double calcularPromedio(double[] notas) {
        double suma = 0;
        for (double n : notas) {
            suma += n;
        }
        return suma / notas.length;
    }

    // Función booleana para saber si aprueba
    public static boolean aprueba(double promedio) {
        return promedio >= 61;
    }

    // Procedimiento para mostrar el resumen
    public static void mostrarResumen(String[] nombres, double[] promedios, String[] estados) {
        System.out.println("\n=== Resumen de Estudiantes ===");
        System.out.printf("%-15s %-10s %-10s%n", "Nombre", "Promedio", "Estado");
        System.out.println("---------------------------------------");
        for (int i = 0; i < nombres.length; i++) {
            System.out.printf("%-15s %-10.2f %-10s%n", nombres[i], promedios[i], estados[i]);
        }
    }
}