package Chapter4;
import java.util.Scanner;
public class Ques6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your website name :");
        String url= sc.next();
        if(url.endsWith(".com")){
            System.out.println("It is a commercial website");
        }
        else if (url.endsWith(".org")) {
            System.out.println("It is an organisational website");
        }
        else if (url.endsWith(".in")) {
            System.out.println("It is an Indian Website");
        }
        else{
            System.out.println("Enter a valid website name");
        }
        sc.close();

    }
}
