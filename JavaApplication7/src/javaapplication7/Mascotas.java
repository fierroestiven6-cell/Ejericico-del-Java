/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication7;

/**
 *
 * @author JORGE
 */
public class Mascotas {
    /*
    Programa básico que registre del Mascota:
    métodos:
    name;
    species;
    age;
    weight;
    ownerName;
     */
String name;
String species;
int age;
double weight;
String ownerName; 
  /*
Modificador de visibilidad: public
Tipo de retorno: void
Nombre del método: showInformation
Parámetros: ()
*/
    public void showInformation() {
     System.out.println("Nombre: " + name);
    System.out.println("species: " + species);
    System.out.println("Edad:" + age);
    System.out.println("Peso: " + weight+"kg");
        System.out.println("Propietario"+ownerName);
    }
    public void registerConsultation() {
    System.out.println("Consulta médica registrada para " + name);
    }
   public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("La edad no puede ser negativa.");
        }
    }

    public void setWeight(double weight) {
        if (weight >= 0) {
            this.weight = weight;
        } else {
            System.out.println("El peso no puede ser negativo.");
        }
    }
}
    
