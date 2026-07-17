/**
 *
 * @author franc
 */
import java.util.Scanner;

public class Contrasena {
    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        String clave;

        System.out.print("Ingrese la contraseña: ");
        clave = leer.nextLine();

        while (!clave.equals("java2026")) {
            System.out.print("Contraseña incorrecta. Intente nuevamente: ");
            clave = leer.nextLine();
        }

        System.out.println("Acceso concedido.");

        leer.close();
    }
}
