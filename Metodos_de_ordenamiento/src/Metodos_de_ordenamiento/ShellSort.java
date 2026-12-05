package Metodos_de_ordenamiento;


public class ShellSort {


    public static void ordenar(int[] arr) {
        int n = arr.length;


        for (int intervalo = n / 2; intervalo > 0; intervalo /= 2) {


            for (int i = intervalo; i < n; i++) {
                int temp = arr[i];
                int j = i;


                while (j >= intervalo && arr[j - intervalo] > temp) {
                    arr[j] = arr[j - intervalo];
                    j -= intervalo;
                }


                arr[j] = temp;
            }
        }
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
        System.out.println("=== ORDENAMIENTO SHELLSORT ===");
        System.out.print("Arreglo original: ");
        imprimirArreglo(datos);

        ordenar(datos);

        System.out.print("Arreglo ordenado: ");
        imprimirArreglo(datos);
    }
}
