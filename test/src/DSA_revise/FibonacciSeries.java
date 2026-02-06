package DSA_revise;

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = sc.nextInt();
        System.out.println("Fibonacci series : ");
        printFib(n);

        System.out.println();
        System.out.println(n+"th number of series is : "+fib(n));
        sc.close();

    }

    static int fib(int n){
        if(n==0)
            return 0;
        if(n==1 || n==2)
            return 1;
        return n + fib(n-1);
    }

    static void printFib(int n){
        if(n==0) {
            System.out.println(n);
            return;
        }
        if(n==1 || n==2){
            System.out.println("1");
            return;
        }
        int first = 0,sec =1;
        int num =0;
        System.out.println("0\n1");
        for(int i =0;i<=n-2;i++){
            System.out.println(first+sec);
            int t = sec;
            sec = first+sec;
            first = t;
        }
    }
}
