
     import java.util.Scanner;

public class Promedio {
 public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese las calificaciones de un grupo: (5 notas)");
        int nota1 = scanner.nextInt();
        int nota2 = scanner.nextInt();
        int nota3 = scanner.nextInt();
        int nota4 = scanner.nextInt();
        int nota5 = scanner.nextInt();

        int resultado = (nota1 + nota2 + nota3 + nota4 + nota5) / 5;

        int alta = Math.max(nota1, Math.max(nota2, Math.max(nota3, Math.max(nota4, nota5))));
        int baja = Math.min(nota1, Math.min(nota2, Math.min(nota3, Math.min(nota4, nota5))));

        System.out.println("El promedio de las notas del grupo es: " + resultado);
        System.out.println("La nota alta es: " + alta);
        System.out.println("La nota baja es: " + baja);

        scanner.close();
    }
} 
