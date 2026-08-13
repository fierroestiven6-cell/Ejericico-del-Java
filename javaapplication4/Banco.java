/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication4;

/**
 *
 * @author JORGE
 */
public class Banco{
   /*
    Programa básico que registre almacenar cuenta bancaria:
    
    métodos:
    cuentaBancaria,
    titular, 
    saldo.
    
     */
    String accountNumber;
    String holderName;
    double balance;
    /*
Para definir un método

Modificador de visibilidad: public
Tipo de retorno: void
Nombre del método: showInformation
Parámetros: ()
}
*/
    public void showInformation() {
    System.out.println("Número de cuenta: " + accountNumber);
    System.out.println("Titular: " + holderName);
    System.out.println("Saldo: $" + balance);
}
    public void deposit(double amount) {
    balance += amount;
        }
    void withdraw(double retiro) {   
        if (retiro <= balance) {
            balance -= retiro;
            System.out.println("Retiro realizado correctamente.");
            System.out.println("Nuevo saldo: $" + balance);
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }
}
