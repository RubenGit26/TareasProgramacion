package Ej08;

public class Programa {
    public static void main(String[] args) {
        Cuenta c1 = new Cuenta();
        Cuenta c2 = new Cuenta();

        c1.saldo = 1499.99;
        c2.saldo = 2100.54;

        System.out.println("Muestra de saldo 1: " + c1.saldo + "€");
        System.out.println("Muestra de saldo 2: " + c2.saldo + "€");
    }
}
