import java.util.Scanner;
import metodosordenamiento.MetodosOrdenamiento;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arreglo = {9, 4, 6, 2, 7, 1, 5};

        int opcion;

        System.out.println("===== METODOS DE ORDENAMIENTO =====");
        System.out.println("1. Selection Sort");
        System.out.println("2. Bubble Sort");
        System.out.println("3. Insertion Sort");
        System.out.println("4. Merge Sort");
        System.out.println("5. Quick Sort");
        System.out.println("6. Heap Sort");
        System.out.println("7. Counting Sort");
        System.out.println("8. Radix Sort");
        System.out.println("9. Bucket Sort");

        System.out.print("Seleccione una opción: ");
        opcion = sc.nextInt();

        System.out.println("Arreglo original:");

        for(int num : arreglo){
            System.out.print(num + " ");
        }

        System.out.println();

        switch(opcion){

            case 1:
                MetodosOrdenamiento.selectionSort(arreglo);
                break;

            case 2:
                MetodosOrdenamiento.bubbleSort(arreglo);
                break;

            case 3:
                MetodosOrdenamiento.insertionSort(arreglo);
                break;

            case 4:
                MetodosOrdenamiento.mergeSort(arreglo, 0, arreglo.length - 1);
                break;

            case 5:
                MetodosOrdenamiento.quickSort(arreglo, 0, arreglo.length - 1);
                break;

            case 6:
                MetodosOrdenamiento.heapSort(arreglo);
                break;

            case 7:
                MetodosOrdenamiento.countingSort(arreglo);
                break;

            case 8:
                MetodosOrdenamiento.radixSort(arreglo);
                break;

            case 9:
                MetodosOrdenamiento.bucketSort(arreglo);
                break;

            default:
                System.out.println("Opción inválida");

        }

        System.out.println("Arreglo ordenado:");

        for(int num : arreglo){
            System.out.print(num + " ");
        }

    }

}
