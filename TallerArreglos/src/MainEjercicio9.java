import java.util.Scanner;
public class MainEjercicio9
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
        Ejercicio9 ejercicio = new Ejercicio9(numeros);
        ejercicio.mostrarNumero();
        scanner.close();
    }
}
