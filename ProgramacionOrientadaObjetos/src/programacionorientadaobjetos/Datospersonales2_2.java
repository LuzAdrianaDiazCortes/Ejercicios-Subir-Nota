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
public class Datospersonales2_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String nombre;
        char genero;
        int edad;
        double salario;
        boolean transporte; 
        
        Scanner in = new Scanner (System.in);  
        
        //Datos solicitados
        
        System.out.println("Ingrese su nombre: ");
        nombre = in.next ();
        System.out.println("Ingrese su genero: ");
        genero = in.next().charAt (0);
        System.out.println("Ingrese su edad: ");
        edad = in.nextInt ();
        System.out.println("Ingrese su salario");
        salario = in.nextDouble ();
        System.out.println("¿Tiene vehiculo(verdadero = true, falso = false");
        transporte = in.nextBoolean ();
        
        //Imprimir los datos
        
        System.out.println("Su nombre es: " + nombre);
        System.out.println("Su genero es: " + genero);
        System.out.println("Usted tiene: " + edad + " años");
        System.out.println("Su salario es: " + salario + " pesos");
        System.out.println("¿Tiene vehiculo?: " + transporte);
            
    }
    
}
