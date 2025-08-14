package dsa.strings.learn;

import java.util.Arrays;

public class StringMethods {
    public static void main(String[] args) {
        String name = "Roy Keane";
        String space = "  Stephen ";
        // original array does not change.
        System.out.println(Arrays.toString(name.toCharArray()));
        System.out.println(name.toCharArray());
        System.out.println(name.toLowerCase());
        System.out.println(name.hashCode());
        System.out.println(name.replace('R', 'J'));
        System.out.println(space.strip());
        System.out.println(Arrays.toString(name.split(" ")));
    }
}
