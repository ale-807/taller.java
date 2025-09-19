
import java.util.Scanner;
import java.util.Arrays;
import java.util.LinkedHashSet;

public class Eliminar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("¿Cuántos numeros desea ingresar? ");
        int numero = scanner.nextInt();

        int[] numeros = new int[numero];

        System.out.println("Ingrese los numeros:");
        for (int i = 0; i < numero; i++) {
            System.out.print("Numero " + (i+1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        LinkedHashSet<Integer> conjunto = new LinkedHashSet<>();
        for (int num : numeros) {
            conjunto.add(num);
        }

        int[] sinDuplicados = new int[conjunto.size()];
        int i = 0;
        for (int num : conjunto) {
            sinDuplicados[i++] = num;
        }

        System.out.println("\nArreglo original: " + Arrays.toString(numeros));
        System.out.println("Arreglo sin duplicados: " + Arrays.toString(sinDuplicados));

        scanner.close();
    }
} 
