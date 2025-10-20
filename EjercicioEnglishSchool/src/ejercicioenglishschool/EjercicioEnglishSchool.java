package ejercicioenglishschool;

import java.util.Scanner;

/**
 *
 * @author corre
 */
public class EjercicioEnglishSchool {

    public static void main(String[] args) {

        int age;

        Scanner teclado = new Scanner(System.in);

        System.out.println("*Welcome to English School*");
        System.out.println("Ingrese la edad del alumno");

        age = teclado.nextInt();

        //Para este ejercicio en el cual hay rango de edades, y, teniendo buenas practicas de desarrollo, usamos el if y else anidados.
        if (age >= 4 && age <= 6) {
            System.out.println("El horario del grupo KINDER, es de Lunes y Miercoles de 16 a 17hs");
        } else {
            if (age >= 7 && age <= 8) {
                System.out.println("El horario del grupo 1st year, es Mates y Jueves de 16:30 a 17:30 ");
            } else {
                if (age >= 9 && age <= 10) {
                    System.out.println("El horario del grupo 2nd year, es Martes y jueves 17:30 a 19hs ");
                } else {
                    if (age >= 11 && age <= 13) {
                        System.out.println("El horario del grupo 3rd year, es Lunes y Miercoles 17 a 18hs");
                    } else {
                        System.out.println("Ingreso una edad que no corresponde.");
                    }
                }
            }
        }
    }
}
