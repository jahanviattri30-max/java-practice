    package Chapter5;
    import java.util.Scanner;
    public class Ques7 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the value of n :");
            int n = sc.nextInt();
            int mul=1;
            int sum=0;
            for (int i=1;i<=10;i++) {
                mul=n*i;
                sum=sum+mul;
            }
            System.out.println("The sum of the numbers in the table of "+n+ " is "+sum);
            sc.close();
        }
    }
