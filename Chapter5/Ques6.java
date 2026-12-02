package Chapter5;
import java.util.Scanner;
public class Ques6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n:");
        int n =sc.nextInt();
        int i=n;
        int fact =1;
        while (i>=n) {
            fact = fact*i;
            i--;
        }
        System.out.println("Factorial "+n+" = "+fact);
        sc.close();
    }
    
    

}
