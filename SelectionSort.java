import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SelectionSort {
    public static void main(String[] args) {
        try {
            Scanner scnr = new Scanner(new File("/Users/nhuly/Desktop/arr2-1.txt"));
            int a[] = new int[50];
            int c = 0;
            while (scnr.hasNextInt()) {
                a[c] = scnr.nextInt();
                c++;
            }
            System.out.println("Unsorted Array:");
            for (int i = 0; i < c; i++) {
                System.out.print(a[i] + " ");
            }
            System.out.println();

            for (int i = 0; i < c - 1; i++) {
                int min_idx = i;
                for (int j = i + 1; j < c; j++)
                    if (a[j] < a[min_idx])
                        min_idx = j;
                int temp = a[min_idx];
                a[min_idx] = a[i];
                a[i] = temp;
            }
            System.out.println();
            System.out.println("After using Selection Sort method:");
            for (int i = 0; i < c; i++) {
                System.out.print(a[i] + " ");
            }
            System.out.println();
        } catch (FileNotFoundException e) {
            System.out.println("Error: Unable to open file");
        }
    }
}
