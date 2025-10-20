package ejercicio2vectores;

import java.util.Scanner;

/**
 * Realizar un programa que permita la carga de 10 números en un vector. Una vez
 * cargados, se necesita que el programa determine cual es el mayor y cual es el
 * menor de ellos.
 *
 * @author corre
 */
public class Ejercicio2Vectores {

    public static void main(String[] args) {

        int numero[] = new int[10];
        Scanner teclado = new Scanner(System.in);

        for (int i = 0; i < 10; i++) {
            System.out.println("Ingrese el numero que quiere guardar el numero en la posicion " + i);
            numero[i] = teclado.nextInt();

        }

        //Para encontrar el mayor necesitamos algo para comparar, por ello necesitamos una variable auxiliar. Podemos usar el valor del indice 0 int mayor=numero[0];, o usar un dato especial de java.
        int mayor = Integer.MIN_VALUE;
        for (int i = 0; i < 10; i++) {
            if (numero[i] > mayor) {
                mayor = numero[i];
            }
        }

        int menor = Integer.MAX_VALUE;
        for (int i = 0; i < 10; i++) {
            if (numero[i] < menor) {
                menor = numero[i];
            }
        }
        System.out.println(" El numero mayor de la lista es "+mayor);
        System.out.println("El numero menor de la lista es "+menor);
    }
}
