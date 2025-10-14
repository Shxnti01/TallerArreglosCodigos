public class Ejercicio7
{
    private int[] numeros;
    public Ejercicio7(int[] numeros)
    {
        this.numeros = numeros;
    }
    private int sumarLosDigitos(int numero)
    {
        int suma = 0;
        numero = Math.abs(numero);
        while (numero > 0)
        {
            suma += numero % 10;
            numero /= 10;
        }
        return suma;
    }
    public void posicionMayorSumaDigitos()
    {
        int posicion = 0;
        int mayorSuma = sumarLosDigitos(numeros[0]);
        for (int i = 1; i < numeros.length; i++)
        {
            int sumaActual = sumarLosDigitos(numeros[i]);
            if (sumaActual > mayorSuma)
            {
                mayorSuma = sumaActual;
                posicion = i;
            }
        }
        System.out.println("El numero que tiene la mayor suma de dígitos es " +
                          numeros[posicion] + " y este se encuentra en la posición " + (posicion + 1) +
                          " (suma de dígitos: " + mayorSuma + ")");
    }
}
