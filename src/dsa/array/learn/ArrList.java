package dsa.array.learn;

import java.util.ArrayList;
import java.util.Scanner;

class SingleDimensionalArrayList {
    public void inputArray(Scanner sc) {
//        Basic array:
        ArrayList<Integer> ArrayList = new ArrayList<>();
        System.out.print("Enter the size of an array: ");
        int s = sc.nextInt();
        for (int i = 0; i < s; i++){
            ArrayList.add(sc.nextInt());
        }
        System.out.println("Array elements are "+ ArrayList);
    }
}

class MultiDimensionalArrayList {
    public void input2DArray(Scanner sc) {
//        Multi-Dimensional array:
        ArrayList<ArrayList<Integer>> ArrayList2D = new ArrayList<>();
        System.out.print("Enter the size of an array: ");
        int rows = sc.nextInt();
        for (int i = 0; i < rows; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            System.out.print("Enter the number of cols for row " + ( i + 1) + ": ");
            int cols = sc.nextInt();
            System.out.println("Please enter " + cols + " elements for row " + (i + 1) + ":");
            for (int j = 0; j < cols; j++) {
                if (sc.hasNextInt()) {
                    row.add(sc.nextInt());
                } else {
                    System.out.println("Invalid input. Please enter an integer.");
                    sc.next();
                    j--;
                }
            }
            ArrayList2D.add(row);
        }
        System.out.println("The entered 2D array elements are: ");
        for (ArrayList<Integer> row: ArrayList2D) {
            System.out.println(row);
        }
    }
}

class MultiArr{
    public void multiArr(Scanner sc){
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            list.add(new ArrayList<>());
        }
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++) {
                list.get(i).add(sc.nextInt());
            }
        }
        System.out.println(list);
    }
}

public class ArrList {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        MultiArr multiArr = new MultiArr();
        multiArr.multiArr(sc);
        SingleDimensionalArrayList singleArray = new SingleDimensionalArrayList();
        singleArray.inputArray(sc);
        MultiDimensionalArrayList multiArray = new MultiDimensionalArrayList();
        multiArray.input2DArray(sc);
        sc.close();
    }
}
