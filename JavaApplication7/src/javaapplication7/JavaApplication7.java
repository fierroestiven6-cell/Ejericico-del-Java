/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication7;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author JORGE
 */
public class JavaApplication7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner karol=new Scanner(System.in);
    ArrayList<Mascotas> listMascotas= new ArrayList<>();
    int option=0;
    int index=0;
do{
    System.out.println("Welcome to the Veterinary");
    System.out.println("1. Register");
    System.out.println("2. Show Information");
    System.out.println("3. Register Consultation");
    System.out.println("4. Exit");
    option = karol.nextInt();
    karol.nextLine();
    switch(option){
        case 1:
        Mascotas mascota = new Mascotas();
        System.out.print("Nombre de la Moscota: ");
        mascota.name = karol.nextLine();
        System.out.print("Especie: ");
        mascota.species = karol.nextLine();
        System.out.print("Edad: ");
        mascota.setAge(karol.nextInt());
        System.out.print("Peso: ");
        mascota.setWeight(karol.nextDouble());
        karol.nextLine();
        System.out.print("Nombre del propietario: ");
        mascota.ownerName = karol.nextLine();
        listMascotas.add(mascota);
        System.out.println("Mascota registrada correctamente.");
    break;
        case 2:
         System.out.print("Ingrese el índice de la mascota: ");
        index = karol.nextInt();
        karol.nextLine();
        listMascotas.get(index - 1).showInformation();
    break;
        case 3:
        System.out.print("Ingrese el índice de la mascota: ");
        index = karol.nextInt();
        karol.nextLine();
        listMascotas.get(index - 1).registerConsultation();
    break;
        case 4:
            System.out.println("Goodbay");
            break;
        default:
            System.out.println("Invalid option.");
    }
}while(option !=4);
    }    
}

