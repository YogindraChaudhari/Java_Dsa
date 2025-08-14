package dsa.searching.learn;

import java.util.Arrays;

public class BinarySearchAlgorithm {
    public static void main(String[] args) {
        /*
        Binary search has sorted array can be asc or des(order agnostic bs)
        1) Find the middle element
        2) if target > mid ==> search in the right
           else search in the left
        3) if middle element == target element

        Time Complexity: Best Case: O(1)
                         Worst Case: O(log N)
       */
        int[] arr = {1, 3, 4, 7, 9, 11, 12, 15, 17};
        int tar = 9;
        int res = binarySearch(arr, tar);
        if (res == -1){
            System.out.println("Not found");
        } else {
            System.out.println(res);
        }

        int[] bsarr = {19, 17, 16, 13, 8, 7, 5, 3, 2};
        int bstar = 13;
        int result = OABinarySearch(bsarr, bstar);
        if (result == -1){
            System.out.println("Agnostic bs: " + "Not found");
        } else {
            System.out.println("Agnostic bs: " + result);
        }

        int unknarr = checkSortedBS(bsarr, bstar);
        System.out.println("unknown order: " + unknarr);
    }

    static int OABinarySearch(int[] arr, int tar) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (tar > arr[mid]) {
                end = mid - 1;
            } else if (tar < arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    // return the index
    // return -1 if it does not exist
    static int binarySearch(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            // find the middle element
            int mid = start + (end - start) / 2;

            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]){
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    static int checkSortedBS(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;
        boolean ASC = arr[start] < arr[end];
        while (start <= end){
            int mid = start + (end - start) / 2;
            if (arr[mid] == target){
                return mid;
            }
            if (ASC) {
                if (arr[mid] < target) {
                    start = mid + 1;
                } else if (arr[mid] > target) {
                    end = mid - 1;
                }
            } else {
                if (arr[mid] > target){
                    start = mid + 1;
                } else if (arr[mid] < target) {
                    end = mid - 1;
                }
            }
        }
        return -1;
    }
}
