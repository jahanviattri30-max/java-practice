package Chapter5;
import java.util.Scanner;
public class Ques3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the value of n :");
        int n = sc.nextInt();
        int multiplication =0;
        for ( int i=1; i<=10;i++) {
            multiplication =n*i;
             System.out.println(n + "x"+ i + "="+ multiplication);
        }
       
       sc.close(); 
    }
}
