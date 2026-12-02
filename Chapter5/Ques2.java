package Chapter5;
import java.util.Scanner;
public class Ques2 {
    public static void main(String[] args) {
        Scanner abc= new Scanner(System.in);
        System.out.print("Enter the value of n:");
        int n= abc.nextInt();
        int i = 1;
        int sum=0;
        while (i<=n) {
            sum= sum+ 2*i;
            i++;
        }
        System.out.print("Sum of first n even natural numbers is:"+sum);
        abc.close();
    }
}
