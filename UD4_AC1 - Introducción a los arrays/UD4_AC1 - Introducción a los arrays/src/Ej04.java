public class Ej04 {
    public static void main(String[] args) {
        int[] arr = {4, 8, 12, 16, 20};

        int suma = 0;

        System.out.println("Elementos del array: ");
        //con el for-each mostramos por pantalla los elementos del array
        for(int num : arr){
            System.out.println(num);
            //sumaremos los números de los arrays con el uso del +=
            suma += num;
        }
        System.out.println("Suma de todos sus valores: " + suma);
    }
}
