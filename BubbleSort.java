import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class BubbleSort {
    public static void main(String[] args) {
        try {
            Scanner scnr = new Scanner(new File("/Users/nhuly/Desktop/arr1-2.txt"));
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

            // bubble sort
            for (int i = 0; i < c - 1; i++) {
                for (int j = 0; j < c - i - 1; j++) {
                    if (a[j] < a[j + 1]) {
                        int temp = a[j];
                        a[j] = a[j + 1];
                        a[j + 1] = temp;
                    }
                }
            }
            System.out.println();
            System.out.println("After using Bubble Sort method:");
            for (int i = 0; i < c; i++) {
                System.out.print(a[i] + " ");
            }
            System.out.println();
        } catch (FileNotFoundException e) {
            System.out.println("Error: Unable to open file");
        }
    }
}