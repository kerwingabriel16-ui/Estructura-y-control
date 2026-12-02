/**
 * @author Kerwin Gabriel Vera Gima
 */
import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int edad;

        System.out.print("Ingrese la edad: ");
        edad = scanner.nextInt();

        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        }
    }
}