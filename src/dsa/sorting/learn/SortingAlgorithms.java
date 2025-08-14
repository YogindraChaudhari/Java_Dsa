package dsa.sorting.learn;

import java.util.Arrays;

class Bubble {
    void sort(int[] arr){
        // run the step n-1 times
        for (int i = 0; i < arr.length - 1; i++) {
            // for each step, max item will come at the last respective index
            for (int j = 1; j < arr.length - i; j++) {
                // swap if the item is smaller than the previous item
                if (arr[j] < arr[j-1]) {
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }
            }
        }
    }
}

class Selection {
    void sort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            // find the max item in the remaining array and swap with correct index
            int last = arr.length - i - 1;
            int maxIndex = getMaxIndex(arr, 0, last);
            swap(arr, maxIndex, last);
        }
    }

    static int getMaxIndex(int[] arr, int start, int end) {
        int max = start;

        for (int i = 0; i <= end; i++) {
            if (arr[max] < arr[i]) {
                max = i;
            }
        }
        return max;
    }

    static void swap(int[] arr, int first, int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}

class Insertion {
    void sort(int[] arr) {
        // 5 3 9 6 4
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j > 0; j--) {
                if (arr[j] < arr[j - 1]) {
                    swap(arr, j, j - 1);
                } else {
                    break;
                }
            }
        }
    }

    static void swap(int[] arr, int first, int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}

class Cyclic {
    void sort(int[] arr) {
        // 5 4 1 3 2
        //check, swap and move
        int i = 0;
        while (i < arr.length) {
            int correct = arr[i] - 1;
            if (arr[i] != arr[correct]){
                swap(arr, i, correct);
            } else {
                i++;
            }
        }
    }

    static void swap(int[] arr, int start, int end){
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
    }
}

public class SortingAlgorithms {
    public static void main (String[] args) {
        // Bubble sort - (sinking sort, exchange sort)
        /*
        space complexity = O(1) (constant)
        No extra space required i.e. copying the array, etc. not required
        Also known as in-place sorting algorithm.
        time complexity = Best Case: O(N)
                          Worst Case: O(N^2)
         */
        int[] arr = {5, 3, 9, 6, 4};
        Bubble b = new Bubble();
        b.sort(arr);
        System.out.println(Arrays.toString(arr));

        // Selection sort -
        /*
        time complexity = Best Case: O(N^2)
                          Worst Case: O(N^2)
        stable = No.
        It performs well on small lists and arrays.
         */

        Selection s = new Selection();
        s.sort(arr);
        System.out.println(Arrays.toString(arr));

        // Insertion sort -
        /*
        time complexity = Best Case: O(N)
                          Worst Case: O(N^2)
        It is adaptive means steps get reduced.
        stable = Yes.
        Number of steps get reduced as compared to bubble sort.
        Used for smaller values of N, works good with array
        is partially sorted.
        It takes part in hybrid sorting algorithms.
         */

        Insertion in = new Insertion();
        in.sort(arr);
        System.out.println(Arrays.toString(arr));

        // Cyclic Sort:
        /*
        If range is given 1 to N then do cyclic sort.
        The range should be continuous e.g. 3-9 or 11-17 or 75-80 etc.
        It takes only one iteration than other sorting techniques.
        time complexity = Best Case: O(N)
                          Worst Case: O(N)
         */
        int[] cyArr = {4, 5, 1, 3, 2};
        Cyclic c = new Cyclic();
        c.sort(cyArr);
        System.out.println(Arrays.toString(cyArr));
    }
}
