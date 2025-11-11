package Recursion;

public class Reverse {

    public static void main(String[] args) {

        int n=1234;

        int reversed=rec2(n);

        System.out.println("Reversed : "+reversed);



    }

    static int rec2(int n){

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
}
