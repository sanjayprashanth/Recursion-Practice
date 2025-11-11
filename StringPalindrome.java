package Recursion;

public class StringPalindrome {

    public static void main(String[] args) {

        String str="level";

        if(isPalindrome(str,0,str.length()-1))
            System.out.println(str +" is a Palindrome");
        else
            System.out.println(str +" is not a Palindrome");

    }

    static boolean isPalindrome(String str,int start,int end){

        if(start>=end)
            return true;


        if(str.charAt(start)!=str.charAt(end))
            return false;

        return isPalindrome(str,start+1,end-1);
    }

}
