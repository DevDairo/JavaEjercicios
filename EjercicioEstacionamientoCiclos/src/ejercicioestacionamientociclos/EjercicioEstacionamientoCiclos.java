package ejercicioestacionamientociclos;

import java.util.Scanner;

/**
 * Un administrador de un estacionamiento necesita un programa que permita
 * calcular el total a pagar de varios clientes que utilizan el servicio
 *
 * El programa debe solicitar por teclado dos datos: la patente(placa), y el
 * tipo de estacionamiento
 *
 * los tipos de estacionamiento son 3
 *
 * 1. Por hora(cuyo valor es de $3 USD)
 *
 * 2. Media jornada(5 Horas) (cuyo valor total es de $15 USD y posee 5% de
 * descuento)
 *
 * 3. jornada completa(10 Horas)(cuyo valor fijo es de $30 USD y posee 10% de
 * descuento
 *
 * El programa debe calcular el monto a pagar para cada cliente en funcion del
 * tipo de estacionamiento seleccionado. La carga de datos debe continuar hasta
 * que el usuario ingrese la palabra "FIN" en lugar de la patente.
 *
 * Al finalizar, el programa debe mostrar por pantalla:
 *
 * La cantidad total de estacionamiento por hora La cantidad total de
 * estacionamiento por media jornada La cantidad total de estacionamiento por
 * jornada completa La suma de toda la plata por dia Por ende debemos acumular
 * la cantidad de dinero para lograr imprimirlo al final
 *
 * @author corre
 */
public class EjercicioEstacionamientoCiclos {

    public static void main(String[] args) {

        String placa = "";//Para inicializar el espacio en memoria dejamos la variable vacia
        int tipoServicio, canHoras, cont1 = 0, cont2 = 0, cont3 = 0;
        double total, totalDia = 0;
        Scanner teclado = new Scanner(System.in);

        while (!placa.equalsIgnoreCase("fin")) {

            System.out.println("Ingrese la placa de su vehiculo");
            placa = teclado.nextLine();

            if (!placa.equalsIgnoreCase("fin")) {

                System.out.println("Ingrese el tipos de servicio");
                System.out.println("Ingrese 1 para el servicio por hora");
                System.out.println("Ingrese 2 para el servicio de media jornada (5 horas)");
                System.out.println("Ingrese 3 para el servicio de jornada completa(10 horas)");
                teclado = new Scanner(System.in);
                tipoServicio = teclado.nextInt();

                if (tipoServicio <= 0 || tipoServicio > 3) {
                    System.out.println("No ingreso un tipo de servicio correcto");
                } else {
                    /*1. Por hora(cuyo valor es de $3 USD)*/

                    if (tipoServicio == 1) {
                        System.out.println("Ingrese la cantidad de horas que desea estacionar");
                        canHoras = teclado.nextInt();
                        total = canHoras * 3;

                        System.out.println("El total de su estacionamiento es de $" + total + " USD");
                        cont1 = cont1 + 1;
                        totalDia = totalDia + total;
                    } else {
                        /*2 Media jornada(5 Horas) (cuyo valor total es de $15 USD y posee 5% de descuento)*/

                        if (tipoServicio == 2) {
                            System.out.println(" El sevicio de media jornada corresponde a 5 horas y posee un descuento del 5%");
                            total = 15 - (15 * 0.05); // 15 USD - 5%
                            System.out.println("El total de su estacionamiento es de $" + total + " USD");
                            cont2 = cont2 + 1;
                            totalDia = totalDia + total;

                        } else {
                            /* 3. jornada completa(10 Horas)(cuyo valor fijo es de $30 USD y posee 10% de*/
                            System.out.println(" El sevicio de jornada completa corresponde a 10 horas y posee un descuento del 10%");
                            total = 30 - (30 * 0.10); // 30 USD - 10%
                            System.out.println("El total de su estacionamiento es de $" + total + " USD");
                            cont3 = cont3 + 1;
                            totalDia = totalDia + total;
                        }
                    }

                    System.out.println("***¡GRACIAS POR SU COMPRA!***");
                }

                /*Debido a que el ultimo valor ingresado es un int, y que el siguiente que debe ingresarse es un String, debemos reiniciar el Scanner, de lo contrario el programa cierra el proceso */
                teclado = new Scanner(System.in);
            }
        }
        System.out.println("======================================");
        System.out.println("Cantidadd de servicio por hora " + cont1);
        System.out.println("Cantidadd de servicio por media jornada " + cont2);
        System.out.println("Cantidadd de servicio por jornada completa " + cont3);

        System.out.println("El monto total recaudado en el dia es de $" + totalDia + " USD");

    }
}
