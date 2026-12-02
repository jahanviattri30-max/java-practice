package Chapter2;
import java.util.Scanner;
public class Ques4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of final velocity :");
        double v= sc.nextDouble();
        System.out.print("Enter value of initial velocity :");
        double u= sc.nextDouble();
        System.out.print("Enter value of accelration :");
        double a= sc.nextDouble();
        System.out.print("Enter value for distance :");
        double s= sc.nextDouble();
        double answer= (v*v -u*u)/(2*a*s);
        System.out.print("Answer is :"+answer);
        sc.close();
    }
}
