import java.util.Scanner;

public class SelectionSort {

    void sort(int arr[]) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int min_idx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min_idx])
                    min_idx = j;
            }

            int temp = arr[min_idx];
            arr[min_idx] = arr[i];
            arr[i] = temp;
        }
    }


    void printArray(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n; i++)
            System.out.print(arr[i] + " ");
        System.out.println();
    }

    public static void main(String args[]) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = scn.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = scn.nextInt(); 
        }
        SelectionSort ob = new SelectionSort();

        int isSorted = 1;
        for (int i=0;i<arr.length-1;i++){
            if (arr[i] > arr[i+1]){
                isSorted = 0;
                break;
            }
        }
        
        if (isSorted ==1){
            System.out.println("The array is sorted. ");
            ob.printArray(arr);
        }else{
            System.out.println("The array is not sorted");
            System.out.println("Sorting the array...");
            ob.sort(arr);
            ob.printArray(arr);
        }
    }
}