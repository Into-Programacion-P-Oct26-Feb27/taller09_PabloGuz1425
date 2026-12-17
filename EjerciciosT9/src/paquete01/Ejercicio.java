/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete01;

import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        String nombreMarca;
        String[] arreglo = new String[5];
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println("Ingrese una Marca");
            nombreMarca = entrada.nextLine();
            arreglo[i] = nombreMarca;
            char inicial = nombreMarca.charAt(0);
            String inicialDos = String.valueOf(inicial);
            if (inicialDos.equals("A") || inicialDos.equals("C") || inicialDos.equals("T")){
                System.out.println("Error. Ingrese una marca que no empiece por las letras A, C, T");
            }else{
                arreglo[i] = nombreMarca;
            }
        }
        System.out.printf("Marca almacenada:\n");
        for ( int i = 0; i < arreglo.length; i++) {
            System.out.printf("Marca %d: %s%n", i + 1, arreglo[i]);
        }
                
        
    }

}
