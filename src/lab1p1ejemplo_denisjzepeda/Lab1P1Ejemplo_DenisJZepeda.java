/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab1p1ejemplo_denisjzepeda;

import java.util.Scanner;

/**
 *
 * @author MARY
 */
public class Lab1P1Ejemplo_DenisJZepeda {

    public static Scanner leer = new Scanner (System.in);
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        System.out.println("Ingrese un nuero entero: ");
        
        int num = leer.nextInt();
        
        if (num%2==0) {
            System.out.println("El numero es par");
            
        } else {
            System.out.println("El numero es Impar");
        }
    }
    
}
