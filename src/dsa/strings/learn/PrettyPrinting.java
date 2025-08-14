package dsa.strings.learn;

public class PrettyPrinting {
    public static void main(String[] args) {
        float a = 453.6789f;
        System.out.printf("Formatted number is %.3f", a);
        System.out.println("\n");
        System.out.printf("Formatted number is %.1f", a);
        /*
        It will also round of the value.
         */
        System.out.println("\n");
        System.out.printf("Pie: %.2f", Math.PI);
        System.out.printf("\n" + "Hello my name is %s and I am %s legend.", "Thierry Henry", "Arsenal");
        System.out.printf("%n Printing new line");
    }
}
