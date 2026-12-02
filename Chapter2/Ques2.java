package Chapter2;
import java.util.Scanner;
public class Ques2 {
    public static void main(String[] args) {
        Scanner abc = new Scanner(System.in);
        System.out.print("Enter your grade :");
        char grade = abc.next().charAt(0);
        char enc = (char)(grade +8);
        System.out.println("Encrypted Grade is :"+enc);
        System.out.print("Decrypted grade is :"+ grade);
        abc.close();

    }
}
