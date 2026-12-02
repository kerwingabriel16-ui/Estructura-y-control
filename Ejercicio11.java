/**
 * @author Kerwin Gabriel Vera Gima
 */
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio11 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        double numero;
        double mayor = 0;
        double menor = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + " de 10 (use punto para decimales): ");
            numero = scanner.nextDouble();

            if (i == 1) {
                mayor = numero;
                menor = numero;
            } else {
                if (numero > mayor) {
                    mayor = numero;
                }
                if (numero < menor) {
                    menor = numero;
                }
            }
        }

        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
    }
}