import java.util.Scanner;
public class MainEjercicio1
{
    public static void main(String[] args)
    {
        System.out.println("=== Encontrar el número mayor en un arreglo ===");
        Ejercicio1 ejercicio = new Ejercicio1();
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
            System.out.println("\nResultados:");
            System.out.println("El mayor numero es: " + ejercicio.obtenerMayor());
            System.out.println("Y este se encuentra en la posición: " + (ejercicio.obtenerPosicionMayor() + 1));
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalStateException e)
        {
            System.out.println("Error: " + e.getMessage());
        }
        scanner.close();
    }
}
