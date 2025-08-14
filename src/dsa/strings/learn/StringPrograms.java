package dsa.strings.learn;

class Palindrome {
    boolean isPalindrome(String str){
        // eg. abcdcba, markram
        if (str == null || str.isEmpty()) {
            return true;
        }
        str = str.toLowerCase();
        for (int i = 0; i <= (str.length() / 2); i++) {
            char start = str.charAt(i);
            char end = str.charAt(str.length() - 1 - i);

            if (start != end){
                return false;
            }
        }
        return true;
    }
}

public class StringPrograms {
    public static void main(String[] args) {
        Palindrome pd = new Palindrome();
        String v = null;
        System.out.println(pd.isPalindrome("markram"));
        System.out.println(pd.isPalindrome("abcda"));
        System.out.println(pd.isPalindrome(""));
        System.out.println(pd.isPalindrome(v));
    }
}
