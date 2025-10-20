package ejerciciovectores;

import java.util.Scanner;

/**
 *
 * @author corre
 */
public class EjercicioVectores {

    public static void main(String[] args) {

        int numeros[] = new int[8];
        Scanner teclado = new Scanner(System.in);
        /*numeros[0]=15;
        numeros[1]=30;
        numeros[2]=96;
        numeros[3]=24;
        numeros[4]=65;
        numeros[5]=11;
        numeros[6]=13;
        numeros[7]=19;*/

        // EL metodo .length se usa para definir el tamaño del vector en ese momento.
        //numeros[i] la i representa la posicion o vuelta en el ciclo repetitivo
        //Recorrido y carga de datos
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Ingrese el valor para el indice " + i);
            numeros[i] = teclado.nextInt();

        }
        System.out.println("Los valores ingresados fueron: ");
        //Recorrido y muestra de datos
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Indice: " + i + " valor: " + numeros[i]);
        }
    }
}
