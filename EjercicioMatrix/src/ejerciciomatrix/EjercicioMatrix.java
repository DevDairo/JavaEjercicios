
package ejerciciomatrix;

import java.util.Scanner;

/**
 *
 * Se necesita un programa que permita a un profesor cargar en las 3 primeras posiciones de cada fila las notas del alumno y que en un vector diferente se calculen los promedios.
 * 
 * Este vector debe tener la misma cantidad de posiciones que alumnos y coincidir en sus indices
 * 
 * Una vez realizados los cálculos, se desea mostras las 3 notas de cada alumno y el promedio correspondiente recorriendo la matriz.
 * @author corre
 */
public class EjercicioMatrix {

    public static void main(String[] args) {
        
        /*En una tabla de 4 filas y 3 columnas se guardan las notas de 4 alumnos de secundario. Cada fila corresponde a las notas de cada alumno.*/
        
        double notas[][]= new double[4][3];
        double promedios[]= new double[4];
        Scanner teclado= new Scanner(System.in);
        
        //notas[0].length es necesario, ya que la matriz no es cuadrada, pues si solo se pone notas.length ocasiona errores en este caso.
        for (int i = 0; i <notas.length; i++) {
            
            //Se pone el carteel fuera para que no salga en repetidas ocasiones.
           System.out.println("Ingrese las notas del alumno: "+i);
            for (int j = 0; j < notas[0].length;j++) {
                notas[i][j]=teclado.nextDouble();
            }            
        }
        
        /*Para calcular el promedio de cada fila, debemos tener  un vector auxiliar*/
        
        double total;
        for (int i = 0; i < notas.length; i++) {
            
            
            total=0;/*Inicialiamos la variable que suma las notas en 0 y una vez termine con la primer fila del indice, se reinicia en 0 para el siguiente alumno.*/
            
            for (int j = 0; j < notas[0].length; j++) {
                total=total+notas[i][j]; /*Realiza el recorrido de la fila 0, columna por columna, es decir 0,0; 0,1;0,2;*/
            }
            /*Una ve termina a ese alumno, calculamos el promedio fuera. Para ello con el vector promedios y aprovechando que usamos el mismo indice de la matriz para controlar el vector*/
            promedios[i]=total/notas[0].length;
        }
        
        //Por ultimo, mostramos las notas y promedios.
         for (int i = 0; i < notas.length; i++) {
             
             System.out.println("Las notas del alumno "+i+" son: ");
              for (int j = 0; j < notas[0].length; j++) {
                  System.out.println(notas[i][j]);
              }
             System.out.println("El promedio fue de "+promedios[i]);
         }
    }    
}
