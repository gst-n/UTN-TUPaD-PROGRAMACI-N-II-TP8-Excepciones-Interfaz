/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practico8.parte1;

import java.util.ArrayList;

/**
 *
 * @author gast-n
 */
public class Practico8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Cliente cl = new Cliente("Juan");
        Producto prod1 = new Producto("Monitor", 23232);
        Producto prod2 = new Producto("Sommier", 242455);
        Pedido pedido = new Pedido(cl);
        
        pedido.agregarPedido(prod1);
        pedido.agregarPedido(prod2);
        
        double total = pedido.calcularTotal();
        System.out.println("Total: "+ total);
        
        TarjetaCredito tc = new TarjetaCredito();
        double descuento = tc.aplicarDescuento(total);
        tc.procesarPago(descuento);
        
        pedido.cambiarEstado("Producto en preparacion");
    }
    
}
