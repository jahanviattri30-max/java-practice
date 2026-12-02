package Chapter4;
import java.util.Scanner;
public class timepass {
    public static void main(String[] args) {
        Scanner abc = new Scanner(System.in);
        System.out.println("Kindly enter your name :");
        String name = abc.nextLine();
        if (name.equals("Anshi")) {
            System.out.println("You are mad");
        
        }
        else
            System.out.println("You are the best");
        abc.close();
    }
}
