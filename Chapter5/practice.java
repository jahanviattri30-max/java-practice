package Chapter5;
import java.util.Scanner;
public class practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n :");
        int n = sc.nextInt();
        for (int i=0; i<=n; i++ ) {
            System.out.println(2*i+1);
            
        }
        sc.close();
    }
}
