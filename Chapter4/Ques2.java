package Chapter4;
import java.util.Scanner;
public class Ques2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter subject 1 marks :");
        double sub1= sc.nextDouble();
        System.out.print("Enter subject 2 marks :");
        double sub2= sc.nextDouble();
        System.out.print("Enter subject 3 marks :");
        double sub3 = sc.nextDouble();
        double marks = sub1+sub2+sub3;
        double per = (marks)/300*100;
        System.out.println("Total percentage is :"+per);
        if (per>=40 && sub1>=33 && sub2>=33 && sub3>=33) {
            System.out.print("Result = Pass");
        }
        else{
            System.out.print("Result = Fail");
        }
        sc.close();
        
    }
}
