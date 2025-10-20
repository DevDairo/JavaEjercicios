
package ejerciciowhile;

import java.util.Scanner;

/**
 *En la estructura WHILE la condicion siempre se evalua desde el inicio
 * @author corre
 */
public class EjercicioWhile {

    public static void main(String[] args) {
        
        //Ejemplo de bucle por un contador
        
        /*int contador=0;
        
        while(contador<10){
            
            System.out.println("Estoy en la vuelta numero "+contador);
            contador=contador+1;
        } */
    
        //Ejemplo de bucle controlador por centinela
        
        boolean bandera=true;
        Scanner teclado= new Scanner(System.in);
        String respuesta;
        
        while(bandera==true){
            System.out.println("El valor de mi bandera es: "+bandera);
            System.out.println("¿Estas actualmente inscrito? " +bandera);
            respuesta= teclado.next();
            
            if (respuesta.equalsIgnoreCase("si")) {
                bandera=false;
            }  
            System.out.println("------FINISH-----");
        }
    }
}
