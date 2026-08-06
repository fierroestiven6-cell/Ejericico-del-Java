/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication10;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author JORGE
 */
public class JavaApplication10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner feliz = new Scanner(System.in);
       ArrayList<Compra> listCompra = new ArrayList<>();
       int option = 0;
       int index = 0;
do {

    System.out.println("Welcome to the Online Store");
    System.out.println("1. Register Purchase");
    System.out.println("2. Show Purchase");
    System.out.println("3. Exit");
    option = feliz.nextInt();
    feliz.nextLine();
switch (option) {
        case 1:
            Compra compra = new Compra();
            System.out.print("Número de compra: ");
            compra.purchaseNumber = feliz.nextInt();
            feliz.nextLine();
            System.out.print("Fecha: ");
            compra.date = feliz.nextLine();
            compra.customer = new Cliente();
            System.out.print("Nombre del cliente: ");
            compra.customer.name = feliz.nextLine();
            System.out.print("Correo electrónico del cliente: ");
            compra.customer.email = feliz.nextLine();
            System.out.print("ID del cliente: ");
            compra.customer.id = feliz.nextLine();
            
            Producto producto = new Producto();
            System.out.print("Nombre del producto: ");
            producto.name = feliz.nextLine();
            System.out.print("Precio del producto: ");
            producto.price = feliz.nextDouble();
            System.out.print("Cantidad del producto: ");
            producto.quantity = feliz.nextInt();
            feliz.nextLine();
            compra.productList.add(producto);
            listCompra.add(compra);
              System.out.println("Compra registrada con éxito.");
    break;
        case 2:  
    if (listCompra.isEmpty()) {
        System.out.println("No hay compras registradas.");
    } else {
        for (Compra Compra : listCompra) {
            Compra.showInformation();
            System.out.println("Total: $" + Compra.calculateTotal());
            System.out.println("---------------------------");
        }
    }
    break;
        case 3:
            System.out.println("Goodbay");
        default:
            System.out.println("invalid option");
    }
}while(option !=3);
}
}
