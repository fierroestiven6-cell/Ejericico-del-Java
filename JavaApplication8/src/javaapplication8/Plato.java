/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication8;

/**
 *
 * @author JORGE
 */
public class Plato {
      /*
    Programa básico que registre Plato:
    orderNumber;
    date;
    customer;
    dish;
    Dishname;
    price;
    */
    String Dishname;
    double price;

    /*
    Modificador de visibilidad: public
    Tipo de retorno: void
    Nombre del método: showInformation
    Parámetros: ()
    */
      public void showInformation() {
        System.out.println("Nombre del plato: " + Dishname);
        System.out.println("Precio: $" + price);
    }
}