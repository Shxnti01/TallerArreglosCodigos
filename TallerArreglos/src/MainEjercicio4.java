import java.util.Scanner;

public class MainEjercicio4
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.println("ingresa porfavor 10 números enteros:");
        for (int i = 0; i < 10; i++)
        {
            System.out.print("Numero " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        Ejercicio4 ejercicio = new Ejercicio4(numeros);
        ejercicio.terminadoEnCuatro();
        scanner.close();
    }
}
