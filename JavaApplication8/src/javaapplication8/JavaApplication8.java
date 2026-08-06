/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication8;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author JORGE
 */
public class JavaApplication8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner juli=new Scanner(System.in);
        ArrayList<Pedido> listPedidos = new ArrayList<>();
        int option=0;
        int index=0;
        do {
        System.out.println("Welcome to the Restaurant");
        System.out.println("1. Register Order");
        System.out.println("2. Show Order");
        System.out.println("3. Exit");
        option = juli.nextInt();
        juli.nextLine();
        switch(option){
            case 1:
            Pedido pedido = new Pedido();
            System.out.print("Número del pedido: ");
            pedido.orderNumber = juli.nextInt();
            juli.nextLine();
            System.out.print("Fecha: ");
            pedido.date = juli.nextLine();
            System.out.print("Cliente: ");
            pedido.customer = juli.nextLine();
            pedido.dish = new Plato();
            System.out.print("Nombre del plato: ");
            pedido.dish.Dishname= juli.nextLine();
            System.out.print("Precio del plato: ");
            pedido.dish.price = juli.nextDouble();
            juli.nextLine();
            listPedidos.add(pedido);
            System.out.println("Pedido registrado correctamente.");
    break;
            case 2:
            System.out.print("Ingrese el índice del pedido: ");
            index = juli.nextInt();
            juli.nextLine();
            listPedidos.get(index - 1).showInformation();

    break;
            case 3:
            System.out.println("Goodbye!");
    break;
default:
    System.out.println("Invalid option.");
    break;
        }
        } while (option !=3);
    }
    
}
