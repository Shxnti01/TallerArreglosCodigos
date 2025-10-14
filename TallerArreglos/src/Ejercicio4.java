public class Ejercicio4
{
    private int[] numeros;
    public Ejercicio4(int[] numeros)
    {
        this.numeros = numeros;
    }
    public void terminadoEnCuatro()
    {
        System.out.print("Los números terminados en 4 se encuentran en las posiciones: ");
        boolean terminadoCuatro = false;
        for (int i = 0; i < numeros.length; i++)
        {
            if (Math.abs(numeros[i] % 10) == 4)
            {
                System.out.print((i + 1) + " ");
                terminadoCuatro = true;
            }
        }
        if (!terminadoCuatro)
        {
            System.out.print("No se han encontrado los números que terminen en 4");
        }
        System.out.println();
    }
}
