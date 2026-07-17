/**
 *
 * @author franc
 */
import java.util.Scanner;

public class NotaEstudiante {
    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        double nota;

        System.out.print("Ingrese la nota del estudiante: ");
        nota = leer.nextDouble();

        if (nota >= 7) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }

        leer.close();
    }
}