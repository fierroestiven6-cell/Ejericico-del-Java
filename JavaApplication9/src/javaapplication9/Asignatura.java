/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication9;

/**
 *
 * @author JORGE
 */
public class Asignatura {
    /*
    Metodos:
    name;
    credits;
    */
    String name;
    int credits;
    /*
    Modificador de visibilidad: public
    Tipo de retorno: void
    Nombre del método: showInformation
    Parámetros: ()
    */
    public void showInformation() {
        System.out.println("Asignatura: " + name);
        System.out.println("Créditos: " + credits);
    }
}
