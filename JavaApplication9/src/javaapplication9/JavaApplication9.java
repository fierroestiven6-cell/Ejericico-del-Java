/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication9;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author JORGE
 */
public class JavaApplication9 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner Mari=new Scanner(System.in);
       ArrayList<Inscripcion> listInscripcion = new ArrayList<>();
       int option=0;
       int index=0;
        do {
            System.out.println("Welcome to the University");
            System.out.println("1. Register Enrollment");
            System.out.println("2. Show Enrollment");
            System.out.println("3. Exit");
            option = Mari.nextInt();
            Mari.nextLine();
            switch(option){
                case 1:
                    Inscripcion inscripcion =new Inscripcion ();
                    inscripcion.student = new Estudiantes();
                    System.out.print("Nombre del estudiante: ");
                    inscripcion.student.name = Mari.nextLine();
                    System.out.print("Código del estudiante: ");
                    inscripcion.student.code = Mari.nextLine();
                    inscripcion.subject = new Asignatura();
                    System.out.print("Nombre de la asignatura: ");
                    inscripcion.subject.name = Mari.nextLine();
                    System.out.print("Cantidad de créditos: ");
                    inscripcion.subject.credits = Mari.nextInt();
                    Mari.nextLine();
                    listInscripcion.add(inscripcion);
                    System.out.println("Inscripción registrada correctamente.");
    break;
                case 2:
                 System.out.print("Ingrese el índice de la inscripción: ");
                index = Mari.nextInt();
                Mari.nextLine();
                listInscripcion.get(index - 1).showInformation();
    break;
                case 3:
                    System.out.println("Goodbay");
    break;
         default:
             System.out.println("Invalid option.");
            }
        } while (option !=3);

    }
    
}
