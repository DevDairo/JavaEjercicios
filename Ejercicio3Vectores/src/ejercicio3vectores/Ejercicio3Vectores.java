package ejercicio3vectores;

import java.util.Scanner;

/**
 * Realizar un programa que permita la carga de 15 numeros en un vector. Una vez
 * cargados, se necesita que el programa cuente e informe por pantalla cúantas
 * veces se cargó el número 3.
 *
 * @author corre
 */
public class Ejercicio3Vectores {

    public static void main(String[] args) {

        int numero[] = new int[15];

        Scanner teclado = new Scanner(System.in);

        for (int i = 0; i < 15; i++) {
            System.out.println("Ingrese el numero de la posicion " + i);
            numero[i] = teclado.nextInt();
        }

        //contar los numeros 3 ingresados
        int cont3 = 0;

        for (int i = 0; i < 15; i++) {
            if (numero[i] == 3) {
                cont3 = cont3 + 1;
            }
        }
        
        System.out.println("La cantidad de numeros 3 ingresados es "+cont3);
    }
}
