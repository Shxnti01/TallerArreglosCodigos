import java.util.Scanner;

public class MainEjercicio7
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
        Ejercicio7 ejercicio = new Ejercicio7(numeros);
        ejercicio.posicionMayorSumaDigitos();
        scanner.close();
    }
}
