package dsa.array.learn;

import java.util.Arrays;
import java.util.Scanner;

public class MutliArray {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an 2D array: ");
        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        System.out.println("Size of an 2D array is " + s1 + " and " + s2 + " respectively.");
        int[][] arr = new int[s1][s2];
        System.out.println("Please Enter the array " + s1 * s2 + " elements: ");
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                arr[row][col] = sc.nextInt();
            }
        }
        System.out.println("The entered array elements are ");
        for (int[] row : arr) {
            for (int col : row) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
        System.out.println("Arrays.toString: ");
        for (int[] row : arr) {
            System.out.println(Arrays.toString(row));
        }
        sc.close();
    }
}
