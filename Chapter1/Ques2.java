package Chapter1;
import java.util.Scanner;
public class Ques2 {
    
    public static void main(String[] args) {
        Scanner percentage = new Scanner(System.in);
    
        System.out.print("Enter Sub1 Marks:");
        double Sub1 = percentage.nextDouble();
        System.out.print("Enter Sub2 Marks:");
        double Sub2= percentage.nextDouble();
        System.out.print("Enter Sub3 Marks:");
        double Sub3= percentage.nextDouble();
        System.out.print("Enter Sub4 Marks:");
        double Sub4= percentage.nextDouble();
        System.out.print("Enter Sub5 Marks:");
        double Sub5= percentage.nextDouble();
        double TotalMarks= Sub1+Sub2+Sub3+Sub4+Sub5;
        double TotalPercentage= (TotalMarks/500)*100; 
        System.out.print("The Total Percentage is :"+TotalPercentage);
        percentage.close();
    }
}
