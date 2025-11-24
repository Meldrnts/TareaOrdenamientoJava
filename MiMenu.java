import java.lang.reflect.Array;
import java.util.Scanner;

public class MiMenu {
    public static  void main(String args[]) {
        System.out.println("1. Ordenar numeros");
        System.out.println("2. Ordenar cadenas");
        System.out.println("3. Salir");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese una opcion: ");
        int miopcion = scanner.nextInt();

        if (miopcion == 1) {
            BubbleNum(scanner);
        } else if (miopcion == 2) {
            BubbleCadenas(scanner);
        }
        else {
            System.out.println("Gracias por participar");
        }
    }

    private static void BubbleNum(Scanner scanner) {
        System.out.print("Cuántos números quieres guardar? ");
        int n = scanner.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Ingresa un número: ");
            arr[i] = scanner.nextInt();
        }

        System.out.println("\nArreglo sin ordenar: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        for(int i = 0; i < arr.length; i++){
            for(int j = i+1; j < arr.length; j++){
                if(arr[i] > arr[j]){
                    int miayudante = arr[i];
                    arr[i] = arr[j];
                    arr[j] = miayudante;
                }
            }
        }

        System.out.println("Arreglo ya ordenado con Burbuja: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    private static void BubbleCadenas(Scanner scanner) {
        System.out.print("Cuántas palabras quieres guardar? ");
        int n = scanner.nextInt();
        String[] palabritas = new String[n];

        for (int i = 0; i < palabritas.length; i++) {
            System.out.print("Ingresa una palabra: ");
            palabritas[i] = scanner.next();
        }

        System.out.println("Arreglo sin ordenar alfabeticamente: ");
        for (int i = 0; i < palabritas.length; i++) {
            System.out.println(palabritas[i]);
        }

        for (int i = 0; i < palabritas.length; i++) {
            for (int j = i + 1; j < palabritas.length; j++) {

                char[] arr = palabritas[i].toCharArray();
                char[] brr = palabritas[j].toCharArray();

                int k = 0;
                int l = 0;

                while (true) {
                    if (k >= arr.length || l >= brr.length) {
                        if (arr.length > brr.length) {
                            String miayudante = palabritas[i];
                            palabritas[i] = palabritas[j];
                            palabritas[j] = miayudante;
                        }
                        break;
                    }

                    if (arr[k] == brr[l]) {
                        k++;
                        l++;
                    } else if (arr[k] > brr[l]) {
                        String miayudante2 = palabritas[i];
                        palabritas[i] = palabritas[j];
                        palabritas[j] = miayudante2;
                        break;
                    } else {
                        break;
                    }
                }
            }
        }

        System.out.println("\nArreglo ordenado alfabéticamente:");
        for (int i = 0; i < palabritas.length; i++) {
            System.out.println(palabritas[i]);
        }
    }
}

