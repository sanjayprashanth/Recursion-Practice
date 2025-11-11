package Recursion;

public class SumofNum {

    public static void main(String[] args) {

        int n=5;

        int ans=Sum(n);

        System.out.println(ans);



    }

    static int Sum(int n){

        if(n==0){
            return n;
        }

        return n+Sum(n-1);
    }
}
