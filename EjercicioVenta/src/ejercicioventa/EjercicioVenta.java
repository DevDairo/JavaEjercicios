package ejercicioventa;

import java.util.Scanner;

/**
 * Como primer punto, vamos a realizarle a una tienda un sistema de venta, en el
 * cual, si quieren realizar una compra de menos de 5 paquetes lance un cartel
 * que diga "No es posible vender menos de 5 paquetes", si la venta es entre 5 a
 * 15 paquetes " El envio es de 10 dolares" y si la compra es de mas de 15
 * paquetes "El envio es totalmente gratuito"
 *
 * Una vez realizado el algoritmo, vamos a escalar el sistema. Agregando la
 * funcionalidad del monto total de la compra, si el monto total es inferior a
 * 100 USD no tiene promociones e informar la cantidad de dolares que le faltan
 * para la promocion, si el monto supera los 100 USD pero es menor a 300 USD
 * tiene un descuento del 5% sobre el total -Especificando el nuevo monto total
 * con descuento-, y, si el monto supera los 300 USD se le informa que tiene un
 * descuento del 10% especificando el nuevo monto total con descuento.
 */
public class EjercicioVenta {

    public static void main(String[] args) {

        int paquetes;
        double monto, diferencia, descuento, totaldes;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de paquetes");
        paquetes = teclado.nextInt();
        //Casos posibles
        if (paquetes < 5 && paquetes<0) {
 
            System.out.println("No es posible vender menos de 5 paquetes");
        } else {

            System.out.println("Ingrese el monto total de la compra");
            //Para no tener problemas de compatibilidad, reutilizamos y reiniciamos la variable teclado que permite ingresar los valores.

            teclado = new Scanner(System.in);
            monto = teclado.nextDouble();

            if (paquetes >= 5 && paquetes <= 15) {
                System.out.println("El valor del envio es 10 dolares");
                monto = monto + 10;
            } else {
               
                    System.out.println("El envio es totalmente gratuito");
                }

                if (monto < 100) {

                    diferencia = 100 - monto;
                    System.out.println("No tiene promociones, le hacen falta " + diferencia + " USD de diferencia para obtener promociones.");

                }else{

                    if (monto >= 100 && monto <= 300) {

                        descuento = monto * 0.05;
                        totaldes = monto - descuento;
                        System.out.println("Por la compra tiene un descuento del 5%. El monto total con descuento es de " + totaldes);
                    } else {
                        descuento = monto * 0.10;
                        totaldes = monto - descuento;
                        System.out.println("Por la compra tiene un descuento del 10%. El monto total con descuento es de " + totaldes);
                    }
                }
            }
        }
    }