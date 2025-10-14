public class Ejercicio1
{
    private int posicionMayor;
    private int mayor;
    private int[] numeros;
    public Ejercicio1()
    {
        numeros = new int[10];
    }
    public void leerNumeros(int[] valores)
    {
        if (valores.length != 10)
        {
            throw new IllegalArgumentException("Ingresa porfavor 10 números enteros");
        }
        for (int i = 0; i < 10; i++)
        {
            numeros[i] = valores[i];
        }
        encontrarMayor();
    }
    private void encontrarMayor()
    {
        if (numeros == null || numeros.length == 0)
        {
            throw new IllegalStateException("No sirven los numeros ingresados o no se han ingresado correctamente");
        }
        mayor = numeros[0];
        posicionMayor = 0;
        for (int i = 1; i < numeros.length; i++)
        {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
                posicionMayor = i;
            }
        }
    }
    public int obtenerMayor()
    {
        return mayor;
    }
    public int obtenerPosicionMayor()
    {
        return posicionMayor;
    }
}
