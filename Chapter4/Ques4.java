package Chapter4;
import java.util.Scanner;
public class Ques4 {
    public static void main(String[] args) {
        Scanner abc= new Scanner(System.in);
        System.out.println("Enter a number between 1 and 7 :");
        int day = abc.nextInt();
        switch (day) {
            case 1:
                System.out.println("Monday");                
                break;
            case 2:
                System.out.println("Tueday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;     
            case 5:
                System.out.println("Friday");
                break;   
            case 6:
                System.out.println("Saturday");
                break; 
            case 7:                     
            System.out.println("Sunday");
            break;
            default:
                System.out.println("Invalid number");
                break;
        }
        abc.close();
    }
}
