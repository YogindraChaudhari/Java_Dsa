package dsa.array.learn;

import java.util.Arrays;
import java.util.Scanner;

public class LearnArray {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Please Enter the size of an array: ");
        int s = sc.nextInt();
        int[] arr = new int[s];
        System.out.println("Enter " + s + " array elements: ");
        for (int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("The array elements are ");
        for (int ele: arr){
            System.out.print(ele + " ");
        }
        System.out.println("\n");
        change(arr);
        System.out.println("Array elements are " + Arrays.toString(arr));
    }

    static void change(int[] arr){
        arr[0] = 99;
    }
}
