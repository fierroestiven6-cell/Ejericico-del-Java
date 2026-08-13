/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication4;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author JORGE
 */
public class JavaApplication4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner pepe=new Scanner(System.in);
       ArrayList<Banco> listBanco= new ArrayList<>();
       int index=0;
       int option=0;
do {
            System.out.println("Welcome to the bank account ");
            System.out.println("1.Register");
            System.out.println("2.showInformation");
            System.out.println("3.Deposit");
            System.out.println("4.Withdraw");
            System.out.println("5.exit");
            option = pepe.nextInt();
            pepe.nextLine();
            switch (option) {   
            case 1:
               Banco cuenta = new Banco();
               System.out.print("Ingrese el número de cuenta: ");
               cuenta.accountNumber = pepe.nextLine();
               System.out.print("Ingrese el nombre del titular: ");
               cuenta.holderName = pepe.nextLine();
               System.out.print("Ingrese el saldo inicial:$");
               cuenta.balance = pepe.nextDouble();
               pepe.nextLine();
               listBanco.add(cuenta);
               System.out.println("Cuenta registrada correctamente.");

    break;
    
            case 2:
            System.out.print("Ingrese el índice de la cuenta: ");
            index = pepe.nextInt();
            pepe.nextLine();
            listBanco.get(index - 1).showInformation();
    break;
    
            case 3:
            System.out.print("Ingrese el índice de la cuenta: ");
            index = pepe.nextInt();

            System.out.print("Ingrese el valor a depositar: $");
            double deposito = pepe.nextDouble();
            pepe.nextLine();
            listBanco.get(index - 1).deposit(deposito);
            System.out.println("Depósito realizado correctamente.");
            System.out.println("Saldo actual: $" + listBanco.get(index - 1).balance);

    break;
    
            case 4:
           System.out.print("Ingrese el índice de la cuenta: ");
           index = pepe.nextInt();
           System.out.print("Ingrese el valor a retirar: $");
           double retiro = pepe.nextDouble();
           pepe.nextLine();
           listBanco.get(index - 1).withdraw(retiro);
           System.out.println("Saldo actual: $" + listBanco.get(index - 1).balance);

    break;
        case 5:
        System.out.println("Goodbye!");
        break;

    default:
        System.out.println("Invalid option.");
        break;
        
            }
} while (option != 5);
}
}


