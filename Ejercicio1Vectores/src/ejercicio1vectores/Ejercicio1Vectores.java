
package ejercicio1vectores;

import java.util.Scanner;

/**
 *LLevar a cabo un programa que incluya un vector que almacene los nombres: Alejandra, Leonardo, Rosa, Guillermo, Gabriel, Daniel, Luisa yLudmila. Realizar un recorrido del vector para cargar los datos y otro recorrido para mostrar los mismos por pantalla.
 * @author corre
 */
public class Ejercicio1Vectores {

    public static void main(String[] args) {
        
        String nombre[]= new String[8];
        
        Scanner teclado= new Scanner(System.in);
        
        for(int i=0; i<nombre.length;i++){
            System.out.println(" Ingrese el nombre que quiere guardar en el indice "+i);
            nombre[i]=teclado.nextLine();      
        }

        for(int i=0; i<nombre.length;i++){
            System.out.println(i+" Nombre guardado: "+nombre[i]);
      
        }

    }
    
}
