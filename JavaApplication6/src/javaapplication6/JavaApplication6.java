/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication6;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author JORGE
 */
public class JavaApplication6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
 Scanner Steven=new Scanner(System.in);
       ArrayList<Empleado> listEmpleado= new ArrayList<>();
       int index=0;
       int option=0;
    do {
        System.out.println("Welcome to the Company");   
        System.out.println("1. Register");
        System.out.println("2. ShowInformation");
        System.out.println("3. Exit");
        option = Steven.nextInt();
        Steven.nextLine();
        switch (option) { 
            case 1:
            Empleado empleado = new Empleado();
            System.out.print("Nombre: ");
            empleado.name = Steven.nextLine();
            System.out.print("Cargo: ");
            empleado.position = Steven.nextLine();
            System.out.print("Salario base: $");
            empleado.baseSalary = Steven.nextDouble();
            System.out.print("Horas extras: $ ");
            empleado.overtimeHours = Steven.nextInt();
            Steven.nextLine();
            listEmpleado.add(empleado);
            System.out.println("Empleado registrado correctamente.");
    break;
            case 2:
            System.out.print("Ingrese el índice del empleado: ");
            index = Steven.nextInt();
            Steven.nextLine();
            listEmpleado.get(index - 1).showInformation();

    System.out.println("Salario final: $" + listEmpleado.get(index - 1).calculateFinalSalary());
    break;
            case 3:
                   System.out.println("Goodbay");
                   break;
            default:
                System.out.println("Invalid option.");
}
    }while(option !=3);
}
}

