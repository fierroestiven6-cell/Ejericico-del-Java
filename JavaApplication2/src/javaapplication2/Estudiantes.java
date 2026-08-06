/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication2;

/**
 *
 * @author JORGE
 */
public class Estudiantes {
/*
    Programa básicos se necesita registrar la información de los
Estudiantes:
   
    métodos:
    age,
    grade,
    first name,
    last name

    atributos:
 */
    String firstName;
    String lastName;
    String grade;
    int age;
    /*
Para definir un constructor
Modificador de visibilidad: public
Nombre del constructor: Estudiante
Parámetros:
(String firstName, String lastName, int age, String grade)
*/
    public Estudiantes(String firstName, String lastName, int age, String grade) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.grade = grade;
    }
    public void showInformation() {
        System.out.println("Nombre: " + firstName + " " + lastName);
        System.out.println("Edad: " + age);
        System.out.println("Grado: " + grade);
    }
}
