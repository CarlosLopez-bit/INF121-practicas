package com.mycompany.ecuacioncuadratica;
import java.util.Scanner;
/**
 *
 * @author carlo
 */
public class TestEcuacionCua {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese a, b, c: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        EcuacionCuadratica eq = new EcuacionCuadratica(a, b, c);
        double discriminante = eq.getDiscriminante();

        if (discriminante > 0) {
            System.out.printf("La ecuación tiene dos raíces %.6f y %.6f \n", eq.getRaiz1(), eq.getRaiz2());
        } else if (discriminante == 0) {
            System.out.printf("La ecuación tiene una raíz %.6f \n", eq.getRaiz1());
        } else {
            System.out.println("La ecuación no tiene raíces reales");
        }
    }
}

