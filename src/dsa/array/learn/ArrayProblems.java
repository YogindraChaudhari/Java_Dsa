package dsa.array.learn;

import java.util.Arrays;

public class ArrayProblems {
    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 8, 7};
        swap(arr, 1, 3);
        max(arr);
        maxRange(arr, 2, 4);
        reverse(arr);
    }
    static void swap(int[] arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
        System.out.println(Arrays.toString(arr));

    }
    static void max(int[] arr){
        int temp = 0;
        for (int j : arr) {
            if (temp < j) {
                temp = j;
            }
        }
        System.out.println("max " + temp);
    }

    static void maxRange(int[] arr, int start, int end) {
        int maxVal = arr[start];
        for (int i = start; i <= end; i++) {
            if (arr[i] > maxVal) {
                maxVal = arr[i];
            }
        }
        System.out.println("maxRange " + maxVal);
    }

    static void reverse(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }
}
