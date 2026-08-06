/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication3;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author JORGE
 */
public class JavaApplication3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
int option = 0;
int index = 0;
ArrayList<Productos_1> listProductos_1= new ArrayList<>();
Scanner rosa=new Scanner(System.in);
do {
            System.out.println("Welcome to the Supermarket ");
            System.out.println("1.Register");
            System.out.println("2.showInformation");
            System.out.println("3.Exit");
            option = rosa.nextInt();
            rosa.nextLine();
            switch (option) {   
                case 1:
                Productos_1 Producto = new Productos_1();
                System.out.println("Nombre de Producto:");
                Producto.name = rosa.nextLine();
                System.out.println("Ingrese el Precio");
                Producto.price = rosa.nextDouble();
                System.out.println("cantidad");
                Producto.quantity = rosa.nextInt();
                rosa.nextLine();
                listProductos_1.add(Producto);
                break;
                    case 2:
                    System.out.print("Ingrese el índice del producto: ");
                    index = rosa.nextInt();
                    rosa.nextLine();
                    listProductos_1.get(index - 1).showInformation();
                    System.out.println("Valor total del inventario: $" +
                    listProductos_1.get(index - 1).calculateInventoryValue());
                    break;
                   
                    case 3:
                        System.out.println("Goodbye!");
                        break;
                        default:
                        System.out.println("Invalid option.");
                        break;
            }                     
    } while (option != 3);
}
}