package Chapter7;
import java.util.Scanner;
public class Ques3b {
    static int natSum(int a){
        if (a==1) {
            return 1;
        }
        else if (a==0) {
            return 0;
        }
        else{
            return a + natSum(a-1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of the n :");
        int n = sc.nextInt();
        if (n<=0) {
            System.out.println("Enter a valid value for n ");
        }
        else{
            System.out.println("The sum of the first "+n+" natural numbers is :" + natSum(n)); 
        }
        sc.close();
        }
    }

