public class Ejercicio9
{
    private int[] numeros;
    public Ejercicio9(int[] numeros)
    {
        this.numeros = numeros;
    }
    public void mostrarNumero()
    {
        for (int i = 0; i < numeros.length; i++)
        {
            System.out.println("\nLos numeros del 1 al " + numeros[i] + ":");
            System.out.print("[");
            if (numeros[i] >= 1)
            {
                for (int j = 1; j <= numeros[i]; j++)
                {
                    System.out.print(j);
                    if (j < numeros[i])
                    {
                        System.out.print(", ");
                    }
                }
            }
            else
            {
                System.out.print("No hay numeros enteros positivos hasta " + numeros[i]);
            }
            System.out.println("]");
        }
    }
}
