package Chapter1;
import java.util.Scanner;
public class Ques4 {
    public static void main(String[] args) {
        Scanner hello = new Scanner(System.in);
        System.out.print("Enter value in kilometers :");
        double Km = hello.nextDouble();
        double miles= Km*0.621371;
        System.out.print("Value in miles is :"+miles);
        hello.close();
    }
}
