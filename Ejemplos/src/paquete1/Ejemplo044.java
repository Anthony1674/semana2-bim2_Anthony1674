/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete1;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejemplo044 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        
        // arreglo de tipo entero
        int[] arreglo1 = new int[5];
       double prom;
        int suma = 0;
        String acumulador = "";
         int valor; 
        // System.out.println(arreglo1.length);
        // arreglo1[2] = 1000;
        for (int i = 0; i < arreglo1.length; i++) {
           System.out.println("ingrese un valor por favor ");
           valor = entrada.nextInt();
          arreglo1[i] = valor;
           if (arreglo1[i] >= 18 && arreglo1[i] >= 60) {
               arreglo1[i]=17;
               
            }
        }
        for (int i = 0; i < arreglo1.length; i++) {
            suma = suma + arreglo1[i];
            acumulador = String.format("%sSubíndice o Índice %d, "
                    + "con valor %d\n", 
                    acumulador,i, arreglo1[i]);
        }
         prom = (double)suma/ arreglo1.length;
        acumulador = String.format("%sLa suma total es: %d\n", 
                acumulador, suma);
        System.out.printf("%sEl promedio es : %2f\n" , acumulador , prom);
        
        
    }

}
