
package ejerciciodowhile;

/**
 *En el caso de DO WHILE, se ejecuta por lo menos una vez y la condicion se evalua al final, por lo cual es un poco inseguro y menos utilizado que el WHILE.
 * @author corre
 */
public class EjercicioDoWhile {

    public static void main(String[] args) {
        
        int contador=0;
        
        do{
            System.out.println("Estoy en la vuelta numero:" +contador);
            
            contador=contador+1;
            
            
        } while(contador<10);    
        
        
        
    }
    
}
