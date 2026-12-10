public class Ej07 {
    public static void main(String[] args) {
        int[] arr = {12, -5, 8, 23, 0, -9, 15};

        int max = 0;
        int min = 0;

        for(int i = 0; i < arr.length; i++){
            System.out.println("Posición " + i + ": " + arr[i]);
            if (arr[i] > max) {
                max = arr[i];
            } 
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("\nEl valor máximo es: " + max);
        System.out.println("El valor mínimo es: " + min);


    }
}
