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
public class UsoTryWithResources {
    public static void main(String[] args) throws FileNotFoundException, IOException{
        String rutaArchivo = "txt";
        
        try(BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo))){
            String linea;
            while((linea = lector.readLine()) != null){
                System.out.println(linea);
            }
        }catch(IOException ex){
            System.out.println("Error al leer el archivoo" + ex.getMessage());
        }
    }
}
