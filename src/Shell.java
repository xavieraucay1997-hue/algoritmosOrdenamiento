import java.util.Arrays; 

class Shell {
    public static void ordenar(int[] arr, boolean asc) {
        int comparaciones = 0, cambios = 0, iteraciones = 0;
        System.out.println("original: " + Arrays.toString(arr));

        for (int gap = arr.length / 2; gap>0; gap /= 2) {
            for (int i = gap; i<arr.length; i++) {
                iteraciones++;
                int temp = arr[i];
                int j = i;

                System.out.println("\nIteracion " + iteraciones);
                System.out.println(Arrays.toString(arr));

                while (j >= gap) {
                    comparaciones++;

                    if (asc ? arr[j-gap] > temp : arr[j-gap]< temp) {
                        System.out.println(" gap = " + gap + "    a = " + (j-gap) + " b = " + j + " [a] = " + arr[j - gap] + 
                                           " [b] = " + temp + " cambio = si"); 
                        arr[j] = arr[j-gap];
                        j -= gap;
                        cambios++;
                    } else {
                        System.out.println(" gap = " + gap + "    a = " + (j-gap) + " b = " + j + " [a] = " + arr[j - gap] + 
                                           " [b] = " + temp + " cambio = NO");
                        break;
                    }
                }
                arr[j]= temp;
                System.out.println("resultado " + Arrays.toString(arr));
            }
        }
        System.out.println("\nfin " + Arrays.toString(arr));
        System.out.println("COMPARACIONES = " + comparaciones);
        System.out.println("ITERACIONES = " + iteraciones);
        System.out.println("CAMBIOS = " + cambios);
    }
}