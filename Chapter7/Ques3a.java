package Chapter7;
import java.util.Scanner;
public class Ques3a {
    static void naturalNo(int a){
        if (a==0) {
            System.out.println("Enter a valid number");
        }
        for (int i=1;i<=a;i++) {
            System.out.println(i);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n :");
        int n = sc.nextInt();
        System.out.println("The natural numbers of the first "+n+ " natural numbers is :");
        naturalNo(n);
        sc.close();
    }
}
