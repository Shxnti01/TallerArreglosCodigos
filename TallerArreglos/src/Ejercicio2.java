public class Ejercicio2
{
    private int[] numeros;
    private int posicionMayorPrimo;
    public Ejercicio2()
    {
        numeros = new int[10];
        posicionMayorPrimo = -1;
    }
    public void leerNumeros(int[]valores)
    {
        if (valores.length != 10)
        {
            throw new IllegalArgumentException("ingresa porfavor 10 números enteros");
        }
        for (int i = 0; i < 10; i++)
        {
            numeros[i] = valores[i];
        }
        buscarMayorPrimo();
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
    private void buscarMayorPrimo()
    {
        int mayorPrimo = Integer.MIN_VALUE;
        posicionMayorPrimo = -1;
        for (int i = 0; i < numeros.length; i++)
        {
            if (esPrimo(numeros[i]))
            {
                if (posicionMayorPrimo == -1 || numeros[i] > mayorPrimo)
                {
                    mayorPrimo = numeros[i];
                    posicionMayorPrimo = i;
                }
            }
        }
    }
    public int getPosicionMayorPrimo()
    {
        return posicionMayorPrimo;
    }
    public String obtenerResultado()
    {
        if (posicionMayorPrimo == -1)
        {
            return "No se encontraron números primos en los datos que ingresaste.";
        } else
        {
            return "El mayor número primo es el " + numeros[posicionMayorPrimo] +
                   " y este se encuentra en la posición " + (posicionMayorPrimo + 1);
        }
    }
}
