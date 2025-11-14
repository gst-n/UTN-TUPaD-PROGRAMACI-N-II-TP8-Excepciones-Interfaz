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
public class ConversionCadenaNu {
    public static void main(String[] args) {


    Scanner sc = new Scanner(System.in);

    try {
            System.out.print("Ingrese el texto a convertir: ");
            String texto = sc.nextLine();
            int convertido = Integer.parseInt(texto);
            System.out.println(convertido);

        }catch (NumberFormatException e){
            System.out.println("El texto ingresado no puede ser convertido ");
        }
    }
}
