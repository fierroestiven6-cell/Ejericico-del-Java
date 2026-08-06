/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication10;
import java.util.ArrayList;

/**
 *
 * @author JORGE
 */
public class Compra {
    /*
    Metodos:
    purchaseNumber;
    date;
    customer;
    */
   int purchaseNumber;
   String date;
   Cliente customer;
       ArrayList<Producto> productList = new ArrayList<>();
       public void showInformation() {
       System.out.println("Número de compra: "+purchaseNumber);
       System.out.println("Fecha"+date);
       System.out.println("Número de compra: " + purchaseNumber);
       System.out.println("Fecha: " + date);
       System.out.println("Cliente:");
       customer.showInformation();
}
    public double calculateTotal() {
    double total = 0;
    for (Producto producto : productList) {
         total += producto.price * producto.quantity;
    }
    return total;
    }
}