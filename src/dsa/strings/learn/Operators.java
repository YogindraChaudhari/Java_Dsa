package dsa.strings.learn;

import java.util.ArrayList;

public class Operators {
    public static void main(String[] args) {
        System.out.println(('a'+ 'b') - 'a');
        System.out.println("a" + "b");
//        System.out.println("a" - "b");
        /*
        '-' operator not work with strings
         */
        System.out.println('a' + 3);
        System.out.println((char)('a' + 3));
        System.out.println("a" + 1);
        /*
        integer will be converted to Integer that will call toString()
        become as "a" + "1" so output will be "a1"
         */
        System.out.println("Rooney" + new ArrayList<>());
        System.out.println("Ramos" + new Integer(93));
        String ans = new Integer(96) + "" + new ArrayList<>();
        System.out.println(ans);
        /*
        operators such as + , -, /, * only works with primitives
        not with wrapper classes that's why "" is used in between to
        wrapper classes.
         */
    }
}
