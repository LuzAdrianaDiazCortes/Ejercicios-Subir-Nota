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
public class División2_6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        
        int num1, num2, Resultado;
        
        System.out.println("Digite el primer número: ");
        num1 = in.nextInt();
        System.out.println("Digite el segundo número: ");
        num2 = in.nextInt();
        
        if (num2 == 0 ){
            System.out.println("Error");   
        } else {
            Resultado = num1 / num2;
            
            System.out.println(" ");
            System.out.println("La división del número " + num1 + " entre el número " + num2 + " es: " + Resultado);
        }
        
           
    }
    
}
