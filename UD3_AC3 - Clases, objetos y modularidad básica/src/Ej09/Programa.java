package Ej09;

public class Programa {
    public static void main(String[] args) {
        Cuenta c1 = new Cuenta();

        Cuenta c2 = c1;

        c1.saldo = 1500.00;
        c2.saldo = 1100.28;

        System.out.println("Saldo 1: " + c1.saldo + "€");
        System.out.println("Saldo 2: " + c2.saldo + "€");

        //* Muestran el mismo saldo porque c2 = c1 copia la referencia, no el objeto: c1 y c2 
        // apuntan al mismo objeto Cuenta, así que el cambio hecho con una se ve en la otra.
    
    }
}
