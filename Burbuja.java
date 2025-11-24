import java.util.Scanner;

public class Burbuja {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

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
}
