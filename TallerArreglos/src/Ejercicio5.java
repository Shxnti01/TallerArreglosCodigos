public class Ejercicio5
{
    private int[] numeros;
    public Ejercicio5(int[] numeros)
    {
        this.numeros = numeros;
    }
    public void mayorRepetido()
    {
        int mayor = numeros[0];
        for (int i = 1; i < numeros.length; i++)
        {
            if (numeros[i] > mayor)
            {
                mayor = numeros[i];
            }
        }
        int contador = 0;
        for (int i = 0; i < numeros.length; i++)
        {
            if (numeros[i] == mayor)
            {
                contador++;
            }
        }
        if (contador == 1)
        {
            System.out.println("El mayor numero es " + mayor + " y aparece " + contador + " vez.");
        }
        else
        {
            System.out.println("El mayor numero es " + mayor + " y aparece " + contador + " veces.");
        }
    }
}
