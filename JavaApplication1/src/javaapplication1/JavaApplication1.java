/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author JORGE
 */
public class JavaApplication1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
int option = 0;
int index = 0;
ArrayList<Libros> listBooks = new ArrayList<>();
Scanner teclado=new Scanner(System.in);
do {
            System.out.println("Welcome to Library");
            System.out.println("1.Register");
            System.out.println("2.showInformation");
            System.out.println("3.Exit");
            option = teclado.nextInt();
            teclado.nextLine();
            switch (option) {  
    case 1:
    Libros libro = new Libros();
    System.out.println("Enter the book information:");
    System.out.print("Título: ");
    libro.title = teclado.nextLine();
    System.out.print("Autor: ");
    libro.author = teclado.nextLine();
    System.out.print("Género: ");
    libro.gender = teclado.nextLine();
    System.out.print("Número de páginas: ");
    libro.numberOfPages = teclado.nextInt();
    teclado.nextLine();
    listBooks.add(libro);
    break;
    case 2:
    System.out.println("¿Cómo desea buscar el libro?");
    System.out.println("1. Por índice");
    System.out.println("2. Por título");
    int buscar = teclado.nextInt();
    teclado.nextLine();
    if (buscar == 1) {
        System.out.print("Ingrese el índice del libro: ");
        index = teclado.nextInt();
        teclado.nextLine();
        listBooks.get(index - 1).showInformation();
    } else if (buscar == 2) {
        System.out.print("Ingrese el título del libro: ");
        String titulo = teclado.nextLine();
        boolean encontrado = false;
        for (Libros book  : listBooks) {
            if (book .title.equalsIgnoreCase(titulo)) {
                book .showInformation();
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("Libro no encontrado.");
        }
    }
    break;
   case 3:
    System.out.println("Goodbye!");
    break;
    default:
            System.out.println("Invalid option.");
 }
}while (option != 3);
    }
}
