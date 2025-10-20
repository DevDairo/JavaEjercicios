
package operadoresternarios;

     
import java.util.Scanner;
        //Programa que dependiendo del promedio de un alumno, diga si aprobo o no una ma
public class OperadoresTernarios {

    public static void main(String[] args) {
    
        //Declaramos variables
        double promedio;       
        String condicionFInal;
        Scanner teclado=new Scanner(System.in);
        
       //Pedimos al usuario ingresar el promedio
        System.out.println("Ingrese el promedio del estudiante");
        promedio=teclado.nextDouble();
        
        //Operador ternario
        
        condicionFInal= (promedio>=3) ? "Aprobado" : "Desaprobado";
        
        System.out.println("La condicion final del alumno es: "+ condicionFInal);
        
        //Con concluimos que reducen las lineas de codigo, sin necesidad de anidar condicionales if, else.
    }
    
}
