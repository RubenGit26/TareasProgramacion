public class Ej06 {
    public static void main(String[] args) {
        int[] arr = {3, 8, 12, 7, 5, 10, 14};

        for(int i = 0; i < arr.length; i++){
            if (arr[i] % 2 == 0) {
                System.out.println("Números pares: " + arr.length);
            } else {
                System.out.println("Números impares: " + arr.length);
            }
        }
    }
}
