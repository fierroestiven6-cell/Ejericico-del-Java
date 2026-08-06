/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication10;

/**
 *
 * @author JORGE
 */
class Cliente {
    /*
    Atributos:
    name;
    email;
    id;
    */
    String name;
    String email;
    String id;
    /*
    Método:
    showInformation()
    */
    public void showInformation() {
        System.out.println("Nombre: " + name);
        System.out.println("Correo electrónico: " + email);
        System.out.println("Número de identificación: " + id);
    }
}

