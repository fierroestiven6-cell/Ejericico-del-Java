/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication5;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author JORGE
 */
public class JavaApplication5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner ivan=new Scanner(System.in);
       ArrayList<Vehiculo> listVehiculo= new ArrayList<>();
       int index=0;
       int option=0;
do {
    System.out.println("Welcome to the Vehicle Rental");
    System.out.println("1. Register");
    System.out.println("2. Show Information");
    System.out.println("3. Turn On");
    System.out.println("4. Turn Off");
    System.out.println("5. Travel");
    System.out.println("6. Exit");
    option = ivan.nextInt();
    ivan.nextLine();
            switch (option) { 
                case 1:
                Vehiculo vehiculo = new Vehiculo();
                System.out.print("Ingrese la placa: ");
                vehiculo.plate = ivan.nextLine();
                System.out.print("Ingrese la marca: ");
                vehiculo.brand = ivan.nextLine();
                System.out.print("Ingrese el modelo: ");
                vehiculo.model = ivan.nextLine();
                System.out.print("Ingrese la cantidad de combustible: ");
                vehiculo.fuel = ivan.nextDouble();
                ivan.nextLine();
                listVehiculo.add(vehiculo);
                System.out.println("Vehículo registrado correctamente.");
                break;
               
                case 2:
                System.out.print("Ingrese el índice del Vehículo: ");
                index = ivan.nextInt();
                ivan.nextLine();
                listVehiculo.get(index - 1).showInformation();
                break;
                case 3:
                System.out.print("Ingrese el índice del vehículo: ");
                index = ivan.nextInt();
                ivan.nextLine();
                listVehiculo.get(index - 1).turnOn();
                System.out.println("Vehículo encendido correctamente.");
               break; 
                case 4:
                System.out.print("Ingrese el índice del vehículo: ");
                index = ivan.nextInt();
                ivan.nextLine();
                listVehiculo.get(index - 1).turnOff();
                System.out.println("Vehículo apagado correctamente.");
    break;
                case 5:
                System.out.print("Ingrese el índice del Vehículo: ");
                index = ivan.nextInt();
                System.out.print("Ingrese la cantidad de combustible consumido: ");
                double combustible = ivan.nextDouble();
                ivan.nextLine();
                listVehiculo.get(index - 1).travel(combustible);
                System.out.println("Recorrido registrado correctamente.");
                System.out.println("Combustible restante: " +
                listVehiculo.get(index - 1).fuel + " litros");
    break;
                case 6:
                System.out.println("Goodbye!");
    break;
                default:
                System.out.println("Invalid option.");
    break;
            }  
    
} while (option != 6);
}
}
