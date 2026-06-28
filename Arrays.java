package arrays;

import java.util.Scanner;

public class Arrays {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[10];

        int positivos = 0;
        int negativos = 0;
        int ceros = 0;

        // Cargar el array
        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Ingrese un número: ");
            numeros[i] = teclado.nextInt();

        }

        // Recorrer el array y contar
        for (int i = 0; i < numeros.length; i++) {

            if (numeros[i] > 0) {

                positivos++;
                System.out.println("Número positivo");

            } else if (numeros[i] < 0) {

                negativos++;
                System.out.println("Número negativo");

            } else {

                ceros++;
                System.out.println("Es un cero");

            }

        }

        // Mostrar resultados
        System.out.println("\n----- RESULTADOS -----");
        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Ceros: " + ceros);

        teclado.close();

    }

}
