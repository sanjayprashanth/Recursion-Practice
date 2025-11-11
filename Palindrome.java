package Recursion;

public class Palindrome {

    public static void main(String[] args) {

        int n=12321;

        boolean palindrome=Palindrome(n);

        System.out.println(palindrome);

    }

    static int rev(int n){

        return rec1(n,0);
    }

    static int rec1(int n,int rev){

        if(n==0){
            return rev;
        }

        int mod=n%10;
        rev=rev*10+mod;

        return rec1(n/10,rev);
    }

    static boolean Palindrome(int n){

        return n==rev(n);
    }


}
