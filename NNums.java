package Recursion;

public class NNums {

    public static void main(String[] args) {

        System.out.println("Numbers from 1 to N : ");

        NatNum(1);

        System.out.println(" ");

        System.out.println("Numbers from N to 1 : ");

        Nto1(5);




    }

    static void NatNum(int n){

        if(n>5){
            return;

        }
        System.out.print(n+" ");

        NatNum(n+1);
    }

    static void Nto1(int n){

        if(n==0){
            return;
        }

        System.out.print(n+" ");

        Nto1(n-1);
    }
}
