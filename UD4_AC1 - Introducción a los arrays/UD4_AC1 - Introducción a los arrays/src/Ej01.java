public class Ej01 {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        //El índice será arr[0] debido a que comienza leyéndose 0, 1, 2...
        System.out.println("Primer elemento: " + arr[0]);
        System.out.println("Último elemento: " + arr[4]);

        //El uso de length es para comprobar el número de elementos que compone el array
        System.out.println("Número de elementos del array: " + arr.length);
    }
}
