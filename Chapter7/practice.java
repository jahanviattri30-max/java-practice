package Chapter7;

import java.util.Scanner;

public class practice {
    static int fib(int n){
        if (n==0) {
            return 0;
        }
        else if (n==1) {
            return 1;
        }
        return fib(n-1)+fib(n-2);
    }
    public static void main(String[] args) {
        Scanner abc = new Scanner(System.in);
        System.out.print("Enter the value of n :");
        int n= abc.nextInt();
        System.out.print("The fibonacci series upto "+n+ " numbers is equal to :");
        for (int i=0;i<n;i++) {
            System.out.print(fib(i) + " ");

        }
        abc.close();
    }
}
