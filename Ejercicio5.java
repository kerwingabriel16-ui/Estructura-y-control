/**
 * @author Kerwin Gabriel Vera Gima 
 */
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        double calificacion;

        System.out.print("Ingrese una calificación entre 0 y 10 (use punto, ej. 8.5): ");
        calificacion = scanner.nextDouble();

        if (calificacion < 0 || calificacion > 10) {
            System.out.println("Calificación inválida: debe estar entre 0 y 10.");
        } else if (calificacion >= 9) {
            System.out.println("Excelente");
        } else if (calificacion >= 8) {
            System.out.println("Muy Bueno");
        } else if (calificacion >= 7) {
            System.out.println("Bueno");
        } else if (calificacion >= 5) {
            System.out.println("Regular");
        } else {
            System.out.println("Deficiente");
        }
    }
}