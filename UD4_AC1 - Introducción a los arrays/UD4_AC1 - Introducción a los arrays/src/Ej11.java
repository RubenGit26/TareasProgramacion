public class Ej11 {
    public static void main(String[] args) {
        char[] caracteres = {'A', 'C', 'F', 'H', 'M'};

        boolean orden = true; 

        for(int i = 0; i < caracteres.length - 1; i++){
            if (caracteres[i] > caracteres[i + 1]) {
                orden = false;
                break;
            }
        }

        if (orden) {
            System.out.println("El Array está ordenado alfabéticamente");
        } else {
            System.out.println("El Array NO está ordenado.");
        }
    }
}
