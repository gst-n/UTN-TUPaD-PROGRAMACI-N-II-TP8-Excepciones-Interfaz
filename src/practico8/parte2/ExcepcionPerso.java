/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico8.parte2;

import java.util.Scanner;

/**
 *
 * @author gast-n
 */
public class ExcepcionPerso {
    public static void main(String[] args) throws EdadInvalidaException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese una edad entre 0 y 120");
        int edad = Integer.parseInt(sc.nextLine());
        if (edad < 0 || edad > 120){
            throw new EdadInvalidaException("La edad ingresada es invalida");
        }
    }
}
