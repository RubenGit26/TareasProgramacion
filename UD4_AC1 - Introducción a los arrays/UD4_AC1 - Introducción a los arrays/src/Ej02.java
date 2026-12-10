public class Ej02 {
    public static void main(String[] args) {
        double[] temp = {22.5, 24.0, 21.5, 23.0};

        //Modificación 
        temp[1] = 25.5;
        
        //Recorrido del array con el bucle for
        for(int i = 0; i < temp.length; i++){
            System.out.println("Posición " + i + ": " + temp[i]);
        }
    }
}
