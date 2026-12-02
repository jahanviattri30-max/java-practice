package Chapter4;
import java.util.Scanner;
public class Ques3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float tax=0;
        System.out.println("Enter your Income oin lakhs:");
        float income = sc.nextFloat();
        if (income < 2.5f ) {
            System.out.println("No tax is imposed");
            tax= tax +0;
        }
        else if (income>2.5f && income <5.0f) {
           tax= tax + 0.05f*(income-2.5f);
        }
        else if (income>5.0f && income <10.0f) {
            tax= tax +0.05f*(5.0f -2.5f);
            tax = tax +0.2f*(income - 5.0f);
        }
        else if (income > 10.0f) {
            tax= tax +0.05f*(5.0f-2.5f);
            tax = tax +0.2f*(10.f-5.0f);
            tax= tax + 0.3f*(income = 10.f);
        }
        System.out.println("Total tax to be paid is :"+tax);
        sc.close();
    }
}
