/**
 * @author Kerwin Gabriel Vera Gima
 */
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        double nota;

        System.out.print("Ingrese la nota del estudiante (use punto, ej. 7.5): ");
        nota = scanner.nextDouble();

        if (nota >= 7) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }
    }
}