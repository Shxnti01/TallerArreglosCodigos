
public class Ejercicio3
{
    private int[] numerosPrimos;
    private final int cantidad = 10;
    private final int inicio = 100;
    private final int finRango = 300;
    public Ejercicio3()
    {
        numerosPrimos = new int[cantidad];
        buscarPrimos();
    }
    private boolean esPrimo(int numero)
    {
        if (numero <= 1)
        {
            return false;
        }
        if (numero == 2)
        {
            return true;
        }
        if (numero % 2 == 0)
        {
            return false;
        }
        for (int i = 3; i * i <= numero; i += 2)
        {
            if (numero % i == 0)
            {
                return false;
            }
        }
        return true;
    }
    private void buscarPrimos()
    {
        int contador = 0;
        int numero = inicio;
        while (contador < cantidad && numero <= finRango)
        {
            if (esPrimo(numero))
            {
                numerosPrimos[contador] = numero;
                contador++;
            }
            numero++;
        }
    }
    public void mostrarPrimos()
    {
        System.out.println("\n=== Numeros primos entre 100 y 300 ===");
        for (int i = 0; i < cantidad; i++)
        {
            System.out.println((i + 1) + ". " + numerosPrimos[i]);
        }
        System.out.println("==================================");
    }
}
