public class Ej05 {
    public static void main(String[] args) {
        double[] notas = {7.5, 6.0, 8.5, 9.0, 5.5};

        double suma = 0;

        System.out.println("Elementos del array: ");
        for(int i = 0; i < notas.length; i++){
            System.out.println(notas[i]);
            suma += notas[i];
        }
        //para la media haremos uso del total de la suma de los elementos y lo dividiremos por el número de elementos del array
        double media = suma / notas.length;

        System.out.println("La media de las notas del array es: " + media);
    }
}
