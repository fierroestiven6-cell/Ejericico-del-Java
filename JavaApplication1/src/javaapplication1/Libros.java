/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;
/**
 *
 * @author JORGE
 */
public class Libros {
    /*
    Programa básico que registre la información de los libros disponibles para
    préstamo.
    
    metodos:
    bookId
    title 
    author
    numberOfPages
  
    métodos:
showInformation()
    atributos:
     */
    String bookld;
    String title;
    String author;
    String gender;
    int numberOfPages;

    /*
Para definir un método
Modificador de visibilidad: public
Tipo de retorno: void
Nombre del método: mostrarInformacion
Parámetros: ()
     */
    public void showInformation() {
    System.out.println("Título: " + title);
    System.out.println("Autor: " + author);
    System.out.println("Genero: " + gender);
    System.out.println("Número de páginas: " + numberOfPages);
}
}
 
  

