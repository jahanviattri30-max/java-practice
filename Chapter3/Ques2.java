package Chapter3;
import java.util.Scanner;
public class Ques2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string :");
        String s = sc.nextLine();
        System.out.print("The edited string is : ");
        System.out.println(s.replace(" ", "_"));
        sc.close();
    }
    
}
