/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico8.parte2;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author gast-n
 */
public class LecturaArchivo {
        public static void main(String[] args) {
        String nombreArchivo = "mi_archivo.txt";

        try (BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: El archivo '" + nombreArchivo + "' no se encontró. " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error de lectura al procesar el archivo: " + e.getMessage());
        }
    }
    
}
