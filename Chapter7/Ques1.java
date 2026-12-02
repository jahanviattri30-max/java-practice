package Chapter7;
import java.util.Scanner;
public class Ques1 {
    static void table(int n){
        for (int i=1; i<=10; i++) {
            int multi = n*i;
            System.out.println(n +"x" +i+ "=" + multi);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number :");
        int a = sc.nextInt();
        System.out.println("The table of the number "+a+" is equal to ");
        table(a);
        sc.close();
    }
}
