/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico8.parte1;

import java.util.ArrayList;

/**
 *
 * @author gast-n
 */
public class Pedido implements Pagable, Notificable, PagoConDesuento {
    private ArrayList<Producto> listaProductos = new ArrayList<>();
    double total;
    private String estado;
    private Cliente cliente;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
    }
    public ArrayList<Producto> agregarPedido(Producto pr){
        listaProductos.add(pr);
        return listaProductos;
    }
    
    @Override
    public double calcularTotal() {
        for (Producto p : listaProductos) {
            total += p.precio;
        }
        return total;
    }

    public void notificacion(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    @Override
    public void procesarPago() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void aplicarDescuento() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public void cambiarEstado(String estado){
        this.estado = estado;
    }
}
