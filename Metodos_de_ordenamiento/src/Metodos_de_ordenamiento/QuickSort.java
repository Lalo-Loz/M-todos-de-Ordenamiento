package Metodos_de_ordenamiento;

public class QuickSort {


    public static void ordenar(int[] arr, int inicio, int fin) {
        if (inicio < fin) {

            int indicePivote = particionar(arr, inicio, fin);


            ordenar(arr, inicio, indicePivote - 1);
            ordenar(arr, indicePivote + 1, fin);
        }
    }


    private static int particionar(int[] arr, int inicio, int fin) {
        int pivote = arr[fin];
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {
            if (arr[j] <= pivote) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }


        int temp = arr[i + 1];
        arr[i + 1] = arr[fin];
        arr[fin] = temp;

        return i + 1;
    }

    public static void imprimirArreglo(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + (i < arr.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        int[] datos = {64, 34, 25, 12, 22, 11, 90, 5};
        System.out.println("=== ORDENAMIENTO QUICKSORT ===");
        System.out.print("Arreglo original: ");
        imprimirArreglo(datos);

        ordenar(datos, 0, datos.length - 1);

        System.out.print("Arreglo ordenado: ");
        imprimirArreglo(datos);
    }
}
