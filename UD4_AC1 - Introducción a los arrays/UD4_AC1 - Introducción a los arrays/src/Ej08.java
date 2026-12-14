public class Ej08 {
    public static void main(String[] args) {
        int[] arr = {4, 12, 7, 19, 8, 25};

        int buscado = 19;

        boolean encontrado = false;

        for(int i = 0; i < arr.length; i++){
            if (buscado == arr[i]) {
                encontrado = true;
                break;
            }
        }    
        
        if (encontrado) {
            System.out.println("El número " + buscado + " SÍ se ha encontrado en el array.");
        } else {
            System.out.println("El número " + buscado + " NO se ha encontrado en el array.");
        }
    }
}
