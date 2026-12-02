package Chapter1;
import java.util.Scanner;

public class Ques3 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter your name :");
    String name= sc.next();
    System.out.print("Hello "+name);
    System.out.println(", have a good day!");
    sc.close();
    
}
}