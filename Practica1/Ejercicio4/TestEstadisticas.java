package com.mycompany.estadisticas;
import java.util.Scanner;
/**
 *
 * @author carlo
 */
public class TestEstadisticas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] datos = new double[10];

        System.out.println("Ingrese 10 números:");
        for (int i = 0; i < 10; i++) {
            datos[i] = sc.nextDouble();
        }

        Estadisticas estadistica = new Estadisticas(datos);

        System.out.printf("El promedio es: %.2f\n", estadistica.promedio());
        System.out.printf("La desviación estándar es: %.5f\n", estadistica.desviacion());

    }
}

