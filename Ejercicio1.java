/**
* @author Kerwin Gabriel Vera Gima
*/
import java.util.Locale;
import java.util.Scanner;
public class Ejercicio1 {
 public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
 scanner.useLocale(Locale.US);
 String nombre;
 int edad;
 String carrera;
 double estatura;
 System.out.print("Ingrese su nombre: ");
 nombre = scanner.nextLine();
 System.out.print("Ingrese su edad: ");
 edad = scanner.nextInt();
 scanner.nextLine();
 System.out.print("Ingrese su carrera: ");
 carrera = scanner.nextLine();
 System.out.print("Ingrese su estatura en metros (use punto, ej. 1.65): ");
 estatura = scanner.nextDouble();
 System.out.println();
 System.out.println("----- DATOS INGRESADOS -----");
 System.out.println("Nombre: " + nombre);
 System.out.println("Edad: " + edad + " años");
 System.out.println("Carrera: " + carrera);
 System.out.println("Estatura: " + estatura + " m");
 }
}