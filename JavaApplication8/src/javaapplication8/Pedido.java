/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication8;

/**
 *
 * @author JORGE
 */
public class Pedido {
    /*
      Programa básico que registre Pedido:
    orderNumber;
    date;
    customer;
    dish;
    */
    
    int orderNumber;
    String date;
    String customer;
    Plato dish;

    /*
    Modificador de visibilidad: public
    Tipo de retorno: void
    Nombre del método: showInformation
    Parámetros: ()
    */
    public void showInformation() {
        System.out.println("Número del pedido: " + orderNumber);
        System.out.println("Fecha: " + date);
        System.out.println("Cliente: " + customer);
        dish.showInformation();
    }
}
