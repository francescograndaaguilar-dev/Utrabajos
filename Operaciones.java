/**
 *
 * @author franc
 */
import java.util.Scanner;

public class NumerosPositivos {
    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int numero;
        int cantidad = 0;
        int suma = 0;

        System.out.print("Ingrese un número positivo (un negativo para terminar): ");
        numero = leer.nextInt();

        while (numero >= 0) {

            cantidad++;
            suma += numero;

            System.out.print("Ingrese otro número positivo (un negativo para terminar): ");
            numero = leer.nextInt();
        }

        System.out.println("Resultados:");
        System.out.println("Cantidad de números ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);

        leer.close();
    }
}