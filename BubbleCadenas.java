import java.util.Scanner;

public class BubbleCadenas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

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