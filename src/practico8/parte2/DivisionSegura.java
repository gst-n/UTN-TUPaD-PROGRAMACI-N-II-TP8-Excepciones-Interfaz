/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico8.parte2;

import com.sun.source.tree.TryTree;
import java.util.Scanner;

/**
 *
 * @author gast-n
 */
public class DivisionSegura {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("ingrese numerador: ");
            int a = sc.nextInt();

            System.out.println("ingrese divisor: ");
            int b = sc.nextInt();

            int resultado = a / b;
            System.out.println("Resultado: " + resultado);
        }catch (ArithmeticException excepcion1){
                System.out.println("Error al dividir por cero");
        }

    }
}
