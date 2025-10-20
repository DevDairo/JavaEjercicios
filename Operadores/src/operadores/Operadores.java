package operadores;

//La libreria de Scanner
import java.util.Scanner;

public class Operadores {

    public static void main(String[] args) {
        
        //Scanner nos permite ingresar datos a traves del teclado
        
        Scanner teclado = new Scanner(System.in);
        
        int num1, num2, suma;

        System.out.println("Ingresa el primer numero");
        //nextInt para ingresar el numero
        num1= teclado.nextInt();
        
         System.out.println("Ingresa el segundo numero");
        num2=teclado.nextInt();
    
        suma=num1+num2;
        
        System.out.println("La suma entre "+num1+" y, "+num2+" es "+suma);
    }
    
}
