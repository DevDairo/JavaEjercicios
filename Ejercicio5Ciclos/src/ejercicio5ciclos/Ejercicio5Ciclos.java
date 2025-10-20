
package ejercicio5ciclos;

import java.util.Scanner;

/**
 *Realizar un programa que muestre en pantalla palabras que sean ingresadas por teclado hasta que se ingrese la palabra salir.
 * @author corre
 */
public class Ejercicio5Ciclos {

    public static void main(String[] args) {
        
        boolean exit=true;
        Scanner teclado= new Scanner(System.in);
        String respuesta;
        
        while(exit==true){
            System.out.println("Ingrese la palabra");

            respuesta= teclado.next();
            
            System.out.println("La palabra ingresada fue: "+respuesta);
            
            if (respuesta.equalsIgnoreCase("salir")) {
                exit=false;
            }  
            System.out.println("------------------");
        }
        if (exit==false) {
               System.out.println("Finalizaste el ciclo");
        }
     
    }
    
}
