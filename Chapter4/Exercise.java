package Chapter4;
import java.util.Scanner;
import java.util.Random;
public class Exercise {
    public static void main(String[] args) {
        Random abc = new Random();
        Scanner sc = new Scanner(System.in);
        System.out.println("1 is for Rocks");
        System.out.println("2 is for Paper");
        System.out.println("3 is for Scissors");
        System.out.print("Enter your choice :");
        int user = sc.nextInt();
        int comp = abc.nextInt(3)+1;
        switch (user) {
            case 1:
                System.out.println("Your choice is Rocks");
                break;
            case 2:
                System.out.println("Your choice is Paper");
                break;
            case 3:
                System.out.println("Your choice is Scissors");
                break;
        
            default:
                System.out.println("Enter a valid choice ");
                break;
        }
        System.out.println("Computer choice is:"+comp);
        if (user == comp) {
            System.out.println("Draw");
        }
        else if (user==1 && comp==3 || user== 3 && comp==2 || user==2 && comp==1) {
            System.out.println("User is the winner");
        }
        else
            System.out.println("Computer wins");
        
        sc.close();
        
    }
}
