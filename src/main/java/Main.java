
public class Main {

    public static void main(String[] args) {

        int[] numeros = {5, 10, 15, 20, 25};

        int suma = 0;
        int mayor = numeros[0];

        System.out.println("Elementos del arreglo:");

        for (int i = 0; i < numeros.length; i++) {

            System.out.println("Posición " + i + ": " + numeros[i]);

            suma += numeros[i];

            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }

        double promedio = (double) suma / numeros.length;

        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);
        System.out.println("Número mayor: " + mayor);
    }
}