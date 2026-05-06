import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        int[] arreglo = { 12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3};
        Scanner teclado = new Scanner(System.in);

        while (true) {
            System.out.println("\n PROGRAMA DE ORDENAMIENTO ");
            System.out.println("1. Ejecutar ordenamientos");
            System.out.println("2. Salir");
            System.out.print("Seleccione opción: ");
            int opcion = teclado.nextInt();

            if (opcion == 2) break;

            System.out.print("¿Insercion ascendente?(true/false): ");
            boolean ascIns = teclado.nextBoolean();

            System.out.print("¿Shell ascendente?(true/false): ");
            boolean ascShell = teclado.nextBoolean();

            System.out.println("\n --METODO INSERCION-- ");
            Insercion.ordenar(arreglo.clone(), ascIns);

            System.out.println("\n -- METODO SHELL-- ");
            Shell.ordenar(arreglo.clone(), ascShell);
        }
        teclado.close();
    }
}


