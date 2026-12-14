public class Ej10 {
    public static void main(String[] args) {
        int[] numeros = {3, 7, 2, 9, 5};

        int[] dobles = new int[numeros.length];
        
        System.out.println("Array original: ");
        for(int i = 0; i < numeros.length; i++){
            System.out.print(numeros[i] + " ");
        }

        System.out.println("\nArray Nuevo: ");
        for(int i = 0; i < numeros.length; i++){
            //Copia del array original
            dobles[i] = numeros[i];
            //Duplicado en el array nuevo
            dobles[i] *= 2;

            System.out.print(dobles[i] + " ");
        }

    }
}
