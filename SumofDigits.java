package Recursion;

public class SumofDigits {

    public static void main(String[] args){

        int ans=Digits(1234);

        System.out.println(ans);


    }

    static int Digits(int n){


        if(n==0){

            return 0;
        }

        return n%10+Digits(n/10);
    }
}
