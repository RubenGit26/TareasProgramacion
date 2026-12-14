public class Ej09 {
    public static void main(String[] args) {
        int[] arr = {5, 10, 15, 20, 25};

        int[] copia = new int[arr.length];

        System.out.println("Array copia: ");
        for(int i = 0; i < arr.length; i++){
            copia[i] = arr[i];
            System.out.print(copia[i] + " ");
        }

        System.out.println("\nArray original: ");

        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
