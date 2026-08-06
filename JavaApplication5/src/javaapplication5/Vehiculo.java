/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication5;

/**
 *
 * @author JORGE
 */
public class Vehiculo {
    /*
    Programa básico que registre vehiculo con su placa:
    
    métodos:
    
 plate;
 brand;
 model;
 fuel;
 engineOn;
    
     */
String plate;
String brand;
String model;
double fuel;
boolean engineOn;
    /*
Para definir un método

Modificador de visibilidad: public
Tipo de retorno: void
Nombre del método: showInformation
Parámetros: ()
*/
    public void showInformation() {
    System.out.println("Número de placa: " + plate);
    System.out.println("Marca de Vehiculo: " + brand);
    System.out.println("los Tipos de Modelos:" + model);
    System.out.println("Combustible: " + fuel + " litros");
    System.out.println("Motor encendido: " + engineOn);
}
 
public void turnOn() {
    engineOn = true;
}
public void turnOff() {
    engineOn = false;
}
public void travel(double fuelUsed) {
    fuel = fuel - fuelUsed;
}
}