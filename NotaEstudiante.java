
import java.util.Scanner;

public class MayorMenor {
    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int numero;
        int mayor;
        int menor;

        System.out.print("Ingrese el número 1: ");
        numero = leer.nextInt();

        mayor = numero;
        menor = numero;

        for (int i = 2; i <= 10; i++) {

            System.out.print("Ingrese el número " + i + ": ");
            numero = leer.nextInt();

            if (numero > mayor) {
                mayor = numero;
            }

            if (numero < menor) {
                menor = numero;
            }
        }

        System.out.println("\nResultados:");
        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);

        leer.close();
    }
}