
package ejercicio3ciclos;

/**
 *Realizar un programa que muestre por pantalla los números del 200 al 250 saltando de 2 en dos. La secuencia deberia sr: 200,202,204, etc.
 * @author corre
 */
public class Ejercicio3Ciclos {

    public static void main(String[] args) {
        
        for(int contador=200; contador<=250; contador=contador+2){
            System.out.println(contador);
        }
    }
    
}
