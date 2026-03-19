/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareasemana14;

/**
 *
 * @author USUARIO
 */
import java.util.Scanner;

public class TAREASEMANA14 {

    public static void main(String[] args) {
       // Creamos un objeto para leer datos del teclado
       Scanner leer = new Scanner(System.in);
       
       System.out.println("--- Cálculo del Área de un Rectángulo ---");
       
       // Pedimos los datos al usuario
       System.out.print("Ingresa la base: ");
       double b = leer.nextDouble();
       
       System.out.print("Ingresa la altura: ");
       double h = leer.nextDouble();
       
       // LLAMADA A LA FUNCIÓN: Guardamos lo que la función devuelve en una variable
       double resultado = calcularArea(b, h);
       
       // MOSTRAR EL RESULTADO
       System.out.println("El área total es: " + resultado);
       
    }
    
    // DEFINICIÓN DE LA FUNCIÓN
    // public static: para poder usarla en el main
    // double: es el tipo de dato que va a RETORNAR
    // (double base, double altura): son los PARÁMETROS de entrada
    public static double calcularArea(double base, double altura) {
        double area = base * altura;
        return area; // USO DE RETURN: envía el valor de vuelta al main
    }
}
