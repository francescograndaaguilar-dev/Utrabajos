/**
 *
 * @author franc
 */
import java.util.Scanner;

public class DiasSemana {
    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int dia;

        System.out.print("Ingrese un número entre 1 y 7: ");
       
        dia = leer.nextInt();
        
        switch (dia) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sábado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Número fuera de rango.");
        }

        leer.close();
    }
}
