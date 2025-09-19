    import java.util.Scanner;

public class Minutos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de segundos: ");
        int segundosTotales = scanner.nextInt();

        int horas = segundosTotales / 3600;       
        int minutos = (segundosTotales % 3600) / 60; 
        int segundos = segundosTotales % 60;       

        System.out.printf("Formato HH:MM:SS → %02d:%02d:%02d\n", horas, minutos, segundos);

        scanner.close();
    }
} 
