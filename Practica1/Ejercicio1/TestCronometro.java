package pracfejer1;
import java.util.Random;
/**
 * @author carlos Dorian Lopez Aruquipa
 */
public class TestCronometro {

    public static void main(String[] args) {
        int n = 100000;
        int[] vector = new int[n];
        Random r = new Random();
        // llena el vector
        for (int i = 0; i < n; i++) {
            vector[i] = r.nextInt(100000);
        }
        Cronometro cr = new Cronometro();
        cr.iniciar();
        // Ordenación por selección
        for (int i = 0; i < n - 1; i++) {

            int minimo = i;

            for (int j = i + 1; j < n; j++) {
                if (vector[j] < vector[minimo]) {
                    minimo = j;
                }
            }
            int aux = vector[i];
            vector[i] = vector[minimo];
            vector[minimo] = aux;
        }
        cr.detener();

        System.out.println("Tiempo de ejecución: " 
                + cr.lapsoDeTiempo() + " ms.");
    }
}
