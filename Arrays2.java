package arrays2;

import java.util.Scanner;

public class Arrays2 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de personas: ");
        int n = teclado.nextInt();

        double[] alturas = new double[n];

        double suma = 0;
        double promedio;

        int mayores = 0;
        int menores = 0;

        // Cargar alturas
        for (int i = 0; i < alturas.length; i++) {

            System.out.print("Ingrese la altura de la persona " + (i + 1) + ": ");
            alturas[i] = teclado.nextDouble();

            suma += alturas[i];
        }

        // Calcular promedio
        promedio = suma / alturas.length;

        // Comparar con el promedio
        for (int i = 0; i < alturas.length; i++) {

            if (alturas[i] > promedio) {

                mayores++;

            } else if (alturas[i] < promedio) {

                menores++;

            }

        }

        System.out.println("\nAltura media: " + promedio);
        System.out.println("Personas por encima de la media: " + mayores);
        System.out.println("Personas por debajo de la media: " + menores);

        teclado.close();

    }

}
