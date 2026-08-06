/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication10;

/**
 *
 * @author JORGE
 */
public class Producto {
    /*
    atributos
    name;
    price;
    quantity;
    */
    String name;
    double price;
    int quantity;
    /*
    Método:
    showInformation()
    */

    public void showInformation() {
        System.out.println("Nombre: " + name);
        System.out.println("Precio: $" + price);
        System.out.println("Cantidad: " + quantity);
    }
}
