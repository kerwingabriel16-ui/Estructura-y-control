/**
 * @author Kerwin Gabriel Vera Gima
 */
import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String contrasena;

        do {
            System.out.print("Ingrese la contraseña: ");
            contrasena = scanner.nextLine();

            if (!contrasena.equals("java2026")) {
                System.out.println("Contraseña incorrecta. Intente de nuevo.");
            }
        } while (!contrasena.equals("java2026"));

        System.out.println("Acceso concedido.");
    }
}