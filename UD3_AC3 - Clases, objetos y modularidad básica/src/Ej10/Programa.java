package Ej10;

import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce una cantidad: ");
        double cantidad = sc.nextDouble();

        Cuenta c1 = new Cuenta();
        c1.saldo = 1200.00;

        ingresar(c1, cantidad);

        System.out.println("Saldo tras el ingreso: " + c1.saldo + "€");
        
        sc.close();
    }

    public static void ingresar(Cuenta cuenta, double cantidad) {
        cuenta.saldo += cantidad;
    }
}
