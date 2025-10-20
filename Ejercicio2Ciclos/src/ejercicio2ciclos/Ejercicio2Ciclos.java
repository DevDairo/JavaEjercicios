
package ejercicio2ciclos;

import java.util.Scanner;

/**
 *Realiar un programa que dado por teclado un limite numérico (por ejemplo 100), muestre en pantalla todos los numeros hasta ese limite (Empezando por 1)
 * @author corre
 */
public class Ejercicio2Ciclos {

    public static void main(String[] args) {

        int first;
        Scanner teclado= new Scanner(System.in);
        
        System.out.println("Establesca el limite para el ciclo");
        first=teclado.nextInt();
        
        for(int contador=0; contador<first; contador++){
            
            System.out.println(contador+1);
        }
                
        



    }
    
}
