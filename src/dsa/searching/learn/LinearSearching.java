package dsa.searching.learn;

import java.util.Arrays;

public class LinearSearching {
    public static void main(String[] args) {
        // Time complexity:
        /*
        Best Case: O(1) [constant]
        Worst Case: O(N) [N is the size of an array]
         */
        int[] n = {12, 4, 5, 79, 18, 54};
        int[][] a = {
                {23, 45, 67},
                {21, 78, 43, 63},
                {85, 51, 90},
                {31, 73, 94, 12}
        };
        System.out.println(n.length - 1);
        String s = "kylian mbappe";
        int target = 18;
        int search = 67;
        char t = 'm';
        int ans1 = LinearSearch(n, target);
        System.out.println(ans1);
        int ans2 = SearchElement(n, target);
        System.out.println(ans2);
        String ans3 = String.valueOf(SearchLetter(s, t));
        System.out.println(ans3);
        System.out.println(Arrays.toString(s.toCharArray()));
        int ans4 = FindElementByStartEnd(n, target, 2, n.length -1);
        System.out.println(ans4);
        int[] ans5 = SearchIn2DArray(a, search);
        System.out.println(Arrays.toString(ans5));
        int[] ans6 = new int[]{MaxIn2DArray(a)};
        System.out.println(Arrays.toString(ans6));
    }

    static int LinearSearch(int[] arr, int target) {
        if (arr.length == 0) {
            return -1;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target){
                return i;
            }
        }
        return -1;
    }

    static int SearchElement(int[] arr, int target){
        for (int ele: arr){
            if (ele == target){
                return ele;
            }
        }
        return -1;
    }

    static Boolean SearchLetter(String str, char target){
        if (str.isEmpty()){
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == target){
                return true;
            }
        }
        for (char ch: str.toCharArray()){
            if (ch == target){
                return true;
            }
        }
        return false;
    }

    static int FindElementByStartEnd(int[] arr, int target, int start, int end) {
        if (arr.length == 0){
            return -1;
        }

        for (int i = start; i < end; i++) {
            if (arr[i] == target) {
                return i;
            }
        }

        return -1;
    }

    static int[] SearchIn2DArray(int[][] arr, int target){
        for (int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr[i].length; j++){
                if (arr[i][j] == target){
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};

        /*
        for (int[] ele: arr){
            for (int e: ele){
                if (e == target){
                    return e;
                }
            }
        }
         */
    }

    static int MaxIn2DArray(int[][] arr){
        int max = Integer.MIN_VALUE;
        for (int[] a: arr){
            for (int b: a){
                if (b > max){
                    max = b;
                }
            }
        }
        return max;
    }
}
