package Chapter3;
import java.util.Scanner;
public class Ques1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string :");
        String a = sc.nextLine();
        System.out.print("Lowercase of the string is : "+a.toLowerCase());
        sc.close();
    }
}
