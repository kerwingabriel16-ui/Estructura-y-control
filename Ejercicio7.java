/**
 * @author Kerwin Gabriel Vera Gima
 */
import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numero;
        int cantidad = 0;
        int suma = 0;

        System.out.print("Ingrese un número positivo (negativo para terminar): ");
        numero = scanner.nextInt();

        while (numero >= 0) {
            cantidad = cantidad + 1;
            suma = suma + numero;

            System.out.print("Ingrese un número positivo (negativo para terminar): ");
            numero = scanner.nextInt();
        }

        System.out.println("Cantidad de números ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);
    }
}