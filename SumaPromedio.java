/**
 *
 * @author franc
 */
import java.util.Scanner;
public class Perfil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nombre;
        int edad;
        String carrera; 
        double estatura;
        
        System.out.println("Escriba su nombre: ");
        nombre = sc.nextLine();
        System.out.println("Escriba su edad: ");
        edad = sc.nextInt();
        System.out.println("Escriba su carrera: ");
        carrera = sc.nextLine();
        sc.nextLine(); // Limpia el Enter pendiente
        System.out.println("Escriba su estatura ");
        estatura = sc.nextDouble();
        System.out.println("===============PERFIL=================== ");
        System.out.println("Su nombre es " + nombre);
        System.out.println("Su edad es " + edad);
        System.out.println("Su carrera es " + carrera);
        System.out.println("Su estatura es " + estatura );
                

        
    }
}
