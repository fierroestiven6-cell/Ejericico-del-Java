/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication9;

/**
 *
 * @author JORGE
 */
public class Inscripcion {
    /*
    Metodos
    student;
    subject;
    */
    Estudiantes student;
    Asignatura subject;
    /*
    Modificador de visibilidad: public
    Tipo de retorno: void
    Nombre del método: showInformation
    Parámetros: ()
    */
    public void showInformation() {
        System.out.println("===== INSCRIPCIÓN =====");
        student.showInformation();
        subject.showInformation();
    }
}