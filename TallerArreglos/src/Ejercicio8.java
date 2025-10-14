public class Ejercicio8
{
    private int[] numeros;
    private long[] factoriales;
    public Ejercicio8(int[] numeros)
    {
        this.numeros = numeros;
        this.factoriales = new long[numeros.length];
    }
    private long calcularFactorial(int n)
    {
        if (n < 0) return -1;
        if (n == 0 || n == 1) return 1;
        long resultado = 1;
        for (int i = 2; i <= n; i++)
        {
            resultado *= i;
        }
        return resultado;
    }
    public void calcularFactoriales()
    {
        for (int i = 0; i < numeros.length; i++)
        {
            factoriales[i] = calcularFactorial(numeros[i]);
        }
    }
    public void mostrarResultados()
    {
        System.out.println("\nNúmero\tfactorial");
        System.out.println("==================");
        for (int i = 0; i < numeros.length; i++)
        {
            if (factoriales[i] == -1)
            {
                System.out.println(numeros[i] + "\testo es un numero negativo no sirve, porfavor ingresa uno positivo");
            }
            else
            {
                System.out.println(numeros[i] + "\t" + factoriales[i]);
            }
        }
    }
}
