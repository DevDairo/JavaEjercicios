
package ejemplomatrices;

import java.util.Scanner;

/**
 *
 * @author corre
 */
public class EjemploMatrices {

    public static void main(String[] args) {
        
        /*Ejemplo matriz cuadrada.
        int matriz[][]= new int[3][3];

        Scanner teclado= new Scanner(System.in);
        //Recorido y carga de la matriz
        for(int i=0; i<matriz.length; i++){
            for(int j=0; j<matriz.length; j++){
                System.out.println("Ingrese el valor para la fila "+i+" columna"+j);
                matriz [i][j]=teclado.nextInt();
            }
        }
        
        //Recorrido y muestra de la matriz
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                System.out.println("Fila "+i+" columna "+j+" valor "+ matriz[i][j]);
            }
        }*/
        
        
        
        //En el caso de una matriz, para el correcto funcionamiento de esta, se debe ingresar en la condicion del ciclo for variable[0].length
        int matriz[][]= new int[3][4];

        Scanner teclado= new Scanner(System.in);
        //Recorido y carga de la matriz
        for(int i=0; i<matriz.length; i++){
            for(int j=0; j<matriz[0].length; j++){
                System.out.println("Ingrese el valor para la fila "+i+" columna"+j);
                matriz [i][j]=teclado.nextInt();
            }
        }
        
        //Recorrido y muestra de la matriz
        for(int i=0; i<matriz.length; i++){
            for(int j=0; j<matriz[0].length; j++){
                System.out.println("Fila "+i+" columna "+j+" valor "+ matriz[i][j]);
            }
        }
        
        
    }
              
    
}
