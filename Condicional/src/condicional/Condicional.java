
package condicional;

import java.util.Scanner;

public class Condicional {

    public static void main(String[] args) {

        int edad;
        Scanner teclado=new Scanner(System.in);
        System.out.println("Ingrese su edad");
        
        edad=teclado.nextInt();
        
        if(edad>18){
          System.out.println("Eres mayor de edad");    
        
        if(edad>40){
            System.out.println("Sos milenial");
                }   
        else{
            
        if(edad==18){
              System.out.println("Tienes 18 años.");
        } 
        else{
               System.out.println("Sos menor de edad");
           }
        }
     }
  }
}
    
