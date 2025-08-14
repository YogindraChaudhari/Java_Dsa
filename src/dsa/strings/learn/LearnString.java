package dsa.strings.learn;

public class LearnString {
    public static void main(String[] args) {
        String name = "Dzeko";
        /*
        String - Datatype
        name - ref variable
        Dzeko - object (will be stored in string pool)

        string pool - separate memory structure inside the heap.
        strings are immutable in java so it will not change.
         */
        System.out.println(name);

        String a1 = "Kevin";
        String a2 = "Kevin";
        System.out.println(a1 == a2);
        /*
        In above scenario the same object will point to both the
        ref variables a1 and a2.
         */

        String a = "Joe";
        System.out.println(a);
        a = "Joey";
        System.out.println(a);
        /*
        Here for new 'a' variable new object is being created.
        And old value 'Joe' of an object for variable 'a' is handle by
        garbage collection.
         */

        String n1 = new String("Roma");
        String n2 = new String("Roma");
        /*
        for all the variables it will create two different object
        outside the string pool in heap memory and value of n1 and n2 will
        not be the same.
         */
        System.out.println(n1 == n2);
        System.out.println(n1.equals(n2));
        /*
        Here '==' is comparator and .equals is method.
        Irrespective of the variables .equals method just checked if
        value is similar or not.
         */

        System.out.println(n1.charAt(0));
        /*
        to get the char store at specific position of the string.
         */
    }
}
