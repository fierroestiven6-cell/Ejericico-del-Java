/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication6;

/**
 *
 * @author JORGE
 */
public class Empleado {
     /*
    Programa básico que registre vehiculo con su placa:
    
    métodos:
    
 name;
 position;
 baseSalary;
 overtimeHours;
     */
String name;
String position;
double baseSalary;
int overtimeHours; 
  /*
    Modificador de visibilidad: public
    Tipo de retorno: void
    Nombre del método: showInformation
    Parámetros: ()
*/
    public void showInformation() {
     System.out.println("Nombre: " + name);
    System.out.println("Cargo: " + position);
    System.out.println("Salario base: $" + baseSalary);
    System.out.println("Horas extras: " + overtimeHours);
    }
public double calculateFinalSalary() {
    return baseSalary + (overtimeHours * 10000);
}
}
