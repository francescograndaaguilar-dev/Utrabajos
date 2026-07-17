/**
 *
 * @author franc
 */
import java.util.Scanner;

public class Edad {
    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int edad;

        System.out.print("Ingrese la edad de la persona: ");
        edad = leer.nextInt();

        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        } else {
            System.out.println("No es mayor de edad.");
        }

        leer.close();
    }
}