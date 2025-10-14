import java.util.Scanner;
public class MainEjercicio2
{
    public static void main(String[] args)
    {
        System.out.println("=== Encontrar el mayor número primo en un arreglo ===");
        Ejercicio2 ejercicio = new Ejercicio2();
        int[] numeros = new int[10];
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa porfavor 10 números enteros:");
        for (int i = 0; i < 10; i++)
        {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        try
        {
            ejercicio.leerNumeros(numeros);
            System.out.println("\n" + ejercicio.obtenerResultado());
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("esto esta incorrecto, intenta con otro: " + e.getMessage());
        } catch (IllegalStateException e)
        {
            System.out.println("esto esta incorrecto, intenta con otro: " + e.getMessage());
        }
        scanner.close();
    }
}
