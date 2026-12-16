/*

 */
package paquete1;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejemplo14 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        int[] edades = {34, 21, 22, 10, 11, 29, 32};
        int sumaEdades = 0;
        String cadenaFinal = "";
        for (int i = 0; i < edades.length; i++) {
            // solo se sumará las edade de posiciones pares
            if (i % 2 == 0) {
                sumaEdades = sumaEdades + edades[i];
                cadenaFinal = String.format("%sEdad agregada %d\n",
                        cadenaFinal,
                        edades[i]);
            }
        }
        cadenaFinal = String.format("%sSuma de edades es %d\n", 
                cadenaFinal,
                sumaEdades);
        
        System.out.printf("%s\n", cadenaFinal);

    }

}
