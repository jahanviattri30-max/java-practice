package Chapter5;
import java.util.Scanner;
public class Ques5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n :");
        int n = sc.nextInt();
        int fact=1;
        for (int i=n;i>=1;i--) {
            fact = fact *i;

        }
         System.out.println("Factorial = "+fact);
        sc.close();
    }
}
