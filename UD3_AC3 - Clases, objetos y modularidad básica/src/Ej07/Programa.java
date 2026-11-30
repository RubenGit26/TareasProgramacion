package Ej07;

public class Programa {
    public static void main(String[] args) {
        Persona p1 = new Persona();
        Persona p2 = new Persona();

        p1.nombre = "Ruben";
        p1.edad = 20;

        p2.nombre = "Miguel";
        p2.edad = 21;

        System.out.println("Mi nombre es " + p1.nombre + " y tengo " + p1.edad + " años.");
        System.out.println("Mi colega se llama " + p2.nombre + " y tiene " + p2.edad + " años.");
        
    }
}
