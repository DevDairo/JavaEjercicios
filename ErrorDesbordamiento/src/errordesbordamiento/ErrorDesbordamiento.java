
package errordesbordamiento;

/**
 *El error por desbordamiento es cuando se quiere acceder a una posicion que no existe en memoria, ocasionando un error que automaticamente cancela el proceso.
 * @author corre
 */
public class ErrorDesbordamiento {

    public static void main(String[] args) {
        
        int vector[]= new  int[3];
        
        vector[0]=2;
        vector[1]=5;       
        vector[2]=1;
        
       for(int i=0; i<4; i++){
           System.out.println("Valor "+vector[i]);
       }
        
    }
    
}
