/**
* @author Kerwin Gabriel Vera Gima
*/
import java.util.Scanner;
public class Ejercicio2 {
 public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
 int a;
 int b;
 System.out.print("Ingrese el primer número entero: ");
 a = scanner.nextInt();
 System.out.print("Ingrese el segundo número entero: ");
 b = scanner.nextInt();
 System.out.println("Suma: " + (a + b));
 System.out.println("Resta: " + (a - b));
 System.out.println("Multiplicación: " + (a * b));
 if (b == 0) {
 System.out.println("División: no se puede dividir para cero");
 System.out.println("Residuo: no se puede calcular con cero");
 } else {
 System.out.println("División: " + ((double) a / b));
 System.out.println("Residuo: " + (a % b));
 }
 }
}