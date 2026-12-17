/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio07 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
 Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        double[] numeros = new double[10];
        double suma = 0;
        double promedio;
        double diferencia;
        String mensajeFinal = "";

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Ingrese un número");
            numeros[i] = entrada.nextDouble();
            suma = suma + numeros[i];
        }
        promedio = suma / numeros.length;

        for (int i = 0; i < numeros.length; i++) {
            // diferencia positiva: arriba del promedio; negativa: debajo
            diferencia = numeros[i] - promedio;
            mensajeFinal = String.format("%sNúmero: %.2f - diferencia: %.2f\n",
                    mensajeFinal,
                    numeros[i],
                    diferencia);
        }

        System.out.printf("Promedio: %.2f\n%s\n", promedio, mensajeFinal);
    }

}   
