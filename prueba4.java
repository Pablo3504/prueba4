import java.util.Scanner;

public class prueba4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Introduce un numero:");
        int numero = scanner.nextInt();

        System.out.println("Tu numero es: " + numero);

        scanner.close();
    }
}