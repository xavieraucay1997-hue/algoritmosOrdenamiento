import java.util.Arrays;

class Insercion {
    public static void ordenar(int[] arr, boolean asc) {
        int comparaciones = 0, cambios = 0, iteraciones = 0;
        System.out.println("\noriginal: " + Arrays.toString(arr));

        for (int i = 1; i < arr.length; i++) {
            int num = arr[i];
            int j = i - 1;
            iteraciones++;

            System.out.println("\nIteracion " + iteraciones);
            System.out.println(Arrays.toString(arr));

            while (j >= 0) {
                comparaciones++;
                if (asc ? arr[j] > num : arr[j] < num) {
                    System.out.println("   a = " + j + " b = " + (j+1) + " [a] = " + arr[j] + " cambio = si");

                    arr[j+1] = arr[j];
                    j--;
                    cambios++;
                } else {

                    System.out.println("   a = " + j + " b = " + (j+1) + " [a] = " + arr[j] + " cambio = no ");
                    break;
                }
            }
            arr[j+1] = num;
            System.out.println("resultado: " + Arrays.toString(arr));
        }
        System.out.println("\nFIN " + Arrays.toString(arr));
        System.out.println("COMPARACIONES = " + comparaciones);
        System.out.println("ITERACIONES   = " + iteraciones);
        System.out.println("CAMBIOS       = " + cambios);
    }
}