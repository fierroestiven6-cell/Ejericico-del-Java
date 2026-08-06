/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication3;
/**
 *
 * @author JORGE
 */
public class Productos_1{
        /*
    Programa básico que registre la información de los libros disponibles para
    préstamo.
    métodos:
    name,
    price, 
    quantity.
     */
    String name;
    double price;
    int quantity;
    /*
Para definir un método
Modificador de visibilidad: public
Tipo de retorno: void
Nombre del método: showInformation
Parámetros:()
     */
public void showInformation() {
    System.out.println("Producto: " + name);
    System.out.println("Precio: $" + price);
    System.out.println("Cantidad: " + quantity);
}
public double calculateInventoryValue() {
    return price * quantity;
}
}
