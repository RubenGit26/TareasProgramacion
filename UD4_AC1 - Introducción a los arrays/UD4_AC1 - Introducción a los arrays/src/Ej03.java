public class Ej03 {
    public static void main(String[] args) {
        int[] arr = {8, 15, 3, 22, 10, 17};

        //bucle for para recorrer el array, añadiéndo en el muestreo del for,
        //que muestre los números mayor que 10 dentro de los elementos del array
        for(int i = 0; i < arr.length; i++){
            if (arr[i] > 10) {
                System.out.println(arr[i]);
            }
        }
    }
}
