/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programacionorientadaobjetos;

import java.util.Scanner;

/**
 *
 * @author USUARIO
 */
public class Suma2_3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner in = new Scanner (System.in);
        
        double num1;
        double num2;
        double Resultado; 
        
        System.out.println("Digite el primer número: ");
        num1 = in.nextDouble(); 
        System.out.println("Digite el segundo número: ");
        num2 = in.nextDouble();
        
        Resultado = num1 + num2;
        
        System.out.println(" ");
        System.out.println("El producto del número " + num1 + " y el número " + num2 + " es igual a: " + Resultado);
    }
    
}
