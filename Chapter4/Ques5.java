package Chapter4;
import java.util.Scanner;
public class Ques5 {
    public static void main(String[] args) {
        Scanner abc = new Scanner(System.in);
        System.out.println("Enter a year :");
        int year= abc.nextInt();
        if(year%4==0 && year%100 !=0 || (year%400 ==0)){
            System.out.println("It is a leap year");
        }
        else{
            System.out.println("It is not a leap year");
        }
        abc.close();
    }
}
