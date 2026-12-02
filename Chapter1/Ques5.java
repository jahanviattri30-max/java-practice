package Chapter1;
import java.util.Scanner;
public class Ques5 {
    public static void main(String[] args) {
       System.out.print("Enter your number =");
       Scanner abc = new Scanner(System.in);
       System.out.println(abc.hasNextInt());
       
       abc.close();
    }
}
