public class Ejercicio6
{
    private int[] numeros;
    public Ejercicio6(int[] numeros)
    {
        this.numeros = numeros;
    }
    public void determinarPromedio ()
    {
        int suma = 0;
        for (int i = 0; i < numeros.length; i++)
        {
            suma += numeros[i];
        }
        int promedio = suma / numeros.length;
        boolean encontrado = false;
        for (int i = 0; i < numeros.length; i++)
        {
            if (numeros[i] == promedio)
            {
                encontrado = true;
                break;
            }
        }
        if (encontrado)
        {
            System.out.println("El numero promedio entero es el" + promedio + " y si se encuentra.");
        }
        else
        {
            System.out.println("El numero promedio entero es el " + promedio + " y no se encuentra.");
        }
    }
}
