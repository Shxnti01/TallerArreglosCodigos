import java.util.Scanner;

public class MainEjercicio6
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.println("Ingresa porfavor 10 números enteros:");
        for (int i = 0; i < 10; i++)
        {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        Ejercicio6 ejercicio = new Ejercicio6(numeros);
        ejercicio.determinarPromedio();
        scanner.close();
    }
}
