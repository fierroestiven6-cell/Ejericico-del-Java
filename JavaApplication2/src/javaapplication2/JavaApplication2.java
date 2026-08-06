/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication2;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author JORGE
 */
public class JavaApplication2 {
    /**
     * @param args the command line arguments
     */
public static void main(String[] args) {
int option = 0;
int index = 0;
ArrayList<Estudiantes> listEstudiantes = new ArrayList<>();
Scanner rosana=new Scanner(System.in);
do {
            System.out.println("Welcome to the School");
            System.out.println("1.Register");
            System.out.println("2.showInformation");
            System.out.println("3.Exit");
            option = rosana.nextInt();
            rosana.nextLine();
            switch (option) {   
            case 1:
    System.out.print("Nombre: ");
    String firstName = rosana.nextLine();
    System.out.print("Apellido: ");
    String lastName = rosana.nextLine();
    System.out.print("Edad: ");
    int age = rosana.nextInt();
    rosana.nextLine();
    System.out.print("Grado: ");
    String grade = rosana.nextLine();
    Estudiantes estudiante = new Estudiantes(firstName, lastName, age, grade);
    listEstudiantes.add(estudiante);
    break;
            case 2:
                
    System.out.println("¿Cómo desea buscar el estudiante?");
    System.out.println("1. Por índice");
    System.out.println("2. Por nombre");
    int buscar = rosana.nextInt();
    rosana.nextLine();
    if (buscar == 1) {
        System.out.print("Ingrese el índice: ");
        index = rosana.nextInt();
        rosana.nextLine();
        listEstudiantes.get(index - 1).showInformation();
    } else if (buscar == 2) {
        System.out.print("Ingrese el nombre: ");
        String nombre = rosana.nextLine();
        boolean encontrado = false;
        for (Estudiantes Estudiante : listEstudiantes) {
            if (Estudiante.firstName.equalsIgnoreCase(nombre)) {
                Estudiante.showInformation();
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Estudiante no encontrado.");
        }
    }

    break;
    case 3:
    System.out.println("Goodbye!");
    break;
    default:
        System.out.println("Invalid option.");
            }
          }while(option != 3);
 }
    }

