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
public class Ejercicio06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        String[] productos = {"Cafe tradicional", "Cafe frances",
            "Cafe aleman"};
        double[] precios = {1.5, 2.1, 2.3};
        int opcion;
        int tazas;
        int posicion;
        double valor;
        double total = 0;
        String mensajeFinal = "El usuario ha comprado:\n\n";

        do {
            System.out.println("Seleccione un producto (0 para terminar)");
            for (int i = 0; i < productos.length; i++) {
                System.out.printf("%d. %s $%.2f\n",
                        i + 1, productos[i], precios[i]);
            }
            opcion = entrada.nextInt();

            if (opcion >= 1 && opcion <= productos.length) {
                posicion = opcion - 1;
                System.out.println("Ingrese el numero de tazas");
                tazas = entrada.nextInt();

                if (tazas > 0) {
                    valor = tazas * precios[posicion];
                    total = total + valor;
                    mensajeFinal = String.format("%s  %s (%d t), "
                            + "valor a cancelar $%.2f\n",
                            mensajeFinal,
                            productos[posicion],
                            tazas,
                            valor);
                } else {
                    System.out.println("Numero de tazas no va"
                            + "lido");
                }
            } else {
                if (opcion != 0) {
                    System.out.println("Opcion fuera de rango");
                }
            }
        } while (opcion != 0);

        mensajeFinal = String.format("%s\nTotal a pagar: %.2f\n",
                mensajeFinal,
                total);

        System.out.printf("%s\n", mensajeFinal);
    }

}
